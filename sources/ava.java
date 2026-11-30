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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ava extends oy0 {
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
    public final b84 c2;
    public final tua d2;
    public final zua e2;
    public vua f2;
    public final FrameLayout g2;
    public final ImageView h2;
    public final ImageView i2;
    public final uua j2;
    public final TextView k2;
    public final View l2;
    public final gr3 m2;
    public final ll0 n2;
    public wua o2;
    public final boolean p2;
    public boolean q2;
    public final klc r2;
    public int s2;
    public int t2;
    public int u2;

    public ava(Context context, trb trbVar, int i, String str, ArrayList arrayList, boolean z) {
        super(context, null, false, false, trbVar);
        ll0 ll0Var;
        byte b = 1;
        this.u2 = 1;
        this.S1 = i;
        this.p2 = z;
        ArrayList c = ywb.c(TL_stars.starGiftAttributeBackdrop.class, arrayList);
        this.V1 = c;
        ge0 ge0Var = new ge0(c);
        this.Z1 = ge0Var;
        ge0Var.b = false;
        ArrayList c2 = ywb.c(TL_stars.starGiftAttributePattern.class, arrayList);
        this.W1 = c2;
        ge0 ge0Var2 = new ge0(c2);
        this.a2 = ge0Var2;
        ge0Var2.b = false;
        this.X1 = ywb.c(TL_stars.starGiftAttributeModel.class, arrayList);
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
        List.-EL.sort(this.V1, Comparator$-CC.comparingDouble(new ps7((byte) 3)));
        List.-EL.sort(this.W1, Comparator$-CC.comparingDouble(new ps7((byte) 4)));
        List.-EL.sort(this.X1, Comparator$-CC.comparingDouble(new ps7((byte) 5)));
        List.-EL.sort(this.Y1, Comparator$-CC.comparingDouble(new ps7((byte) 5)));
        ge0 ge0Var3 = new ge0(this.X1);
        this.b2 = ge0Var3;
        ge0Var3.b = false;
        ViewParent parent = this.o1.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.o1);
        }
        this.F1 = false;
        this.E1 = hl.M(6.0f);
        this.x = true;
        int Z0 = Z0();
        this.t2 = Z0;
        t0(Z0);
        J();
        g15 d = this.X0.d(new sua(this));
        if (Build.VERSION.SDK_INT < 31 || !qia.f()) {
            this.m2 = null;
            ll0 ll0Var2 = new ll0(d, d, d);
            this.n2 = ll0Var2;
            ll0Var = ll0Var2;
        } else {
            gr3 gr3Var = new gr3(false);
            this.m2 = gr3Var;
            this.X0.a(gr3Var);
            j15 j15Var = new j15(d);
            j15Var.f = d;
            j15Var.d = gr3Var;
            j15Var.e = -2;
            ll0Var = new ll0(j15Var, j15Var, j15Var);
            this.n2 = ll0Var;
            ll0Var.k = true;
            int M = oa6.e(262144) ? hl.M(8.0f) : hl.M(48.0f);
            ll0Var.d = M;
            ll0Var.e = M;
        }
        ll0Var.j = this.X0;
        b84 b84Var = new b84(3, false);
        this.c2 = b84Var;
        b84Var.O = new cr1(this, (byte) 17);
        this.n1.setPadding(hl.M(16.0f), 0, hl.M(16.0f), hl.M(74.0f));
        this.n1.setClipToPadding(false);
        this.n1.setLayoutManager(b84Var);
        this.n1.setSelectorType(9);
        this.n1.setSelectorDrawableColor(0);
        this.n1.j(new jc8(this, (byte) 25));
        this.X0.b(this.n1);
        tua tuaVar = new tua();
        this.d2 = tuaVar;
        tuaVar.C = false;
        tuaVar.m = false;
        tuaVar.n(280L);
        tuaVar.o(v43.h);
        tuaVar.D = (byte) 30;
        this.n1.setItemAnimator(tuaVar);
        FrameLayout frameLayout = new FrameLayout(context);
        this.g2 = frameLayout;
        frameLayout.setClipChildren(false);
        uua uuaVar = new uua(this, context, trbVar, new lqa(this, (byte) 3), new x00(b), new x00(b), new x00(b), new x00(b), new x00(b), new x00(b));
        this.j2 = uuaVar;
        uuaVar.d(new uxa(1, 1));
        uuaVar.setPreviewingAttributes(arrayList);
        uuaVar.removeView(uuaVar.Q);
        int i3 = -1;
        frameLayout.addView(uuaVar, rwe.c(-1.0f, -1));
        int i4 = this.u0;
        frameLayout.setPadding(i4, 0, i4, 0);
        ImageView imageView = new ImageView(context);
        this.h2 = imageView;
        imageView.setBackground(xrb.Z(0, 285212671, 16, 16));
        imageView.setImageResource(R.drawable.ic_ab_back);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setOnClickListener(new cr8(this, (byte) 29));
        c3f.a(imageView);
        frameLayout.addView(imageView, rwe.d(32, 32.0f, 51, 12.0f, 14.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.i2 = imageView2;
        imageView2.setBackground(xrb.Z(0, 285212671, 16, 16));
        imageView2.setImageResource(R.drawable.filled_gift_pause_24);
        imageView2.setScaleType(scaleType);
        imageView2.setOnClickListener(new b19(this, arrayList, (byte) 15));
        c3f.a(imageView2);
        frameLayout.addView(imageView2, rwe.d(32, 32.0f, 53, 0.0f, 14.0f, 12.0f, 0.0f));
        TextView textView = new TextView(context);
        textView.setTypeface(hl.o());
        textView.setTextSize(1, 21.0f);
        textView.setText(str);
        int i5 = 17;
        textView.setGravity(17);
        textView.setTextColor(-1);
        TextView l = tn8.l(frameLayout, textView, rwe.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 102.0f), context);
        this.k2 = l;
        float f = 13.0f;
        ls2.q(13.0f, 1, 2131750011, l, null);
        l.setGravity(17);
        int i6 = -1879048193;
        l.setTextColor(-1879048193);
        frameLayout.addView(l, rwe.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 82.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.T1 = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setClipChildren(false);
        this.U1 = new c81[3];
        this.e2 = new zua(context, trbVar, new hl9(this, (byte) 7));
        int i7 = 0;
        while (true) {
            c81[] c81VarArr = this.U1;
            if (i7 >= c81VarArr.length) {
                this.g2.addView(this.T1, rwe.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 18.0f));
                this.b.addView(this.g2, rwe.e(-1, lq7.l5, 55));
                int Z02 = Z0();
                View view = new View(context);
                this.l2 = view;
                view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{fn2.o(Z02, lq7.p2), Z02 & 16777215}));
                view.setAlpha(0.0f);
                FrameLayout.LayoutParams e = rwe.e(-1, 0, 48);
                e.height = hl.m;
                this.b.addView(view, e);
                this.e2.setPadding(hl.M(8.0f), hl.M(8.0f), hl.M(8.0f), hl.M(8.0f));
                jl0 c3 = this.n2.c(this.e2, null, false);
                c3.r(hl.M(4.0f));
                c3.s(hl.M(28.0f));
                c3.q(new cl0(xrb.d6, trbVar));
                this.e2.setBackground(c3);
                this.b.addView(this.e2, rwe.d(lq7.q4, 64.0f, 81, 0.0f, 0.0f, 0.0f, 5.0f));
                this.o2 = new wua((TL_stars.starGiftAttributeBackdrop) ywb.d(arrayList, TL_stars.starGiftAttributeBackdrop.class), (TL_stars.starGiftAttributePattern) ywb.d(arrayList, TL_stars.starGiftAttributePattern.class), (TL_stars.starGiftAttributeModel) ywb.d(arrayList, TL_stars.starGiftAttributeModel.class));
                this.f2.O(false);
                d1(false);
                ra9 ra9Var = this.n1;
                ViewGroup viewGroup = this.b;
                Objects.requireNonNull(ra9Var);
                this.r2 = new klc(ra9Var, viewGroup, new je5(ra9Var, (byte) 0));
                this.X0.i(this.b);
                n05 n05Var = this.X0;
                n05Var.a = new sua(this);
                n05Var.d = new y05(hl.M(48.0f));
                return;
            }
            c81 c81Var = new c81(context);
            float f2 = f;
            c81Var.setClipChildren(false);
            in inVar = new in(context, true, false, false);
            c81Var.c = inVar;
            inVar.setTypeface(hl.o());
            inVar.setTextSize(hl.M(f2));
            inVar.setTextColor(i3);
            inVar.setGravity(i5);
            c81Var.addView(inVar, rwe.d(-1, 16.0f, 49, 4.0f, 6.0f, 4.0f, 0.0f));
            TextView textView2 = new TextView(context);
            c81Var.b = textView2;
            textView2.setTextSize(1, 12.0f);
            textView2.setTextColor(i6);
            textView2.setGravity(i5);
            c81Var.addView(textView2, rwe.d(-1, -2.0f, 49, 4.0f, 20.0f, 4.0f, 0.0f));
            in inVar2 = new in(context, false, false, false);
            c81Var.d = inVar2;
            inVar2.setTypeface(hl.o());
            inVar2.setTextColor(i3);
            inVar2.setGravity(5);
            inVar2.getDrawable().U = true;
            inVar2.setTextSize(hl.M(11.0f));
            inVar2.setPadding(hl.M(4.0f), hl.M(1.0f), hl.M(4.0f), hl.M(1.0f));
            inVar2.setSizeableBackground(new fya(hl.M(10.0f), 285212671));
            c81Var.addView(inVar2, rwe.d(-1, 16.0f, 53, 0.0f, -9.0f, -4.0f, 0.0f));
            c81VarArr[i7] = c81Var;
            if (i7 == 0) {
                ((TextView) this.U1[i7].b).setText(xd6.M0(2131749407, null));
            } else if (i7 == 1) {
                ((TextView) this.U1[i7].b).setText(xd6.M0(2131749424, null));
            } else if (i7 == 2) {
                ((TextView) this.U1[i7].b).setText(xd6.M0(2131749405, null));
            }
            c3f.a(this.U1[i7]);
            this.U1[i7].setOnClickListener(new w0(this, i7, (byte) 24));
            this.U1[i7].setBackground(xrb.Z(0, 285212671, 10, 10));
            LinearLayout linearLayout2 = this.T1;
            c81[] c81VarArr2 = this.U1;
            linearLayout2.addView(c81VarArr2[i7], rwe.q(0, 42, 1.0f, 7, 0, 0, i7 != c81VarArr2.length - 1 ? 11 : 0, 0));
            i7++;
            f = f2;
            i3 = -1;
            i6 = -1879048193;
            i5 = 17;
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
    public final qa9 H0(ra9 ra9Var) {
        vua vuaVar = new vua(this, this.n1, getContext(), this.S1, new wl8(this, (byte) 24), this.J0);
        this.f2 = vuaVar;
        vuaVar.r = false;
        return vuaVar;
    }

    @Override // oy0
    public final ra9 I0(Context context) {
        return new yz9(this, context, this.J0, (byte) 4);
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
        return fn2.f(0.1f, xrb.v0(xrb.i5, this.J0), xrb.v0(xrb.h5, this.J0));
    }

    public final boolean b1(wua wuaVar) {
        if (this.u2 == 1) {
            return false;
        }
        int i = this.e2.s;
        wua wuaVar2 = this.o2;
        if (wuaVar2 == null) {
            return false;
        }
        if (i == 1) {
            if (wuaVar.a != wuaVar2.a) {
                return false;
            }
        } else if (i == 2) {
            if (wuaVar.b != wuaVar2.b) {
                return false;
            }
        } else if (i != 0 || wuaVar.c != wuaVar2.c) {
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
        this.k2.setText(xd6.M0(i == 2 ? 2131750010 : 2131750011, null));
        e1();
    }

    public final void d1(boolean z) {
        uua uuaVar = this.j2;
        if (uuaVar.getUpgradeImageViewAttribute() == null || uuaVar.getUpgradeBackdropAttribute() == null || uuaVar.getUpgradePatternAttribute() == null) {
            return;
        }
        c81[] c81VarArr = this.U1;
        ((in) c81VarArr[0].c).c(uuaVar.getUpgradeImageViewAttribute().name, z, true);
        ((in) c81VarArr[0].d).setText(sya.A1(uuaVar.getUpgradeImageViewAttribute().rarity, new Integer[1]));
        ((in) c81VarArr[1].c).c(uuaVar.getUpgradeBackdropAttribute().name, z, true);
        ((in) c81VarArr[1].d).c(cc.I0(uuaVar.getUpgradeBackdropAttribute().getRarityPermille()), z, true);
        ((in) c81VarArr[2].c).c(uuaVar.getUpgradePatternAttribute().name, z, true);
        ((in) c81VarArr[2].d).c(cc.I0(uuaVar.getUpgradePatternAttribute().getRarityPermille()), z, true);
    }

    public final void e1() {
        yua yuaVar;
        wua wuaVar;
        ra9 ra9Var = this.n1;
        int childCount = ra9Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = ra9Var.getChildAt(i);
            if ((childAt instanceof yua) && (wuaVar = (yuaVar = (yua) childAt).w) != null) {
                boolean b1 = b1(wuaVar);
                yuaVar.c.f(b1, true);
                yuaVar.r.a(b1, true);
            }
        }
    }

    @Override // nx0
    public final void n0() {
        WindowInsets windowInsets = this.h;
        int systemWindowInsetBottom = windowInsets != null ? windowInsets.getSystemWindowInsetBottom() : 0;
        if (this.s2 != systemWindowInsetBottom) {
            this.s2 = systemWindowInsetBottom;
            this.n1.setPadding(hl.M(16.0f), 0, hl.M(16.0f), hl.M(74.0f) + systemWindowInsetBottom);
            zua zuaVar = this.e2;
            ((ViewGroup.MarginLayoutParams) zuaVar.getLayoutParams()).bottomMargin = hl.M(5.0f) + this.s2;
            zuaVar.requestLayout();
        }
    }

    @Override // nx0
    public final void q0() {
        super.q0();
        try {
            int Z0 = Z0();
            if (Z0 != this.t2) {
                this.t2 = Z0;
                t0(Z0);
                View view = this.l2;
                if (view != null && (view.getBackground() instanceof GradientDrawable)) {
                    ((GradientDrawable) view.getBackground()).setColors(new int[]{fn2.o(Z0, lq7.p2), Z0 & 16777215});
                }
            }
            zua zuaVar = this.e2;
            if (zuaVar != null) {
                int i = xrb.Nl;
                trb trbVar = zuaVar.r;
                int p1 = xrb.p1(0.09411765f, xrb.v0(i, trbVar));
                xrb.p1(0.1254902f, xrb.v0(i, trbVar));
                zuaVar.e.setColor(p1);
                zuaVar.invalidate();
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override // nx0
    public final void w() {
        this.X0.g();
    }
}
