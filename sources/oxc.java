// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class oxc extends e {
    public final String[] a;
    public final int[] b;
    public final snc c;
    public final ArrayList d;
    public ScrollView e;
    public ImageView f;
    public d51 h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public oxc(ArrayList arrayList, snc sncVar) {
        super(null);
        this.b = new int[3];
        this.d = new ArrayList();
        int i = 0;
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        this.a = strArr;
        if (strArr.length != 12 && strArr.length != 24) {
            kr5.i("Expected a 12- or 24-word recovery phrase");
            throw null;
        }
        this.c = sncVar;
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < this.a.length; i2 = me4.g(i2, i2, 1, arrayList2)) {
        }
        Collections.shuffle(arrayList2);
        while (true) {
            int[] iArr = this.b;
            if (i >= iArr.length) {
                Arrays.sort(iArr);
                return;
            } else {
                iArr[i] = ((Integer) arrayList2.get(i)).intValue();
                i++;
            }
        }
    }

    public final void X() {
        if (this.h == null) {
            return;
        }
        ArrayList arrayList = this.d;
        boolean z = false;
        boolean z2 = arrayList.size() == this.b.length;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            z2 &= !((uxc) obj).getWord().isEmpty();
        }
        this.h.setVisibility(z2 ? 0 : 4);
        d51 d51Var = this.h;
        if (z2 && !this.y) {
            z = true;
        }
        d51Var.setEnabled(z);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        final byte b = 0;
        this.actionBar.setAddToContainer(false);
        this.actionBar.setOccupyStatusBar(false);
        jpa jpaVar = new jpa(context, null);
        jpaVar.setDelegate(new yv0(this, (byte) 3));
        nrb.h(pqb.d6, this.resourceProvider, jpaVar);
        this.fragmentView = jpaVar;
        ScrollView scrollView = new ScrollView(context);
        this.e = scrollView;
        final byte b2 = 1;
        scrollView.setFillViewport(true);
        this.e.setVerticalScrollBarEnabled(false);
        this.e.setClipToPadding(false);
        this.e.setPadding(0, gl.M(96.0f), 0, 0);
        jpaVar.addView(this.e, que.c(-1.0f, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(gl.M(36.0f), 0, gl.M(36.0f), gl.M(24.0f));
        linearLayout.setClipToPadding(false);
        this.e.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        ImageView imageView2 = this.f;
        int i = pqb.G6;
        nrb.s(imageView2, i, this.resourceProvider, PorterDuff.Mode.SRC_IN);
        this.f.setImageResource(R.drawable.ic_ab_close);
        ImageView imageView3 = this.f;
        int i2 = pqb.i6;
        nrb.R(imageView3, pqb.f0(pqb.v0(i2, this.resourceProvider), 3, -1), null, nrb.M(i2), this.resourceProvider);
        this.f.setOnClickListener(new View.OnClickListener(this) { // from class: nxc
            public final /* synthetic */ oxc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                oxc oxcVar = this.b;
                switch (b3) {
                    case 0:
                        oxcVar.finishFragment();
                        break;
                    default:
                        int[] iArr = oxcVar.b;
                        ArrayList arrayList = oxcVar.d;
                        if (!oxcVar.y && arrayList.size() == iArr.length) {
                            boolean z = g11.a;
                            int size = arrayList.size();
                            int i3 = 0;
                            while (i3 < size) {
                                Object obj = arrayList.get(i3);
                                i3++;
                                if (((uxc) obj).getWord().isEmpty()) {
                                    break;
                                }
                            }
                            boolean z2 = true;
                            for (int i4 = 0; i4 < iArr.length; i4++) {
                                uxc uxcVar = (uxc) arrayList.get(i4);
                                boolean equalsIgnoreCase = oxcVar.a[iArr[i4]].equalsIgnoreCase(uxcVar.getWord());
                                if (!equalsIgnoreCase && uxcVar.w) {
                                    gl.C3(uxcVar);
                                }
                                uxcVar.setError(!equalsIgnoreCase);
                                z2 &= equalsIgnoreCase;
                            }
                            if (z2) {
                                oxcVar.y = true;
                                oxcVar.X();
                                gl.u1(oxcVar.fragmentView);
                                snc sncVar = oxcVar.c;
                                if (sncVar != null) {
                                    sncVar.run();
                                    break;
                                }
                            }
                        }
                        break;
                }
            }
        });
        jpaVar.addView(this.f, que.d(48, 48.0f, 51, 4.0f, 12.0f, 0.0f, 0.0f));
        de0 de0Var = new de0(context);
        de0Var.setAspectFit(true);
        de0Var.getImageReceiver().d = gl.u0();
        ot6.d0(gl.u0()).f2(de0Var, "RestrictedEmoji", "👨\u200d🏫", "100_100");
        de0Var.getImageReceiver().N(1);
        linearLayout.addView(de0Var, que.t(100, 100, 1, 0, 0, 0, 12));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(gl.o());
        textView.setGravity(1);
        km8.x(textView, i, this.resourceProvider, null, 2131742628);
        TextView m = km8.m(linearLayout, textView, que.t(-1, -2, 1, 32, 0, 32, 10), context);
        m.setTextSize(1, 14.0f);
        m.setGravity(1);
        nrb.X(m, pqb.z6, this.resourceProvider);
        int[] iArr = this.b;
        ck9.r(null, null, 2131742627, new Object[]{Integer.valueOf(iArr[0] + 1), Integer.valueOf(iArr[1] + 1), Integer.valueOf(iArr[2] + 1)}, m);
        linearLayout.addView(m, que.t(-1, -2, 1, 32, 0, 32, 8));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(1);
        linearLayout2.setClipChildren(false);
        linearLayout.addView(linearLayout2, que.t(-1, -2, 1, 0, 16, 0, 0));
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.d;
        int size = arrayList2.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            arrayList.add(((uxc) obj).getWord());
        }
        arrayList2.clear();
        int i4 = 0;
        while (i4 < iArr.length) {
            uxc uxcVar = new uxc(iArr[i4], this.resourceProvider, context, false);
            if (i4 < arrayList.size()) {
                uxcVar.setText((String) arrayList.get(i4));
            }
            uxcVar.setOnTextChangedListener(new snc(this, (byte) 16));
            uxcVar.setOnNextListener(new gsc((Object) this, i4, (Object) uxcVar, (byte) 4));
            linearLayout2.addView(uxcVar, que.t(-1, 50, 1, 0, i4 == 0 ? 0 : 12, 0, 0));
            arrayList2.add(uxcVar);
            i4++;
        }
        linearLayout.addView(new View(context), que.l(1.0f, -1, 0));
        d51 d51Var = new d51(this.resourceProvider, context, true);
        this.h = d51Var;
        d51Var.f();
        this.h.setText(sc6.M0(2131742797, null));
        this.h.setOnClickListener(new View.OnClickListener(this) { // from class: nxc
            public final /* synthetic */ oxc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                oxc oxcVar = this.b;
                switch (b3) {
                    case 0:
                        oxcVar.finishFragment();
                        break;
                    default:
                        int[] iArr2 = oxcVar.b;
                        ArrayList arrayList3 = oxcVar.d;
                        if (!oxcVar.y && arrayList3.size() == iArr2.length) {
                            boolean z = g11.a;
                            int size2 = arrayList3.size();
                            int i32 = 0;
                            while (i32 < size2) {
                                Object obj2 = arrayList3.get(i32);
                                i32++;
                                if (((uxc) obj2).getWord().isEmpty()) {
                                    break;
                                }
                            }
                            boolean z2 = true;
                            for (int i42 = 0; i42 < iArr2.length; i42++) {
                                uxc uxcVar2 = (uxc) arrayList3.get(i42);
                                boolean equalsIgnoreCase = oxcVar.a[iArr2[i42]].equalsIgnoreCase(uxcVar2.getWord());
                                if (!equalsIgnoreCase && uxcVar2.w) {
                                    gl.C3(uxcVar2);
                                }
                                uxcVar2.setError(!equalsIgnoreCase);
                                z2 &= equalsIgnoreCase;
                            }
                            if (z2) {
                                oxcVar.y = true;
                                oxcVar.X();
                                gl.u1(oxcVar.fragmentView);
                                snc sncVar = oxcVar.c;
                                if (sncVar != null) {
                                    sncVar.run();
                                    break;
                                }
                            }
                        }
                        break;
                }
            }
        });
        linearLayout.addView(this.h, que.t(-1, 48, 1, 0, 24, 0, 0));
        X();
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.r = i;
        this.s = i2;
        this.w = i3;
        this.x = i4;
        ScrollView scrollView = this.e;
        if (scrollView != null) {
            scrollView.setPadding(i, gl.M(96.0f) + i2, i3, i4 + this.n);
        }
        ImageView imageView = this.f;
        if (imageView != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) imageView.getLayoutParams();
            layoutParams.leftMargin = gl.M(4.0f) + i;
            layoutParams.topMargin = gl.M(12.0f) + i2;
            this.f.setLayoutParams(layoutParams);
        }
    }
}
