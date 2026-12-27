// default package

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.util.Comparator$-CC;
import j$.util.List;
import j$.util.Objects;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class j9b extends e11 {
    public final int R1;
    public final LinearLayout S1;
    public final ya1[] T1;
    public final ArrayList U1;
    public final ArrayList V1;
    public final ArrayList W1;
    public final ArrayList X1;
    public final yg0 Y1;
    public final yg0 Z1;
    public final yg0 a2;
    public final ve4 b2;
    public final c9b c2;
    public final i9b d2;
    public e9b e2;
    public final FrameLayout f2;
    public final ImageView g2;
    public final ImageView h2;
    public final d9b i2;
    public final TextView j2;
    public final View k2;
    public final jx3 l2;
    public final go0 m2;
    public f9b n2;
    public final boolean o2;
    public boolean p2;
    public final gme q2;
    public int r2;
    public int s2;
    public int t2;

    public j9b(Context context, bqd bqdVar, int i, String str, ArrayList arrayList, boolean z) {
        super(context, (e) null, false, false, bqdVar);
        go0 go0Var;
        byte b = 1;
        this.t2 = 1;
        this.R1 = i;
        this.o2 = z;
        ArrayList c = svd.c(TL_stars.starGiftAttributeBackdrop.class, arrayList);
        this.U1 = c;
        yg0 yg0Var = new yg0(c);
        this.Y1 = yg0Var;
        yg0Var.b = false;
        ArrayList c2 = svd.c(TL_stars.starGiftAttributePattern.class, arrayList);
        this.V1 = c2;
        yg0 yg0Var2 = new yg0(c2);
        this.Z1 = yg0Var2;
        yg0Var2.b = false;
        this.W1 = svd.c(TL_stars.starGiftAttributeModel.class, arrayList);
        ArrayList arrayList2 = new ArrayList();
        this.X1 = arrayList2;
        if (z) {
            int i2 = 0;
            while (i2 < this.W1.size()) {
                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) this.W1.get(i2);
                if (stargiftattributemodel.rarity instanceof s7c) {
                    this.X1.add(stargiftattributemodel);
                    this.W1.remove(i2);
                    i2--;
                }
                i2++;
            }
        } else {
            arrayList2.clear();
        }
        List.-EL.sort(this.U1, Comparator$-CC.comparingDouble(new s48((byte) 3)));
        List.-EL.sort(this.V1, Comparator$-CC.comparingDouble(new s48((byte) 4)));
        List.-EL.sort(this.W1, Comparator$-CC.comparingDouble(new s48((byte) 5)));
        List.-EL.sort(this.X1, Comparator$-CC.comparingDouble(new s48((byte) 5)));
        yg0 yg0Var3 = new yg0(this.W1);
        this.a2 = yg0Var3;
        yg0Var3.b = false;
        ViewParent parent = this.n1.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.n1);
        }
        this.E1 = false;
        this.D1 = an.M(6.0f);
        this.w = true;
        int U0 = U0();
        this.s2 = U0;
        p0(U0);
        D();
        ab5 d = this.Y0.d(new b9b(this));
        if (Build.VERSION.SDK_INT < 31 || !pwa.f()) {
            this.l2 = null;
            go0 go0Var2 = new go0(d, d, d);
            this.m2 = go0Var2;
            go0Var = go0Var2;
        } else {
            jx3 jx3Var = new jx3(false);
            this.l2 = jx3Var;
            this.Y0.a(jx3Var);
            eb5 eb5Var = new eb5(d);
            eb5Var.f = d;
            eb5Var.d = jx3Var;
            eb5Var.e = -2;
            go0Var = new go0(eb5Var, eb5Var, eb5Var);
            this.m2 = go0Var;
            go0Var.k = true;
            int M = gl6.e(262144) ? an.M(8.0f) : an.M(48.0f);
            go0Var.d = M;
            go0Var.e = M;
        }
        go0Var.j = this.Y0;
        ve4 ve4Var = new ve4(3, false);
        this.b2 = ve4Var;
        ve4Var.O = new rt0(this, (byte) 18);
        this.m1.setPadding(an.M(16.0f), 0, an.M(16.0f), an.M(74.0f));
        this.m1.setClipToPadding(false);
        this.m1.setLayoutManager(ve4Var);
        this.m1.setSelectorType(9);
        this.m1.setSelectorDrawableColor(0);
        this.m1.l(new nj7(this, (byte) 29));
        this.Y0.b(this.m1);
        c9b c9bVar = new c9b();
        this.c2 = c9bVar;
        c9bVar.C = false;
        c9bVar.m = false;
        c9bVar.n(280L);
        c9bVar.o(c93.h);
        c9bVar.D = (byte) 30;
        this.m1.setItemAnimator(c9bVar);
        FrameLayout frameLayout = new FrameLayout(context);
        this.f2 = frameLayout;
        frameLayout.setClipChildren(false);
        d9b d9bVar = new d9b(this, context, bqdVar, new xia(this, (byte) 27), new o30(b), new o30(b), new o30(b), new o30(b), new o30(b), new o30(b));
        this.i2 = d9bVar;
        d9bVar.d(new jcb(1, 1));
        d9bVar.setPreviewingAttributes(arrayList);
        d9bVar.removeView(d9bVar.U);
        int i3 = -1;
        frameLayout.addView(d9bVar, hyg.c(-1.0f, -1));
        int i4 = this.v0;
        frameLayout.setPadding(i4, 0, i4, 0);
        ImageView imageView = new ImageView(context);
        this.g2 = imageView;
        imageView.setBackground(fqd.X(0, 285212671, 16, 16));
        imageView.setImageResource(R.drawable.ic_ab_back);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setOnClickListener(new nsa(this, (byte) 7));
        y4h.a(imageView);
        frameLayout.addView(imageView, hyg.d(32, 32.0f, 51, 12.0f, 14.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.h2 = imageView2;
        imageView2.setBackground(fqd.X(0, 285212671, 16, 16));
        imageView2.setImageResource(R.drawable.filled_gift_pause_24);
        imageView2.setScaleType(scaleType);
        imageView2.setOnClickListener(new o59(this, arrayList, (byte) 18));
        y4h.a(imageView2);
        frameLayout.addView(imageView2, hyg.d(32, 32.0f, 53, 0.0f, 14.0f, 12.0f, 0.0f));
        TextView textView = new TextView(context);
        textView.setTypeface(an.o());
        textView.setTextSize(1, 21.0f);
        textView.setText(str);
        int i5 = 17;
        textView.setGravity(17);
        textView.setTextColor(-1);
        TextView m = g09.m(frameLayout, textView, hyg.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 102.0f), context);
        this.j2 = m;
        float f = 13.0f;
        rw2.q(13.0f, 1, 2131749938, m, null);
        m.setGravity(17);
        int i6 = -1879048193;
        m.setTextColor(-1879048193);
        frameLayout.addView(m, hyg.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 82.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.S1 = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setClipChildren(false);
        this.T1 = new ya1[3];
        this.d2 = new i9b(context, bqdVar, new sw9(this, (byte) 11));
        int i7 = 0;
        while (true) {
            ya1[] ya1VarArr = this.T1;
            float f2 = f;
            if (i7 >= ya1VarArr.length) {
                this.f2.addView(this.S1, hyg.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 18.0f));
                this.b.addView(this.f2, hyg.e(-1, q28.l5, 55));
                int U02 = U0();
                View view = new View(context);
                this.k2 = view;
                view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{fr2.p(U02, q28.p2), U02 & 16777215}));
                view.setAlpha(0.0f);
                FrameLayout.LayoutParams e = hyg.e(-1, 0, 48);
                e.height = an.m;
                this.b.addView(view, e);
                this.d2.setPadding(an.M(8.0f), an.M(8.0f), an.M(8.0f), an.M(8.0f));
                eo0 c3 = this.m2.c(this.d2, null, false);
                c3.r(an.M(4.0f));
                c3.s(an.M(28.0f));
                c3.q(new xn0(fqd.X5, bqdVar));
                this.d2.setBackground(c3);
                this.b.addView(this.d2, hyg.d(q28.q4, 64.0f, 81, 0.0f, 0.0f, 0.0f, 5.0f));
                this.n2 = new f9b((TL_stars.starGiftAttributeBackdrop) svd.d(arrayList, TL_stars.starGiftAttributeBackdrop.class), (TL_stars.starGiftAttributePattern) svd.d(arrayList, TL_stars.starGiftAttributePattern.class), (TL_stars.starGiftAttributeModel) svd.d(arrayList, TL_stars.starGiftAttributeModel.class));
                this.e2.O(false);
                Y0(false);
                pn9 pn9Var = this.m1;
                ViewGroup viewGroup = this.b;
                Objects.requireNonNull(pn9Var);
                this.q2 = new gme(pn9Var, viewGroup, new jo5(pn9Var, (byte) 0));
                this.Y0.i(this.b);
                this.Y0.a = new b9b(this);
                return;
            }
            ya1 ya1Var = new ya1(context);
            ya1Var.setClipChildren(false);
            ip ipVar = new ip(context, true, false, false);
            ya1Var.c = ipVar;
            ipVar.setTypeface(an.o());
            ipVar.setTextSize(an.M(f2));
            ipVar.setTextColor(i3);
            ipVar.setGravity(i5);
            ya1Var.addView(ipVar, hyg.d(-1, 16.0f, 49, 4.0f, 6.0f, 4.0f, 0.0f));
            TextView textView2 = new TextView(context);
            ya1Var.b = textView2;
            textView2.setTextSize(1, 12.0f);
            textView2.setTextColor(i6);
            textView2.setGravity(i5);
            ya1Var.addView(textView2, hyg.d(-1, -2.0f, 49, 4.0f, 20.0f, 4.0f, 0.0f));
            ip ipVar2 = new ip(context, false, false, false);
            ya1Var.d = ipVar2;
            ipVar2.setTypeface(an.o());
            ipVar2.setTextColor(i3);
            ipVar2.setGravity(5);
            ipVar2.getDrawable().U = true;
            ipVar2.setTextSize(an.M(11.0f));
            ipVar2.setPadding(an.M(4.0f), an.M(1.0f), an.M(4.0f), an.M(1.0f));
            ipVar2.setSizeableBackground(new ucb(an.M(10.0f), 285212671));
            ya1Var.addView(ipVar2, hyg.d(-1, 16.0f, 53, 0.0f, -9.0f, -4.0f, 0.0f));
            ya1VarArr[i7] = ya1Var;
            if (i7 == 0) {
                ((TextView) this.T1[i7].b).setText(oo6.M0(2131749315, null));
            } else if (i7 == 1) {
                ((TextView) this.T1[i7].b).setText(oo6.M0(2131749332, null));
            } else if (i7 == 2) {
                ((TextView) this.T1[i7].b).setText(oo6.M0(2131749313, null));
            }
            y4h.a(this.T1[i7]);
            this.T1[i7].setOnClickListener(new v0(this, i7, (byte) 26));
            this.T1[i7].setBackground(fqd.X(0, 285212671, 10, 10));
            LinearLayout linearLayout2 = this.S1;
            ya1[] ya1VarArr2 = this.T1;
            linearLayout2.addView(ya1VarArr2[i7], hyg.q(0, 42, 1.0f, 7, 0, 0, i7 != ya1VarArr2.length - 1 ? 11 : 0, 0));
            i7++;
            f = f2;
            i3 = -1;
            i5 = 17;
            i6 = -1879048193;
        }
    }

    public static double V0(TL_stars.StarGiftAttribute starGiftAttribute) {
        r7c r7cVar = starGiftAttribute.rarity;
        if (r7cVar instanceof s7c) {
            return ((s7c) r7cVar).permille;
        }
        if (r7cVar instanceof u7c) {
            return 0.01d;
        }
        if (r7cVar instanceof t7c) {
            return 0.02d;
        }
        if (r7cVar instanceof v7c) {
            return 0.03d;
        }
        return r7cVar instanceof w7c ? 0.04d : 0.0d;
    }

    @Override // e11
    public final on9 C0(pn9 pn9Var) {
        e9b e9bVar = new e9b(this, this.m1, getContext(), this.R1, new hy8(this, (byte) 25), this.K0);
        this.e2 = e9bVar;
        e9bVar.r = false;
        return e9bVar;
    }

    @Override // e11
    public final pn9 D0(Context context) {
        return new uca(this, context, this.K0, (byte) 5);
    }

    @Override // e11
    public final CharSequence F0() {
        return null;
    }

    @Override // d01
    public final boolean Q(float f, float f2) {
        FrameLayout frameLayout = this.f2;
        return frameLayout.getVisibility() == 0 && frameLayout.getY() > f2;
    }

    public final int U0() {
        return fr2.f(0.1f, fqd.u0(fqd.c5, this.K0), fqd.u0(fqd.b5, this.K0));
    }

    public final boolean W0(f9b f9bVar) {
        if (this.t2 == 1) {
            return false;
        }
        int i = this.d2.s;
        f9b f9bVar2 = this.n2;
        if (f9bVar2 == null) {
            return false;
        }
        if (i == 1) {
            if (f9bVar.a != f9bVar2.a) {
                return false;
            }
        } else if (i == 2) {
            if (f9bVar.b != f9bVar2.b) {
                return false;
            }
        } else if (i != 0 || f9bVar.c != f9bVar2.c) {
            return false;
        }
        return true;
    }

    public final void X0(int i) {
        if (this.t2 == i) {
            return;
        }
        this.t2 = i;
        this.h2.setImageResource(i == 2 ? R.drawable.filled_gift_play_24 : R.drawable.filled_gift_pause_24);
        this.j2.setText(oo6.M0(i == 2 ? 2131749937 : 2131749938, null));
        Z0();
    }

    public final void Y0(boolean z) {
        d9b d9bVar = this.i2;
        if (d9bVar.getUpgradeImageViewAttribute() == null || d9bVar.getUpgradeBackdropAttribute() == null || d9bVar.getUpgradePatternAttribute() == null) {
            return;
        }
        ya1[] ya1VarArr = this.T1;
        ((ip) ya1VarArr[0].c).c(d9bVar.getUpgradeImageViewAttribute().name, z, true);
        ((ip) ya1VarArr[0].d).setText(hdb.y1(d9bVar.getUpgradeImageViewAttribute().rarity, new Integer[1]));
        ((ip) ya1VarArr[1].c).c(d9bVar.getUpgradeBackdropAttribute().name, z, true);
        ((ip) ya1VarArr[1].d).c(fc.R0(d9bVar.getUpgradeBackdropAttribute().getRarityPermille()), z, true);
        ((ip) ya1VarArr[2].c).c(d9bVar.getUpgradePatternAttribute().name, z, true);
        ((ip) ya1VarArr[2].d).c(fc.R0(d9bVar.getUpgradePatternAttribute().getRarityPermille()), z, true);
    }

    public final void Z0() {
        h9b h9bVar;
        f9b f9bVar;
        pn9 pn9Var = this.m1;
        int childCount = pn9Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = pn9Var.getChildAt(i);
            if ((childAt instanceof h9b) && (f9bVar = (h9bVar = (h9b) childAt).w) != null) {
                boolean W0 = W0(f9bVar);
                h9bVar.c.f(W0, true);
                h9bVar.r.a(W0, true);
            }
        }
    }

    @Override // d01
    public final void i0() {
        WindowInsets windowInsets = this.f;
        int systemWindowInsetBottom = windowInsets != null ? windowInsets.getSystemWindowInsetBottom() : 0;
        if (this.r2 != systemWindowInsetBottom) {
            this.r2 = systemWindowInsetBottom;
            this.m1.setPadding(an.M(16.0f), 0, an.M(16.0f), an.M(74.0f) + systemWindowInsetBottom);
            i9b i9bVar = this.d2;
            ((ViewGroup.MarginLayoutParams) i9bVar.getLayoutParams()).bottomMargin = an.M(5.0f) + this.r2;
            i9bVar.requestLayout();
        }
    }

    @Override // d01
    public final void j0() {
        this.Y0.g();
    }

    @Override // d01
    public final void m0() {
        super.m0();
        try {
            int U0 = U0();
            if (U0 != this.s2) {
                this.s2 = U0;
                p0(U0);
                View view = this.k2;
                if (view != null && (view.getBackground() instanceof GradientDrawable)) {
                    ((GradientDrawable) view.getBackground()).setColors(new int[]{fr2.p(U0, q28.p2), U0 & 16777215});
                }
            }
            i9b i9bVar = this.d2;
            if (i9bVar != null) {
                int i = fqd.Fl;
                bqd bqdVar = i9bVar.r;
                int q1 = fqd.q1(0.09411765f, fqd.u0(i, bqdVar));
                fqd.q1(0.1254902f, fqd.u0(i, bqdVar));
                i9bVar.e.setColor(q1);
                i9bVar.invalidate();
            }
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }
}
