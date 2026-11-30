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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class sta extends oy0 {
    public final int S1;
    public final LinearLayout T1;
    public final c81[] U1;
    public final ArrayList V1;
    public final ArrayList W1;
    public final ArrayList X1;
    public final ArrayList Y1;
    public final ge0 Z1;
    public final ge0 a2;
    public final ge0 b2;
    public final z74 c2;
    public final lta d2;
    public final rta e2;
    public nta f2;
    public final FrameLayout g2;
    public final ImageView h2;
    public final ImageView i2;
    public final mta j2;
    public final TextView k2;
    public final View l2;
    public final dr3 m2;
    public final ll0 n2;
    public ota o2;
    public final boolean p2;
    public boolean q2;
    public final ckc r2;
    public int s2;
    public int t2;
    public int u2;

    public sta(Context context, kqb kqbVar, int i, String str, ArrayList arrayList, boolean z) {
        super(context, null, false, false, kqbVar);
        ll0 ll0Var;
        byte b = 1;
        this.u2 = 1;
        this.S1 = i;
        this.p2 = z;
        ArrayList c = svb.c(TL_stars.starGiftAttributeBackdrop.class, arrayList);
        this.V1 = c;
        ge0 ge0Var = new ge0(c);
        this.Z1 = ge0Var;
        ge0Var.b = false;
        ArrayList c2 = svb.c(TL_stars.starGiftAttributePattern.class, arrayList);
        this.W1 = c2;
        ge0 ge0Var2 = new ge0(c2);
        this.a2 = ge0Var2;
        ge0Var2.b = false;
        this.X1 = svb.c(TL_stars.starGiftAttributeModel.class, arrayList);
        ArrayList arrayList2 = new ArrayList();
        this.Y1 = arrayList2;
        if (z) {
            int i2 = 0;
            while (i2 < this.X1.size()) {
                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) this.X1.get(i2);
                if (stargiftattributemodel.rarity instanceof TL_stars.TL_starGiftAttributeRarity) {
                    this.Y1.add(stargiftattributemodel);
                    this.X1.remove(i2);
                    i2--;
                }
                i2++;
            }
        } else {
            arrayList2.clear();
        }
        List.-EL.sort(this.V1, Comparator$-CC.comparingDouble(new hr7((byte) 3)));
        List.-EL.sort(this.W1, Comparator$-CC.comparingDouble(new hr7((byte) 4)));
        List.-EL.sort(this.X1, Comparator$-CC.comparingDouble(new hr7((byte) 5)));
        List.-EL.sort(this.Y1, Comparator$-CC.comparingDouble(new hr7((byte) 5)));
        ge0 ge0Var3 = new ge0(this.X1);
        this.b2 = ge0Var3;
        ge0Var3.b = false;
        ViewParent parent = this.o1.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.o1);
        }
        this.F1 = false;
        this.E1 = gl.M(6.0f);
        this.x = true;
        int Z0 = Z0();
        this.t2 = Z0;
        s0(Z0);
        J();
        l05 d = this.X0.d(new kta(this));
        if (Build.VERSION.SDK_INT < 31 || !kha.f()) {
            this.m2 = null;
            ll0 ll0Var2 = new ll0(d, d, d);
            this.n2 = ll0Var2;
            ll0Var = ll0Var2;
        } else {
            dr3 dr3Var = new dr3(false);
            this.m2 = dr3Var;
            this.X0.a(dr3Var);
            o05 o05Var = new o05(d);
            o05Var.f = d;
            o05Var.d = dr3Var;
            o05Var.e = -2;
            ll0Var = new ll0(o05Var, o05Var, o05Var);
            this.n2 = ll0Var;
            ll0Var.k = true;
            int M = l96.e(262144) ? gl.M(8.0f) : gl.M(48.0f);
            ll0Var.d = M;
            ll0Var.e = M;
        }
        ll0Var.j = this.X0;
        z74 z74Var = new z74(3, false);
        this.c2 = z74Var;
        z74Var.O = new cr1(this, (byte) 17);
        this.n1.setPadding(gl.M(16.0f), 0, gl.M(16.0f), gl.M(74.0f));
        this.n1.setClipToPadding(false);
        this.n1.setLayoutManager(z74Var);
        this.n1.setSelectorType(9);
        this.n1.setSelectorDrawableColor(0);
        this.n1.j(new cb8(this, (byte) 25));
        this.X0.b(this.n1);
        lta ltaVar = new lta();
        this.d2 = ltaVar;
        ltaVar.C = false;
        ltaVar.m = false;
        ltaVar.n(280L);
        ltaVar.o(t43.h);
        ltaVar.D = (byte) 30;
        this.n1.setItemAnimator(ltaVar);
        FrameLayout frameLayout = new FrameLayout(context);
        this.g2 = frameLayout;
        frameLayout.setClipChildren(false);
        mta mtaVar = new mta(this, context, kqbVar, new epa(this, (byte) 2), new x00(b), new x00(b), new x00(b), new x00(b), new x00(b), new x00(b));
        this.j2 = mtaVar;
        mtaVar.d(new mwa(1, 1));
        mtaVar.setPreviewingAttributes(arrayList);
        mtaVar.removeView(mtaVar.Q);
        int i3 = -1;
        frameLayout.addView(mtaVar, que.c(-1.0f, -1));
        int i4 = this.u0;
        frameLayout.setPadding(i4, 0, i4, 0);
        ImageView imageView = new ImageView(context);
        this.h2 = imageView;
        imageView.setBackground(pqb.Z(0, 285212671, 16, 16));
        imageView.setImageResource(R.drawable.ic_ab_back);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setOnClickListener(new up8(this, (byte) 29));
        g1f.a(imageView);
        frameLayout.addView(imageView, que.d(32, 32.0f, 51, 12.0f, 14.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.i2 = imageView2;
        imageView2.setBackground(pqb.Z(0, 285212671, 16, 16));
        imageView2.setImageResource(R.drawable.filled_gift_pause_24);
        imageView2.setScaleType(scaleType);
        imageView2.setOnClickListener(new sz8(this, arrayList, (byte) 15));
        g1f.a(imageView2);
        frameLayout.addView(imageView2, que.d(32, 32.0f, 53, 0.0f, 14.0f, 12.0f, 0.0f));
        TextView textView = new TextView(context);
        textView.setTypeface(gl.o());
        textView.setTextSize(1, 21.0f);
        textView.setText(str);
        int i5 = 17;
        textView.setGravity(17);
        textView.setTextColor(-1);
        TextView l = km8.l(frameLayout, textView, que.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 102.0f), context);
        this.k2 = l;
        float f = 13.0f;
        ks2.r(13.0f, 1, 2131750011, l, null);
        l.setGravity(17);
        int i6 = -1879048193;
        l.setTextColor(-1879048193);
        frameLayout.addView(l, que.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 82.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.T1 = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setClipChildren(false);
        this.U1 = new c81[3];
        this.e2 = new rta(context, kqbVar, new ak9(this, (byte) 7));
        int i7 = 0;
        while (true) {
            c81[] c81VarArr = this.U1;
            if (i7 >= c81VarArr.length) {
                this.g2.addView(this.T1, que.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 18.0f));
                this.b.addView(this.g2, que.e(-1, ep7.l5, 55));
                int Z02 = Z0();
                View view = new View(context);
                this.l2 = view;
                view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{en2.o(Z02, ep7.p2), Z02 & 16777215}));
                view.setAlpha(0.0f);
                FrameLayout.LayoutParams e = que.e(-1, 0, 48);
                e.height = gl.m;
                this.b.addView(view, e);
                this.e2.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
                jl0 c3 = this.n2.c(this.e2, null, false);
                c3.r(gl.M(4.0f));
                c3.s(gl.M(28.0f));
                c3.q(new cl0(pqb.d6, kqbVar));
                this.e2.setBackground(c3);
                this.b.addView(this.e2, que.d(ep7.q4, 64.0f, 81, 0.0f, 0.0f, 0.0f, 5.0f));
                this.o2 = new ota((TL_stars.starGiftAttributeBackdrop) svb.d(arrayList, TL_stars.starGiftAttributeBackdrop.class), (TL_stars.starGiftAttributePattern) svb.d(arrayList, TL_stars.starGiftAttributePattern.class), (TL_stars.starGiftAttributeModel) svb.d(arrayList, TL_stars.starGiftAttributeModel.class));
                this.f2.O(false);
                d1(false);
                l99 l99Var = this.n1;
                ViewGroup viewGroup = this.b;
                Objects.requireNonNull(l99Var);
                this.r2 = new ckc(l99Var, viewGroup, new fd5(l99Var, (byte) 0));
                this.X0.i(this.b);
                sz4 sz4Var = this.X0;
                sz4Var.a = new kta(this);
                sz4Var.d = new d05(gl.M(48.0f));
                return;
            }
            c81 c81Var = new c81(context);
            float f2 = f;
            c81Var.setClipChildren(false);
            hn hnVar = new hn(context, true, false, false);
            c81Var.c = hnVar;
            hnVar.setTypeface(gl.o());
            hnVar.setTextSize(gl.M(f2));
            hnVar.setTextColor(i3);
            hnVar.setGravity(i5);
            c81Var.addView(hnVar, que.d(-1, 16.0f, 49, 4.0f, 6.0f, 4.0f, 0.0f));
            TextView textView2 = new TextView(context);
            c81Var.b = textView2;
            textView2.setTextSize(1, 12.0f);
            textView2.setTextColor(i6);
            textView2.setGravity(i5);
            c81Var.addView(textView2, que.d(-1, -2.0f, 49, 4.0f, 20.0f, 4.0f, 0.0f));
            hn hnVar2 = new hn(context, false, false, false);
            c81Var.d = hnVar2;
            hnVar2.setTypeface(gl.o());
            hnVar2.setTextColor(i3);
            hnVar2.setGravity(5);
            hnVar2.getDrawable().U = true;
            hnVar2.setTextSize(gl.M(11.0f));
            hnVar2.setPadding(gl.M(4.0f), gl.M(1.0f), gl.M(4.0f), gl.M(1.0f));
            hnVar2.setSizeableBackground(new xwa(gl.M(10.0f), 285212671));
            c81Var.addView(hnVar2, que.d(-1, 16.0f, 53, 0.0f, -9.0f, -4.0f, 0.0f));
            c81VarArr[i7] = c81Var;
            if (i7 == 0) {
                ((TextView) this.U1[i7].b).setText(sc6.M0(2131749407, null));
            } else if (i7 == 1) {
                ((TextView) this.U1[i7].b).setText(sc6.M0(2131749424, null));
            } else if (i7 == 2) {
                ((TextView) this.U1[i7].b).setText(sc6.M0(2131749405, null));
            }
            g1f.a(this.U1[i7]);
            this.U1[i7].setOnClickListener(new w0(this, i7, (byte) 24));
            this.U1[i7].setBackground(pqb.Z(0, 285212671, 10, 10));
            LinearLayout linearLayout2 = this.T1;
            c81[] c81VarArr2 = this.U1;
            linearLayout2.addView(c81VarArr2[i7], que.q(0, 42, 1.0f, 7, 0, 0, i7 != c81VarArr2.length - 1 ? 11 : 0, 0));
            i7++;
            f = f2;
            i3 = -1;
            i5 = 17;
            i6 = -1879048193;
        }
    }

    public static double a1(TL_stars.StarGiftAttribute starGiftAttribute) {
        TL_stars.StarGiftAttributeRarity starGiftAttributeRarity = starGiftAttribute.rarity;
        if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarity) {
            return ((TL_stars.TL_starGiftAttributeRarity) starGiftAttributeRarity).permille;
        }
        if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityLegendary) {
            return 0.01d;
        }
        if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityEpic) {
            return 0.02d;
        }
        if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityRare) {
            return 0.03d;
        }
        return starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityUncommon ? 0.04d : 0.0d;
    }

    @Override // oy0
    public final k99 H0(l99 l99Var) {
        nta ntaVar = new nta(this, this.n1, getContext(), this.S1, new jl8(this, (byte) 23), this.J0);
        this.f2 = ntaVar;
        ntaVar.r = false;
        return ntaVar;
    }

    @Override // oy0
    public final l99 I0(Context context) {
        return new ry9(this, context, this.J0, (byte) 4);
    }

    @Override // oy0
    public final CharSequence K0() {
        return null;
    }

    @Override // nx0
    public final boolean U(float f, float f2) {
        FrameLayout frameLayout = this.g2;
        return frameLayout.getVisibility() == 0 && frameLayout.getY() > f2;
    }

    public final int Z0() {
        return en2.f(0.1f, pqb.v0(pqb.i5, this.J0), pqb.v0(pqb.h5, this.J0));
    }

    public final boolean b1(ota otaVar) {
        if (this.u2 == 1) {
            return false;
        }
        int i = this.e2.s;
        ota otaVar2 = this.o2;
        if (otaVar2 == null) {
            return false;
        }
        if (i == 1) {
            if (otaVar.a != otaVar2.a) {
                return false;
            }
        } else if (i == 2) {
            if (otaVar.b != otaVar2.b) {
                return false;
            }
        } else if (i != 0 || otaVar.c != otaVar2.c) {
            return false;
        }
        return true;
    }

    public final void c1(int i) {
        if (this.u2 == i) {
            return;
        }
        this.u2 = i;
        this.i2.setImageResource(i == 2 ? R.drawable.filled_gift_play_24 : R.drawable.filled_gift_pause_24);
        this.k2.setText(sc6.M0(i == 2 ? 2131750010 : 2131750011, null));
        e1();
    }

    public final void d1(boolean z) {
        mta mtaVar = this.j2;
        if (mtaVar.getUpgradeImageViewAttribute() == null || mtaVar.getUpgradeBackdropAttribute() == null || mtaVar.getUpgradePatternAttribute() == null) {
            return;
        }
        c81[] c81VarArr = this.U1;
        ((hn) c81VarArr[0].c).c(mtaVar.getUpgradeImageViewAttribute().name, z, true);
        ((hn) c81VarArr[0].d).setText(kxa.A1(mtaVar.getUpgradeImageViewAttribute().rarity, new Integer[1]));
        ((hn) c81VarArr[1].c).c(mtaVar.getUpgradeBackdropAttribute().name, z, true);
        ((hn) c81VarArr[1].d).c(bc.I0(mtaVar.getUpgradeBackdropAttribute().getRarityPermille()), z, true);
        ((hn) c81VarArr[2].c).c(mtaVar.getUpgradePatternAttribute().name, z, true);
        ((hn) c81VarArr[2].d).c(bc.I0(mtaVar.getUpgradePatternAttribute().getRarityPermille()), z, true);
    }

    public final void e1() {
        qta qtaVar;
        ota otaVar;
        l99 l99Var = this.n1;
        int childCount = l99Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = l99Var.getChildAt(i);
            if ((childAt instanceof qta) && (otaVar = (qtaVar = (qta) childAt).w) != null) {
                boolean b1 = b1(otaVar);
                qtaVar.c.f(b1, true);
                qtaVar.r.a(b1, true);
            }
        }
    }

    @Override // nx0
    public final void m0() {
        WindowInsets windowInsets = this.h;
        int systemWindowInsetBottom = windowInsets != null ? windowInsets.getSystemWindowInsetBottom() : 0;
        if (this.s2 != systemWindowInsetBottom) {
            this.s2 = systemWindowInsetBottom;
            this.n1.setPadding(gl.M(16.0f), 0, gl.M(16.0f), gl.M(74.0f) + systemWindowInsetBottom);
            rta rtaVar = this.e2;
            ((ViewGroup.MarginLayoutParams) rtaVar.getLayoutParams()).bottomMargin = gl.M(5.0f) + this.s2;
            rtaVar.requestLayout();
        }
    }

    @Override // nx0
    public final void p0() {
        super.p0();
        try {
            int Z0 = Z0();
            if (Z0 != this.t2) {
                this.t2 = Z0;
                s0(Z0);
                View view = this.l2;
                if (view != null && (view.getBackground() instanceof GradientDrawable)) {
                    ((GradientDrawable) view.getBackground()).setColors(new int[]{en2.o(Z0, ep7.p2), Z0 & 16777215});
                }
            }
            rta rtaVar = this.e2;
            if (rtaVar != null) {
                int i = pqb.Nl;
                kqb kqbVar = rtaVar.r;
                int p1 = pqb.p1(0.09411765f, pqb.v0(i, kqbVar));
                pqb.p1(0.1254902f, pqb.v0(i, kqbVar));
                rtaVar.e.setColor(p1);
                rtaVar.invalidate();
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override // nx0
    public final void x() {
        this.X0.g();
    }
}
