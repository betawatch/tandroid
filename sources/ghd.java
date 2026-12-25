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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class ghd extends e {
    public final String[] a;
    public final int[] b;
    public final z5d c;
    public final ArrayList d;
    public ScrollView e;
    public ImageView f;
    public d81 h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public ghd(ArrayList arrayList, z5d z5dVar) {
        super(null);
        this.b = new int[3];
        this.d = new ArrayList();
        int i = 0;
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        this.a = strArr;
        if (strArr.length != 12 && strArr.length != 24) {
            to6.k("Expected a 12- or 24-word recovery phrase");
            throw null;
        }
        this.c = z5dVar;
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < this.a.length; i2 = jz6.f(i2, i2, 1, arrayList2)) {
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

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        final byte b = 0;
        this.actionBar.setAddToContainer(false);
        this.actionBar.setOccupyStatusBar(false);
        j5b j5bVar = new j5b(context, null);
        j5bVar.setDelegate(new sy0(this, (byte) 3));
        f8c.h(d7c.X5, this.resourceProvider, j5bVar);
        this.fragmentView = j5bVar;
        ScrollView scrollView = new ScrollView(context);
        this.e = scrollView;
        final byte b2 = 1;
        scrollView.setFillViewport(true);
        this.e.setVerticalScrollBarEnabled(false);
        this.e.setClipToPadding(false);
        this.e.setPadding(0, cn.M(96.0f), 0, 0);
        j5bVar.addView(this.e, eff.c(-1.0f, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(cn.M(36.0f), 0, cn.M(36.0f), cn.M(24.0f));
        linearLayout.setClipToPadding(false);
        this.e.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        ImageView imageView2 = this.f;
        int i = d7c.A6;
        f8c.s(imageView2, i, this.resourceProvider, PorterDuff.Mode.SRC_IN);
        this.f.setImageResource(R.drawable.ic_ab_close);
        ImageView imageView3 = this.f;
        int i2 = d7c.c6;
        f8c.R(imageView3, d7c.d0(d7c.u0(i2, this.resourceProvider), 3, -1), null, f8c.M(i2), this.resourceProvider);
        this.f.setOnClickListener(new View.OnClickListener(this) { // from class: fhd
            public final /* synthetic */ ghd b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                ghd ghdVar = this.b;
                switch (b3) {
                    case 0:
                        ghdVar.finishFragment();
                        break;
                    default:
                        int[] iArr = ghdVar.b;
                        ArrayList arrayList = ghdVar.d;
                        if (!ghdVar.y && arrayList.size() == iArr.length) {
                            boolean z = e41.a;
                            int size = arrayList.size();
                            int i3 = 0;
                            while (i3 < size) {
                                Object obj = arrayList.get(i3);
                                i3++;
                                if (((nhd) obj).getWord().isEmpty()) {
                                    break;
                                }
                            }
                            boolean z2 = true;
                            for (int i4 = 0; i4 < iArr.length; i4++) {
                                nhd nhdVar = (nhd) arrayList.get(i4);
                                boolean equalsIgnoreCase = ghdVar.a[iArr[i4]].equalsIgnoreCase(nhdVar.getWord());
                                if (!equalsIgnoreCase && nhdVar.w) {
                                    cn.F3(nhdVar);
                                }
                                nhdVar.setError(!equalsIgnoreCase);
                                z2 &= equalsIgnoreCase;
                            }
                            if (z2) {
                                ghdVar.y = true;
                                ghdVar.g0();
                                cn.x1(ghdVar.fragmentView);
                                z5d z5dVar = ghdVar.c;
                                if (z5dVar != null) {
                                    z5dVar.run();
                                    break;
                                }
                            }
                        }
                        break;
                }
            }
        });
        j5bVar.addView(this.f, eff.d(48, 48.0f, 51, 4.0f, 12.0f, 0.0f, 0.0f));
        yg0 yg0Var = new yg0(context);
        yg0Var.setAspectFit(true);
        yg0Var.getImageReceiver().d = cn.u0();
        i57.e0(cn.u0()).g2(yg0Var, "RestrictedEmoji", "👨\u200d🏫", "100_100");
        yg0Var.getImageReceiver().M(1);
        linearLayout.addView(yg0Var, eff.t(100, 100, 1, 0, 0, 0, 12));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(cn.o());
        textView.setGravity(1);
        k09.y(textView, i, this.resourceProvider, null, 2131742365);
        TextView l = hd9.l(linearLayout, textView, eff.t(-1, -2, 1, 32, 0, 32, 10), context);
        l.setTextSize(1, 14.0f);
        l.setGravity(1);
        f8c.X(l, d7c.t6, this.resourceProvider);
        int[] iArr = this.b;
        hd9.q(null, null, 2131742364, new Object[]{Integer.valueOf(iArr[0] + 1), Integer.valueOf(iArr[1] + 1), Integer.valueOf(iArr[2] + 1)}, l);
        linearLayout.addView(l, eff.t(-1, -2, 1, 32, 0, 32, 8));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(1);
        linearLayout2.setClipChildren(false);
        linearLayout.addView(linearLayout2, eff.t(-1, -2, 1, 0, 16, 0, 0));
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.d;
        int size = arrayList2.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            arrayList.add(((nhd) obj).getWord());
        }
        arrayList2.clear();
        int i4 = 0;
        while (i4 < iArr.length) {
            nhd nhdVar = new nhd(iArr[i4], this.resourceProvider, context, false);
            if (i4 < arrayList.size()) {
                nhdVar.setText((String) arrayList.get(i4));
            }
            nhdVar.setOnTextChangedListener(new z5d(this, (byte) 22));
            nhdVar.setOnNextListener(new vcc(this, i4, nhdVar, (byte) 9));
            linearLayout2.addView(nhdVar, eff.t(-1, 50, 1, 0, i4 == 0 ? 0 : 12, 0, 0));
            arrayList2.add(nhdVar);
            i4++;
        }
        linearLayout.addView(new View(context), eff.l(1.0f, -1, 0));
        d81 d81Var = new d81(this.resourceProvider, context, true);
        this.h = d81Var;
        d81Var.f();
        this.h.setText(uo6.M0(2131742597, null));
        this.h.setOnClickListener(new View.OnClickListener(this) { // from class: fhd
            public final /* synthetic */ ghd b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                ghd ghdVar = this.b;
                switch (b3) {
                    case 0:
                        ghdVar.finishFragment();
                        break;
                    default:
                        int[] iArr2 = ghdVar.b;
                        ArrayList arrayList3 = ghdVar.d;
                        if (!ghdVar.y && arrayList3.size() == iArr2.length) {
                            boolean z = e41.a;
                            int size2 = arrayList3.size();
                            int i32 = 0;
                            while (i32 < size2) {
                                Object obj2 = arrayList3.get(i32);
                                i32++;
                                if (((nhd) obj2).getWord().isEmpty()) {
                                    break;
                                }
                            }
                            boolean z2 = true;
                            for (int i42 = 0; i42 < iArr2.length; i42++) {
                                nhd nhdVar2 = (nhd) arrayList3.get(i42);
                                boolean equalsIgnoreCase = ghdVar.a[iArr2[i42]].equalsIgnoreCase(nhdVar2.getWord());
                                if (!equalsIgnoreCase && nhdVar2.w) {
                                    cn.F3(nhdVar2);
                                }
                                nhdVar2.setError(!equalsIgnoreCase);
                                z2 &= equalsIgnoreCase;
                            }
                            if (z2) {
                                ghdVar.y = true;
                                ghdVar.g0();
                                cn.x1(ghdVar.fragmentView);
                                z5d z5dVar = ghdVar.c;
                                if (z5dVar != null) {
                                    z5dVar.run();
                                    break;
                                }
                            }
                        }
                        break;
                }
            }
        });
        linearLayout.addView(this.h, eff.t(-1, 48, 1, 0, 24, 0, 0));
        g0();
        return this.fragmentView;
    }

    public final void g0() {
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
            z2 &= !((nhd) obj).getWord().isEmpty();
        }
        this.h.setVisibility(z2 ? 0 : 4);
        d81 d81Var = this.h;
        if (z2 && !this.y) {
            z = true;
        }
        d81Var.setEnabled(z);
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
            scrollView.setPadding(i, cn.M(96.0f) + i2, i3, i4 + this.n);
        }
        ImageView imageView = this.f;
        if (imageView != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) imageView.getLayoutParams();
            layoutParams.leftMargin = cn.M(4.0f) + i;
            layoutParams.topMargin = cn.M(12.0f) + i2;
            this.f.setLayoutParams(layoutParams);
        }
    }
}
