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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class bua extends nz0 {
    public final int S1;
    public final LinearLayout T1;
    public final d91[] U1;
    public final ArrayList V1;
    public final ArrayList W1;
    public final ArrayList X1;
    public final ArrayList Y1;
    public final gf0 Z1;
    public final gf0 a2;
    public final gf0 b2;
    public final t84 c2;
    public final uta d2;
    public final aua e2;
    public wta f2;
    public final FrameLayout g2;
    public final ImageView h2;
    public final ImageView i2;
    public final vta j2;
    public final TextView k2;
    public final View l2;
    public final as3 m2;
    public final lm0 n2;
    public xta o2;
    public final boolean p2;
    public boolean q2;
    public final okc r2;
    public int s2;
    public int t2;
    public int u2;

    public bua(Context context, wqb wqbVar, int i, String str, ArrayList arrayList, boolean z) {
        super(context, null, false, false, wqbVar);
        lm0 lm0Var;
        byte b = 1;
        this.u2 = 1;
        this.S1 = i;
        this.p2 = z;
        ArrayList c = cwb.c(TL_stars.starGiftAttributeBackdrop.class, arrayList);
        this.V1 = c;
        gf0 gf0Var = new gf0(c);
        this.Z1 = gf0Var;
        gf0Var.b = false;
        ArrayList c2 = cwb.c(TL_stars.starGiftAttributePattern.class, arrayList);
        this.W1 = c2;
        gf0 gf0Var2 = new gf0(c2);
        this.a2 = gf0Var2;
        gf0Var2.b = false;
        this.X1 = cwb.c(TL_stars.starGiftAttributeModel.class, arrayList);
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
        List.-EL.sort(this.V1, Comparator$-CC.comparingDouble(new rr7((byte) 3)));
        List.-EL.sort(this.W1, Comparator$-CC.comparingDouble(new rr7((byte) 4)));
        List.-EL.sort(this.X1, Comparator$-CC.comparingDouble(new rr7((byte) 5)));
        List.-EL.sort(this.Y1, Comparator$-CC.comparingDouble(new rr7((byte) 5)));
        gf0 gf0Var3 = new gf0(this.X1);
        this.b2 = gf0Var3;
        gf0Var3.b = false;
        ViewParent parent = this.o1.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.o1);
        }
        this.F1 = false;
        this.E1 = hm.L(6.0f);
        this.x = true;
        int Z0 = Z0();
        this.t2 = Z0;
        t0(Z0);
        J();
        h15 d = this.X0.d(new tta(this));
        if (Build.VERSION.SDK_INT < 31 || !rha.f()) {
            this.m2 = null;
            lm0 lm0Var2 = new lm0(d, d, d);
            this.n2 = lm0Var2;
            lm0Var = lm0Var2;
        } else {
            as3 as3Var = new as3(false);
            this.m2 = as3Var;
            this.X0.a(as3Var);
            k15 k15Var = new k15(d);
            k15Var.f = d;
            k15Var.d = as3Var;
            k15Var.e = -2;
            lm0Var = new lm0(k15Var, k15Var, k15Var);
            this.n2 = lm0Var;
            lm0Var.k = true;
            int L = ga6.e(262144) ? hm.L(8.0f) : hm.L(48.0f);
            lm0Var.d = L;
            lm0Var.e = L;
        }
        lm0Var.j = this.X0;
        t84 t84Var = new t84(3, false);
        this.c2 = t84Var;
        t84Var.O = new as1(this, (byte) 17);
        this.n1.setPadding(hm.L(16.0f), 0, hm.L(16.0f), hm.L(74.0f));
        this.n1.setClipToPadding(false);
        this.n1.setLayoutManager(t84Var);
        this.n1.setSelectorType(9);
        this.n1.setSelectorDrawableColor(0);
        this.n1.j(new ur7(this, (byte) 25));
        this.X0.b(this.n1);
        uta utaVar = new uta();
        this.d2 = utaVar;
        utaVar.C = false;
        utaVar.m = false;
        utaVar.n(280L);
        utaVar.o(r53.h);
        utaVar.D = (byte) 30;
        this.n1.setItemAnimator(utaVar);
        FrameLayout frameLayout = new FrameLayout(context);
        this.g2 = frameLayout;
        frameLayout.setClipChildren(false);
        vta vtaVar = new vta(this, context, wqbVar, new mma(this, (byte) 4), new x10(b), new x10(b), new x10(b), new x10(b), new x10(b), new x10(b));
        this.j2 = vtaVar;
        vtaVar.d(new uwa(1, 1));
        vtaVar.setPreviewingAttributes(arrayList);
        vtaVar.removeView(vtaVar.Q);
        int i3 = -1;
        frameLayout.addView(vtaVar, dve.c(-1.0f, -1));
        int i4 = this.u0;
        frameLayout.setPadding(i4, 0, i4, 0);
        ImageView imageView = new ImageView(context);
        this.h2 = imageView;
        imageView.setBackground(brb.Z(0, 285212671, 16, 16));
        imageView.setImageResource(R.drawable.ic_ab_back);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setOnClickListener(new ama(this, (byte) 2));
        s1f.a(imageView);
        frameLayout.addView(imageView, dve.d(32, 32.0f, 51, 12.0f, 14.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.i2 = imageView2;
        imageView2.setBackground(brb.Z(0, 285212671, 16, 16));
        imageView2.setImageResource(R.drawable.filled_gift_pause_24);
        imageView2.setScaleType(scaleType);
        imageView2.setOnClickListener(new y09(this, arrayList, (byte) 14));
        s1f.a(imageView2);
        frameLayout.addView(imageView2, dve.d(32, 32.0f, 53, 0.0f, 14.0f, 12.0f, 0.0f));
        TextView textView = new TextView(context);
        textView.setTypeface(hm.o());
        textView.setTextSize(1, 21.0f);
        textView.setText(str);
        int i5 = 17;
        textView.setGravity(17);
        textView.setTextColor(-1);
        TextView l = um8.l(frameLayout, textView, dve.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 102.0f), context);
        this.k2 = l;
        ht2.r(13.0f, 1, 2131749987, l, null);
        l.setGravity(17);
        int i6 = -1879048193;
        l.setTextColor(-1879048193);
        frameLayout.addView(l, dve.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 82.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.T1 = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setClipChildren(false);
        this.U1 = new d91[3];
        this.e2 = new aua(context, wqbVar, new kk9(this, (byte) 7));
        int i7 = 0;
        while (true) {
            d91[] d91VarArr = this.U1;
            if (i7 >= d91VarArr.length) {
                this.g2.addView(this.T1, dve.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 18.0f));
                this.b.addView(this.g2, dve.e(-1, op7.l5, 55));
                int Z02 = Z0();
                View view = new View(context);
                this.l2 = view;
                view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{co2.p(Z02, op7.p2), Z02 & 16777215}));
                view.setAlpha(0.0f);
                FrameLayout.LayoutParams e = dve.e(-1, 0, 48);
                e.height = hm.m;
                this.b.addView(view, e);
                this.e2.setPadding(hm.L(8.0f), hm.L(8.0f), hm.L(8.0f), hm.L(8.0f));
                jm0 c3 = this.n2.c(this.e2, null, false);
                c3.r(hm.L(4.0f));
                c3.s(hm.L(28.0f));
                c3.q(new cm0(brb.d6, wqbVar));
                this.e2.setBackground(c3);
                this.b.addView(this.e2, dve.d(op7.q4, 64.0f, 81, 0.0f, 0.0f, 0.0f, 5.0f));
                this.o2 = new xta((TL_stars.starGiftAttributeBackdrop) cwb.d(arrayList, TL_stars.starGiftAttributeBackdrop.class), (TL_stars.starGiftAttributePattern) cwb.d(arrayList, TL_stars.starGiftAttributePattern.class), (TL_stars.starGiftAttributeModel) cwb.d(arrayList, TL_stars.starGiftAttributeModel.class));
                this.f2.O(false);
                d1(false);
                u99 u99Var = this.n1;
                ViewGroup viewGroup = this.b;
                Objects.requireNonNull(u99Var);
                this.r2 = new okc(u99Var, viewGroup, new be5(u99Var, (byte) 0));
                this.X0.i(this.b);
                o05 o05Var = this.X0;
                o05Var.a = new tta(this);
                o05Var.d = new z05(hm.L(48.0f));
                return;
            }
            d91 d91Var = new d91(context);
            d91Var.setClipChildren(false);
            jo joVar = new jo(context, true, false, false);
            d91Var.c = joVar;
            joVar.setTypeface(hm.o());
            joVar.setTextSize(hm.L(13.0f));
            joVar.setTextColor(i3);
            joVar.setGravity(i5);
            d91Var.addView(joVar, dve.d(-1, 16.0f, 49, 4.0f, 6.0f, 4.0f, 0.0f));
            TextView textView2 = new TextView(context);
            d91Var.b = textView2;
            textView2.setTextSize(1, 12.0f);
            textView2.setTextColor(i6);
            textView2.setGravity(i5);
            d91Var.addView(textView2, dve.d(-1, -2.0f, 49, 4.0f, 20.0f, 4.0f, 0.0f));
            jo joVar2 = new jo(context, false, false, false);
            d91Var.d = joVar2;
            joVar2.setTypeface(hm.o());
            joVar2.setTextColor(i3);
            joVar2.setGravity(5);
            joVar2.getDrawable().U = true;
            joVar2.setTextSize(hm.L(11.0f));
            joVar2.setPadding(hm.L(4.0f), hm.L(1.0f), hm.L(4.0f), hm.L(1.0f));
            joVar2.setSizeableBackground(new fxa(hm.L(10.0f), 285212671));
            d91Var.addView(joVar2, dve.d(-1, 16.0f, 53, 0.0f, -9.0f, -4.0f, 0.0f));
            d91VarArr[i7] = d91Var;
            if (i7 == 0) {
                ((TextView) this.U1[i7].b).setText(nd6.M0(2131749383, null));
            } else if (i7 == 1) {
                ((TextView) this.U1[i7].b).setText(nd6.M0(2131749400, null));
            } else if (i7 == 2) {
                ((TextView) this.U1[i7].b).setText(nd6.M0(2131749381, null));
            }
            s1f.a(this.U1[i7]);
            this.U1[i7].setOnClickListener(new w0(this, i7, (byte) 24));
            this.U1[i7].setBackground(brb.Z(0, 285212671, 10, 10));
            LinearLayout linearLayout2 = this.T1;
            d91[] d91VarArr2 = this.U1;
            linearLayout2.addView(d91VarArr2[i7], dve.q(0, 42, 1.0f, 7, 0, 0, i7 != d91VarArr2.length - 1 ? 11 : 0, 0));
            i7++;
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

    @Override // nz0
    public final t99 H0(u99 u99Var) {
        wta wtaVar = new wta(this, this.n1, getContext(), this.S1, new tl8(this, (byte) 23), this.J0);
        this.f2 = wtaVar;
        wtaVar.r = false;
        return wtaVar;
    }

    @Override // nz0
    public final u99 I0(Context context) {
        return new az9(this, context, this.J0, (byte) 4);
    }

    @Override // nz0
    public final CharSequence K0() {
        return null;
    }

    @Override // my0
    public final boolean U(float f, float f2) {
        FrameLayout frameLayout = this.g2;
        return frameLayout.getVisibility() == 0 && frameLayout.getY() > f2;
    }

    public final int Z0() {
        return co2.f(0.1f, brb.v0(brb.i5, this.J0), brb.v0(brb.h5, this.J0));
    }

    public final boolean b1(xta xtaVar) {
        if (this.u2 == 1) {
            return false;
        }
        int i = this.e2.s;
        xta xtaVar2 = this.o2;
        if (xtaVar2 == null) {
            return false;
        }
        if (i == 1) {
            if (xtaVar.a != xtaVar2.a) {
                return false;
            }
        } else if (i == 2) {
            if (xtaVar.b != xtaVar2.b) {
                return false;
            }
        } else if (i != 0 || xtaVar.c != xtaVar2.c) {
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
        this.k2.setText(nd6.M0(i == 2 ? 2131749986 : 2131749987, null));
        e1();
    }

    public final void d1(boolean z) {
        vta vtaVar = this.j2;
        if (vtaVar.getUpgradeImageViewAttribute() == null || vtaVar.getUpgradeBackdropAttribute() == null || vtaVar.getUpgradePatternAttribute() == null) {
            return;
        }
        d91[] d91VarArr = this.U1;
        ((jo) d91VarArr[0].c).c(vtaVar.getUpgradeImageViewAttribute().name, z, true);
        ((jo) d91VarArr[0].d).setText(sxa.A1(vtaVar.getUpgradeImageViewAttribute().rarity, new Integer[1]));
        ((jo) d91VarArr[1].c).c(vtaVar.getUpgradeBackdropAttribute().name, z, true);
        ((jo) d91VarArr[1].d).c(cc.J0(vtaVar.getUpgradeBackdropAttribute().getRarityPermille()), z, true);
        ((jo) d91VarArr[2].c).c(vtaVar.getUpgradePatternAttribute().name, z, true);
        ((jo) d91VarArr[2].d).c(cc.J0(vtaVar.getUpgradePatternAttribute().getRarityPermille()), z, true);
    }

    public final void e1() {
        zta ztaVar;
        xta xtaVar;
        u99 u99Var = this.n1;
        int childCount = u99Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = u99Var.getChildAt(i);
            if ((childAt instanceof zta) && (xtaVar = (ztaVar = (zta) childAt).w) != null) {
                boolean b1 = b1(xtaVar);
                ztaVar.c.f(b1, true);
                ztaVar.r.a(b1, true);
            }
        }
    }

    @Override // my0
    public final void n0() {
        WindowInsets windowInsets = this.h;
        int systemWindowInsetBottom = windowInsets != null ? windowInsets.getSystemWindowInsetBottom() : 0;
        if (this.s2 != systemWindowInsetBottom) {
            this.s2 = systemWindowInsetBottom;
            this.n1.setPadding(hm.L(16.0f), 0, hm.L(16.0f), hm.L(74.0f) + systemWindowInsetBottom);
            aua auaVar = this.e2;
            ((ViewGroup.MarginLayoutParams) auaVar.getLayoutParams()).bottomMargin = hm.L(5.0f) + this.s2;
            auaVar.requestLayout();
        }
    }

    @Override // my0
    public final void q0() {
        super.q0();
        try {
            int Z0 = Z0();
            if (Z0 != this.t2) {
                this.t2 = Z0;
                t0(Z0);
                View view = this.l2;
                if (view != null && (view.getBackground() instanceof GradientDrawable)) {
                    ((GradientDrawable) view.getBackground()).setColors(new int[]{co2.p(Z0, op7.p2), Z0 & 16777215});
                }
            }
            aua auaVar = this.e2;
            if (auaVar != null) {
                int i = brb.Nl;
                wqb wqbVar = auaVar.r;
                int p1 = brb.p1(0.09411765f, brb.v0(i, wqbVar));
                brb.p1(0.1254902f, brb.v0(i, wqbVar));
                auaVar.e.setColor(p1);
                auaVar.invalidate();
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // my0
    public final void w() {
        this.X0.g();
    }
}
