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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class pab extends k11 {
    public final int R1;
    public final LinearLayout S1;
    public final fb1[] T1;
    public final ArrayList U1;
    public final ArrayList V1;
    public final ArrayList W1;
    public final ArrayList X1;
    public final bh0 Y1;
    public final bh0 Z1;
    public final bh0 a2;
    public final df4 b2;
    public final iab c2;
    public final oab d2;
    public kab e2;
    public final FrameLayout f2;
    public final ImageView g2;
    public final ImageView h2;
    public final jab i2;
    public final TextView j2;
    public final View k2;
    public final qx3 l2;
    public final ko0 m2;
    public lab n2;
    public final boolean o2;
    public boolean p2;
    public final p4d q2;
    public int r2;
    public int s2;
    public int t2;

    public pab(Context context, h8c h8cVar, int i, String str, ArrayList arrayList, boolean z) {
        super(context, (e) null, false, false, h8cVar);
        ko0 ko0Var;
        byte b = 1;
        this.t2 = 1;
        this.R1 = i;
        this.o2 = z;
        ArrayList c = aec.c(TL_stars.starGiftAttributeBackdrop.class, arrayList);
        this.U1 = c;
        bh0 bh0Var = new bh0(c);
        this.Y1 = bh0Var;
        bh0Var.b = false;
        ArrayList c2 = aec.c(TL_stars.starGiftAttributePattern.class, arrayList);
        this.V1 = c2;
        bh0 bh0Var2 = new bh0(c2);
        this.Z1 = bh0Var2;
        bh0Var2.b = false;
        this.W1 = aec.c(TL_stars.starGiftAttributeModel.class, arrayList);
        ArrayList arrayList2 = new ArrayList();
        this.X1 = arrayList2;
        if (z) {
            int i2 = 0;
            while (i2 < this.W1.size()) {
                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) this.W1.get(i2);
                if (stargiftattributemodel.rarity instanceof TL_stars.TL_starGiftAttributeRarity) {
                    this.X1.add(stargiftattributemodel);
                    this.W1.remove(i2);
                    i2--;
                }
                i2++;
            }
        } else {
            arrayList2.clear();
        }
        List.-EL.sort(this.U1, Comparator$-CC.comparingDouble(new l58((byte) 3)));
        List.-EL.sort(this.V1, Comparator$-CC.comparingDouble(new l58((byte) 4)));
        List.-EL.sort(this.W1, Comparator$-CC.comparingDouble(new l58((byte) 5)));
        List.-EL.sort(this.X1, Comparator$-CC.comparingDouble(new l58((byte) 5)));
        bh0 bh0Var3 = new bh0(this.W1);
        this.a2 = bh0Var3;
        bh0Var3.b = false;
        ViewParent parent = this.n1.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.n1);
        }
        this.E1 = false;
        this.D1 = cn.M(6.0f);
        this.w = true;
        int U0 = U0();
        this.s2 = U0;
        o0(U0);
        E();
        hb5 d = this.Y0.d(new hab(this));
        if (Build.VERSION.SDK_INT < 31 || !yxa.f()) {
            this.l2 = null;
            ko0 ko0Var2 = new ko0(d, d, d);
            this.m2 = ko0Var2;
            ko0Var = ko0Var2;
        } else {
            qx3 qx3Var = new qx3(false);
            this.l2 = qx3Var;
            this.Y0.a(qx3Var);
            lb5 lb5Var = new lb5(d);
            lb5Var.f = d;
            lb5Var.d = qx3Var;
            lb5Var.e = -2;
            ko0Var = new ko0(lb5Var, lb5Var, lb5Var);
            this.m2 = ko0Var;
            ko0Var.k = true;
            int M = ol6.e(262144) ? cn.M(8.0f) : cn.M(48.0f);
            ko0Var.d = M;
            ko0Var.e = M;
        }
        ko0Var.j = this.Y0;
        df4 df4Var = new df4(3, false);
        this.b2 = df4Var;
        df4Var.O = new wt0(this, (byte) 18);
        this.m1.setPadding(cn.M(16.0f), 0, cn.M(16.0f), cn.M(74.0f));
        this.m1.setClipToPadding(false);
        this.m1.setLayoutManager(df4Var);
        this.m1.setSelectorType(9);
        this.m1.setSelectorDrawableColor(0);
        this.m1.l(new lk7(this, (byte) 29));
        this.Y0.b(this.m1);
        iab iabVar = new iab();
        this.c2 = iabVar;
        iabVar.C = false;
        iabVar.m = false;
        iabVar.n(280L);
        iabVar.o(m93.h);
        iabVar.D = (byte) 30;
        this.m1.setItemAnimator(iabVar);
        FrameLayout frameLayout = new FrameLayout(context);
        this.f2 = frameLayout;
        frameLayout.setClipChildren(false);
        jab jabVar = new jab(this, context, h8cVar, new fka(this, (byte) 27), new q30(b), new q30(b), new q30(b), new q30(b), new q30(b), new q30(b));
        this.i2 = jabVar;
        jabVar.d(new odb(1, 1));
        jabVar.setPreviewingAttributes(arrayList);
        jabVar.removeView(jabVar.U);
        int i3 = -1;
        frameLayout.addView(jabVar, mgf.c(-1.0f, -1));
        int i4 = this.v0;
        frameLayout.setPadding(i4, 0, i4, 0);
        ImageView imageView = new ImageView(context);
        this.g2 = imageView;
        imageView.setBackground(l8c.X(0, 285212671, 16, 16));
        imageView.setImageResource(R.drawable.ic_ab_back);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setOnClickListener(new rxa(this, (byte) 6));
        anf.a(imageView);
        frameLayout.addView(imageView, mgf.d(32, 32.0f, 51, 12.0f, 14.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.h2 = imageView2;
        imageView2.setBackground(l8c.X(0, 285212671, 16, 16));
        imageView2.setImageResource(R.drawable.filled_gift_pause_24);
        imageView2.setScaleType(scaleType);
        imageView2.setOnClickListener(new s69(this, arrayList, (byte) 18));
        anf.a(imageView2);
        frameLayout.addView(imageView2, mgf.d(32, 32.0f, 53, 0.0f, 14.0f, 12.0f, 0.0f));
        TextView textView = new TextView(context);
        textView.setTypeface(cn.o());
        textView.setTextSize(1, 21.0f);
        textView.setText(str);
        int i5 = 17;
        textView.setGravity(17);
        textView.setTextColor(-1);
        TextView m = j19.m(frameLayout, textView, mgf.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 102.0f), context);
        this.j2 = m;
        float f = 13.0f;
        ax2.q(13.0f, 1, 2131749939, m, null);
        m.setGravity(17);
        int i6 = -1879048193;
        m.setTextColor(-1879048193);
        frameLayout.addView(m, mgf.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 82.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.S1 = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setClipChildren(false);
        this.T1 = new fb1[3];
        this.d2 = new oab(context, h8cVar, new fz9(this, (byte) 11));
        int i7 = 0;
        while (true) {
            fb1[] fb1VarArr = this.T1;
            float f2 = f;
            if (i7 >= fb1VarArr.length) {
                this.f2.addView(this.S1, mgf.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 18.0f));
                this.b.addView(this.f2, mgf.e(-1, j38.l5, 55));
                int U02 = U0();
                View view = new View(context);
                this.k2 = view;
                view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{or2.p(U02, j38.p2), U02 & 16777215}));
                view.setAlpha(0.0f);
                FrameLayout.LayoutParams e = mgf.e(-1, 0, 48);
                e.height = cn.m;
                this.b.addView(view, e);
                this.d2.setPadding(cn.M(8.0f), cn.M(8.0f), cn.M(8.0f), cn.M(8.0f));
                io0 c3 = this.m2.c(this.d2, null, false);
                c3.r(cn.M(4.0f));
                c3.s(cn.M(28.0f));
                c3.q(new bo0(l8c.X5, h8cVar));
                this.d2.setBackground(c3);
                this.b.addView(this.d2, mgf.d(j38.q4, 64.0f, 81, 0.0f, 0.0f, 0.0f, 5.0f));
                this.n2 = new lab((TL_stars.starGiftAttributeBackdrop) aec.d(arrayList, TL_stars.starGiftAttributeBackdrop.class), (TL_stars.starGiftAttributePattern) aec.d(arrayList, TL_stars.starGiftAttributePattern.class), (TL_stars.starGiftAttributeModel) aec.d(arrayList, TL_stars.starGiftAttributeModel.class));
                this.e2.O(false);
                Y0(false);
                uo9 uo9Var = this.m1;
                ViewGroup viewGroup = this.b;
                Objects.requireNonNull(uo9Var);
                this.q2 = new p4d(uo9Var, viewGroup, new uo5(uo9Var, (byte) 0));
                this.Y0.i(this.b);
                this.Y0.a = new hab(this);
                return;
            }
            fb1 fb1Var = new fb1(context);
            fb1Var.setClipChildren(false);
            kp kpVar = new kp(context, true, false, false);
            fb1Var.c = kpVar;
            kpVar.setTypeface(cn.o());
            kpVar.setTextSize(cn.M(f2));
            kpVar.setTextColor(i3);
            kpVar.setGravity(i5);
            fb1Var.addView(kpVar, mgf.d(-1, 16.0f, 49, 4.0f, 6.0f, 4.0f, 0.0f));
            TextView textView2 = new TextView(context);
            fb1Var.b = textView2;
            textView2.setTextSize(1, 12.0f);
            textView2.setTextColor(i6);
            textView2.setGravity(i5);
            fb1Var.addView(textView2, mgf.d(-1, -2.0f, 49, 4.0f, 20.0f, 4.0f, 0.0f));
            kp kpVar2 = new kp(context, false, false, false);
            fb1Var.d = kpVar2;
            kpVar2.setTypeface(cn.o());
            kpVar2.setTextColor(i3);
            kpVar2.setGravity(5);
            kpVar2.getDrawable().U = true;
            kpVar2.setTextSize(cn.M(11.0f));
            kpVar2.setPadding(cn.M(4.0f), cn.M(1.0f), cn.M(4.0f), cn.M(1.0f));
            kpVar2.setSizeableBackground(new zdb(cn.M(10.0f), 285212671));
            fb1Var.addView(kpVar2, mgf.d(-1, 16.0f, 53, 0.0f, -9.0f, -4.0f, 0.0f));
            fb1VarArr[i7] = fb1Var;
            if (i7 == 0) {
                ((TextView) this.T1[i7].b).setText(xo6.M0(2131749312, null));
            } else if (i7 == 1) {
                ((TextView) this.T1[i7].b).setText(xo6.M0(2131749329, null));
            } else if (i7 == 2) {
                ((TextView) this.T1[i7].b).setText(xo6.M0(2131749310, null));
            }
            anf.a(this.T1[i7]);
            this.T1[i7].setOnClickListener(new v0(this, i7, (byte) 26));
            this.T1[i7].setBackground(l8c.X(0, 285212671, 10, 10));
            LinearLayout linearLayout2 = this.S1;
            fb1[] fb1VarArr2 = this.T1;
            linearLayout2.addView(fb1VarArr2[i7], mgf.q(0, 42, 1.0f, 7, 0, 0, i7 != fb1VarArr2.length - 1 ? 11 : 0, 0));
            i7++;
            f = f2;
            i3 = -1;
            i5 = 17;
            i6 = -1879048193;
        }
    }

    public static double V0(TL_stars.StarGiftAttribute starGiftAttribute) {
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

    @Override // k11
    public final to9 C0(uo9 uo9Var) {
        kab kabVar = new kab(this, this.m1, getContext(), this.R1, new mz8(this, (byte) 25), this.K0);
        this.e2 = kabVar;
        kabVar.r = false;
        return kabVar;
    }

    @Override // k11
    public final uo9 D0(Context context) {
        return new bea(this, context, this.K0, (byte) 5);
    }

    @Override // k11
    public final CharSequence F0() {
        return null;
    }

    @Override // i01
    public final boolean Q(float f, float f2) {
        FrameLayout frameLayout = this.f2;
        return frameLayout.getVisibility() == 0 && frameLayout.getY() > f2;
    }

    public final int U0() {
        return or2.f(0.1f, l8c.u0(l8c.c5, this.K0), l8c.u0(l8c.b5, this.K0));
    }

    public final boolean W0(lab labVar) {
        if (this.t2 == 1) {
            return false;
        }
        int i = this.d2.s;
        lab labVar2 = this.n2;
        if (labVar2 == null) {
            return false;
        }
        if (i == 1) {
            if (labVar.a != labVar2.a) {
                return false;
            }
        } else if (i == 2) {
            if (labVar.b != labVar2.b) {
                return false;
            }
        } else if (i != 0 || labVar.c != labVar2.c) {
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
        this.j2.setText(xo6.M0(i == 2 ? 2131749938 : 2131749939, null));
        Z0();
    }

    public final void Y0(boolean z) {
        jab jabVar = this.i2;
        if (jabVar.getUpgradeImageViewAttribute() == null || jabVar.getUpgradeBackdropAttribute() == null || jabVar.getUpgradePatternAttribute() == null) {
            return;
        }
        fb1[] fb1VarArr = this.T1;
        ((kp) fb1VarArr[0].c).c(jabVar.getUpgradeImageViewAttribute().name, z, true);
        ((kp) fb1VarArr[0].d).setText(meb.y1(jabVar.getUpgradeImageViewAttribute().rarity, new Integer[1]));
        ((kp) fb1VarArr[1].c).c(jabVar.getUpgradeBackdropAttribute().name, z, true);
        ((kp) fb1VarArr[1].d).c(fc.R0(jabVar.getUpgradeBackdropAttribute().getRarityPermille()), z, true);
        ((kp) fb1VarArr[2].c).c(jabVar.getUpgradePatternAttribute().name, z, true);
        ((kp) fb1VarArr[2].d).c(fc.R0(jabVar.getUpgradePatternAttribute().getRarityPermille()), z, true);
    }

    public final void Z0() {
        nab nabVar;
        lab labVar;
        uo9 uo9Var = this.m1;
        int childCount = uo9Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = uo9Var.getChildAt(i);
            if ((childAt instanceof nab) && (labVar = (nabVar = (nab) childAt).w) != null) {
                boolean W0 = W0(labVar);
                nabVar.c.f(W0, true);
                nabVar.r.a(W0, true);
            }
        }
    }

    @Override // i01
    public final void h0() {
        WindowInsets windowInsets = this.f;
        int systemWindowInsetBottom = windowInsets != null ? windowInsets.getSystemWindowInsetBottom() : 0;
        if (this.r2 != systemWindowInsetBottom) {
            this.r2 = systemWindowInsetBottom;
            this.m1.setPadding(cn.M(16.0f), 0, cn.M(16.0f), cn.M(74.0f) + systemWindowInsetBottom);
            oab oabVar = this.d2;
            ((ViewGroup.MarginLayoutParams) oabVar.getLayoutParams()).bottomMargin = cn.M(5.0f) + this.r2;
            oabVar.requestLayout();
        }
    }

    @Override // i01
    public final void i0() {
        this.Y0.g();
    }

    @Override // i01
    public final void l0() {
        super.l0();
        try {
            int U0 = U0();
            if (U0 != this.s2) {
                this.s2 = U0;
                o0(U0);
                View view = this.k2;
                if (view != null && (view.getBackground() instanceof GradientDrawable)) {
                    ((GradientDrawable) view.getBackground()).setColors(new int[]{or2.p(U0, j38.p2), U0 & 16777215});
                }
            }
            oab oabVar = this.d2;
            if (oabVar != null) {
                int i = l8c.Fl;
                h8c h8cVar = oabVar.r;
                int q1 = l8c.q1(0.09411765f, l8c.u0(i, h8cVar));
                l8c.q1(0.1254902f, l8c.u0(i, h8cVar));
                oabVar.e.setColor(q1);
                oabVar.invalidate();
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }
}
