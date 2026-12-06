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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class b3d extends e {
    public final String[] a;
    public final int[] b;
    public final unc c;
    public final ArrayList d;
    public ScrollView e;
    public ImageView f;
    public g61 h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public b3d(ArrayList arrayList, unc uncVar) {
        super(null);
        this.b = new int[3];
        this.d = new ArrayList();
        int i = 0;
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        this.a = strArr;
        if (strArr.length != 12 && strArr.length != 24) {
            eg6.i("Expected a 12- or 24-word recovery phrase");
            throw null;
        }
        this.c = uncVar;
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < this.a.length; i2 = xg4.g(i2, i2, 1, arrayList2)) {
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

    public final void Z() {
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
            z2 &= !((i3d) obj).getWord().isEmpty();
        }
        this.h.setVisibility(z2 ? 0 : 4);
        g61 g61Var = this.h;
        if (z2 && !this.y) {
            z = true;
        }
        g61Var.setEnabled(z);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        final byte b = 0;
        this.actionBar.setAddToContainer(false);
        this.actionBar.setOccupyStatusBar(false);
        kua kuaVar = new kua(context, null);
        kuaVar.setDelegate(new bx0(this, (byte) 3));
        qwb.h(svb.d6, this.resourceProvider, kuaVar);
        this.fragmentView = kuaVar;
        ScrollView scrollView = new ScrollView(context);
        this.e = scrollView;
        final byte b2 = 1;
        scrollView.setFillViewport(true);
        this.e.setVerticalScrollBarEnabled(false);
        this.e.setClipToPadding(false);
        this.e.setPadding(0, ul.M(96.0f), 0, 0);
        kuaVar.addView(this.e, n0f.c(-1.0f, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(ul.M(36.0f), 0, ul.M(36.0f), ul.M(24.0f));
        linearLayout.setClipToPadding(false);
        this.e.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        ImageView imageView2 = this.f;
        int i = svb.G6;
        qwb.s(imageView2, i, this.resourceProvider, PorterDuff.Mode.SRC_IN);
        this.f.setImageResource(R.drawable.ic_ab_close);
        ImageView imageView3 = this.f;
        int i2 = svb.i6;
        qwb.R(imageView3, svb.f0(svb.w0(i2, this.resourceProvider), 3, -1), null, qwb.M(i2), this.resourceProvider);
        this.f.setOnClickListener(new View.OnClickListener(this) { // from class: a3d
            public final /* synthetic */ b3d b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                b3d b3dVar = this.b;
                switch (b3) {
                    case 0:
                        b3dVar.finishFragment();
                        break;
                    default:
                        int[] iArr = b3dVar.b;
                        ArrayList arrayList = b3dVar.d;
                        if (!b3dVar.y && arrayList.size() == iArr.length) {
                            boolean z = j21.a;
                            int size = arrayList.size();
                            int i3 = 0;
                            while (i3 < size) {
                                Object obj = arrayList.get(i3);
                                i3++;
                                if (((i3d) obj).getWord().isEmpty()) {
                                    break;
                                }
                            }
                            boolean z2 = true;
                            for (int i4 = 0; i4 < iArr.length; i4++) {
                                i3d i3dVar = (i3d) arrayList.get(i4);
                                boolean equalsIgnoreCase = b3dVar.a[iArr[i4]].equalsIgnoreCase(i3dVar.getWord());
                                if (!equalsIgnoreCase && i3dVar.w) {
                                    ul.D3(i3dVar);
                                }
                                i3dVar.setError(!equalsIgnoreCase);
                                z2 &= equalsIgnoreCase;
                            }
                            if (z2) {
                                b3dVar.y = true;
                                b3dVar.Z();
                                ul.v1(b3dVar.fragmentView);
                                unc uncVar = b3dVar.c;
                                if (uncVar != null) {
                                    uncVar.run();
                                    break;
                                }
                            }
                        }
                        break;
                }
            }
        });
        kuaVar.addView(this.f, n0f.d(48, 48.0f, 51, 4.0f, 12.0f, 0.0f, 0.0f));
        gf0 gf0Var = new gf0(context);
        gf0Var.setAspectFit(true);
        gf0Var.getImageReceiver().d = ul.u0();
        yw6.d0(ul.u0()).f2(gf0Var, "RestrictedEmoji", "👨\u200d🏫", "100_100");
        gf0Var.getImageReceiver().N(1);
        linearLayout.addView(gf0Var, n0f.t(100, 100, 1, 0, 0, 0, 12));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(ul.o());
        textView.setGravity(1);
        er8.x(textView, i, this.resourceProvider, null, 2131742519);
        TextView m = er8.m(linearLayout, textView, n0f.t(-1, -2, 1, 32, 0, 32, 10), context);
        m.setTextSize(1, 14.0f);
        m.setGravity(1);
        qwb.X(m, svb.z6, this.resourceProvider);
        int[] iArr = this.b;
        to9.r(null, null, 2131742518, new Object[]{Integer.valueOf(iArr[0] + 1), Integer.valueOf(iArr[1] + 1), Integer.valueOf(iArr[2] + 1)}, m);
        linearLayout.addView(m, n0f.t(-1, -2, 1, 32, 0, 32, 8));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(1);
        linearLayout2.setClipChildren(false);
        linearLayout.addView(linearLayout2, n0f.t(-1, -2, 1, 0, 16, 0, 0));
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.d;
        int size = arrayList2.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            arrayList.add(((i3d) obj).getWord());
        }
        arrayList2.clear();
        int i4 = 0;
        while (i4 < iArr.length) {
            i3d i3dVar = new i3d(iArr[i4], this.resourceProvider, context, false);
            if (i4 < arrayList.size()) {
                i3dVar.setText((String) arrayList.get(i4));
            }
            i3dVar.setOnTextChangedListener(new unc(this, (byte) 27));
            i3dVar.setOnNextListener(new fjc(this, i4, i3dVar, (byte) 5));
            linearLayout2.addView(i3dVar, n0f.t(-1, 50, 1, 0, i4 == 0 ? 0 : 12, 0, 0));
            arrayList2.add(i3dVar);
            i4++;
        }
        linearLayout.addView(new View(context), n0f.l(1.0f, -1, 0));
        g61 g61Var = new g61(this.resourceProvider, context, true);
        this.h = g61Var;
        g61Var.f();
        this.h.setText(fg6.M0(2131742747, null));
        this.h.setOnClickListener(new View.OnClickListener(this) { // from class: a3d
            public final /* synthetic */ b3d b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                b3d b3dVar = this.b;
                switch (b3) {
                    case 0:
                        b3dVar.finishFragment();
                        break;
                    default:
                        int[] iArr2 = b3dVar.b;
                        ArrayList arrayList3 = b3dVar.d;
                        if (!b3dVar.y && arrayList3.size() == iArr2.length) {
                            boolean z = j21.a;
                            int size2 = arrayList3.size();
                            int i32 = 0;
                            while (i32 < size2) {
                                Object obj2 = arrayList3.get(i32);
                                i32++;
                                if (((i3d) obj2).getWord().isEmpty()) {
                                    break;
                                }
                            }
                            boolean z2 = true;
                            for (int i42 = 0; i42 < iArr2.length; i42++) {
                                i3d i3dVar2 = (i3d) arrayList3.get(i42);
                                boolean equalsIgnoreCase = b3dVar.a[iArr2[i42]].equalsIgnoreCase(i3dVar2.getWord());
                                if (!equalsIgnoreCase && i3dVar2.w) {
                                    ul.D3(i3dVar2);
                                }
                                i3dVar2.setError(!equalsIgnoreCase);
                                z2 &= equalsIgnoreCase;
                            }
                            if (z2) {
                                b3dVar.y = true;
                                b3dVar.Z();
                                ul.v1(b3dVar.fragmentView);
                                unc uncVar = b3dVar.c;
                                if (uncVar != null) {
                                    uncVar.run();
                                    break;
                                }
                            }
                        }
                        break;
                }
            }
        });
        linearLayout.addView(this.h, n0f.t(-1, 48, 1, 0, 24, 0, 0));
        Z();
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
            scrollView.setPadding(i, ul.M(96.0f) + i2, i3, i4 + this.n);
        }
        ImageView imageView = this.f;
        if (imageView != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) imageView.getLayoutParams();
            layoutParams.leftMargin = ul.M(4.0f) + i;
            layoutParams.topMargin = ul.M(12.0f) + i2;
            this.f.setLayoutParams(layoutParams);
        }
    }
}
