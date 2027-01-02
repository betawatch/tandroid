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
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class mpa extends nz0 {
    public final int R1;
    public final LinearLayout S1;
    public final a10[] T1;
    public final ArrayList U1;
    public final ArrayList V1;
    public final ArrayList W1;
    public final ArrayList X1;
    public final yf0 Y1;
    public final yf0 Z1;
    public final yf0 a2;
    public final p74 b2;
    public final gpa c2;
    public final lpa d2;
    public zb e2;
    public final FrameLayout f2;
    public final ImageView g2;
    public final ImageView h2;
    public final hpa i2;
    public final TextView j2;
    public final View k2;
    public final kr3 l2;
    public final bn0 m2;
    public ipa n2;
    public final boolean o2;
    public boolean p2;
    public final hqf q2;
    public int r2;
    public int s2;
    public int t2;

    public mpa(Context context, ave aveVar, int i, String str, ArrayList arrayList, boolean z) {
        super(context, (e) null, false, false, aveVar);
        bn0 bn0Var;
        byte b = 1;
        this.t2 = 1;
        this.R1 = i;
        this.o2 = z;
        ArrayList i2 = dj0.i(qwc.class, arrayList);
        this.U1 = i2;
        yf0 yf0Var = new yf0(i2);
        this.Y1 = yf0Var;
        yf0Var.b = false;
        ArrayList i3 = dj0.i(wwc.class, arrayList);
        this.V1 = i3;
        yf0 yf0Var2 = new yf0(i3);
        this.Z1 = yf0Var2;
        yf0Var2.b = false;
        this.W1 = dj0.i(swc.class, arrayList);
        ArrayList arrayList2 = new ArrayList();
        this.X1 = arrayList2;
        if (z) {
            int i4 = 0;
            while (i4 < this.W1.size()) {
                swc swcVar = (swc) this.W1.get(i4);
                if (swcVar.rarity instanceof lwc) {
                    this.X1.add(swcVar);
                    this.W1.remove(i4);
                    i4--;
                }
                i4++;
            }
        } else {
            arrayList2.clear();
        }
        byte b2 = 3;
        List.-EL.sort(this.U1, Comparator$-CC.comparingDouble(new ms7((byte) 3)));
        List.-EL.sort(this.V1, Comparator$-CC.comparingDouble(new ms7((byte) 4)));
        List.-EL.sort(this.W1, Comparator$-CC.comparingDouble(new ms7((byte) 5)));
        List.-EL.sort(this.X1, Comparator$-CC.comparingDouble(new ms7((byte) 5)));
        yf0 yf0Var3 = new yf0(this.W1);
        this.a2 = yf0Var3;
        yf0Var3.b = false;
        ViewParent parent = this.n1.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.n1);
        }
        this.E1 = false;
        this.D1 = pm.M(6.0f);
        this.w = true;
        int U0 = U0();
        this.s2 = U0;
        p0(U0);
        D();
        k25 d = this.Y0.d(new fpa(this));
        if (Build.VERSION.SDK_INT < 31 || !yda.f()) {
            this.l2 = null;
            bn0 bn0Var2 = new bn0(d, d, d);
            this.m2 = bn0Var2;
            bn0Var = bn0Var2;
        } else {
            kr3 kr3Var = new kr3(false);
            this.l2 = kr3Var;
            this.Y0.a(kr3Var);
            o25 o25Var = new o25(d);
            o25Var.f = d;
            o25Var.d = kr3Var;
            o25Var.e = -2;
            bn0Var = new bn0(o25Var, o25Var, o25Var);
            this.m2 = bn0Var;
            bn0Var.k = true;
            int M = a3i.e(262144) ? pm.M(8.0f) : pm.M(48.0f);
            bn0Var.d = M;
            bn0Var.e = M;
        }
        bn0Var.j = this.Y0;
        p74 p74Var = new p74(3, false);
        this.b2 = p74Var;
        p74Var.O = new rv(this, (byte) 21);
        this.m1.setPadding(pm.M(16.0f), 0, pm.M(16.0f), pm.M(74.0f));
        this.m1.setClipToPadding(false);
        this.m1.setLayoutManager(p74Var);
        this.m1.setSelectorType(9);
        this.m1.setSelectorDrawableColor(0);
        this.m1.l(new uha(this, b2));
        this.Y0.b(this.m1);
        gpa gpaVar = new gpa();
        this.c2 = gpaVar;
        gpaVar.C = false;
        gpaVar.m = false;
        gpaVar.n(280L);
        gpaVar.o(q33.h);
        gpaVar.D = (byte) 30;
        this.m1.setItemAnimator(gpaVar);
        FrameLayout frameLayout = new FrameLayout(context);
        this.f2 = frameLayout;
        frameLayout.setClipChildren(false);
        hpa hpaVar = new hpa(this, context, aveVar, new j1a(this, (byte) 28), new t20(b), new t20(b), new t20(b), new t20(b), new t20(b), new t20(b));
        this.i2 = hpaVar;
        hpaVar.d(new fsa(1, 1));
        hpaVar.setPreviewingAttributes(arrayList);
        hpaVar.removeView(hpaVar.U);
        int i5 = -1;
        frameLayout.addView(hpaVar, f2i.c(-1.0f, -1));
        int i6 = this.v0;
        frameLayout.setPadding(i6, 0, i6, 0);
        ImageView imageView = new ImageView(context);
        this.g2 = imageView;
        imageView.setBackground(eve.X(0, 285212671, 16, 16));
        imageView.setImageResource(R.drawable.ic_ab_back);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setOnClickListener(new baa(this, (byte) 7));
        bai.a(imageView);
        frameLayout.addView(imageView, f2i.d(32, 32.0f, 51, 12.0f, 14.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.h2 = imageView2;
        imageView2.setBackground(eve.X(0, 285212671, 16, 16));
        imageView2.setImageResource(R.drawable.filled_gift_pause_24);
        imageView2.setScaleType(scaleType);
        byte b3 = 17;
        imageView2.setOnClickListener(new pr8(this, arrayList, b3));
        bai.a(imageView2);
        frameLayout.addView(imageView2, f2i.d(32, 32.0f, 53, 0.0f, 14.0f, 12.0f, 0.0f));
        TextView textView = new TextView(context);
        textView.setTypeface(pm.o());
        textView.setTextSize(1, 21.0f);
        textView.setText(str);
        textView.setGravity(17);
        textView.setTextColor(-1);
        TextView m = qm8.m(frameLayout, textView, f2i.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 102.0f), context);
        this.j2 = m;
        float f = 13.0f;
        s98.l(13.0f, 1, 2131749938, m, null);
        m.setGravity(17);
        int i7 = -1879048193;
        m.setTextColor(-1879048193);
        frameLayout.addView(m, f2i.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 82.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.S1 = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setClipChildren(false);
        this.T1 = new a10[3];
        this.d2 = new lpa(context, aveVar, new tg9(this, (byte) 11));
        int i8 = 0;
        while (true) {
            a10[] a10VarArr = this.T1;
            float f2 = f;
            if (i8 >= a10VarArr.length) {
                this.f2.addView(this.S1, f2i.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 18.0f));
                this.b.addView(this.f2, f2i.e(-1, jq7.l5, 55));
                int U02 = U0();
                View view = new View(context);
                this.k2 = view;
                view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{im2.p(U02, jq7.p2), U02 & 16777215}));
                view.setAlpha(0.0f);
                FrameLayout.LayoutParams e = f2i.e(-1, 0, 48);
                e.height = pm.m;
                this.b.addView(view, e);
                this.d2.setPadding(pm.M(8.0f), pm.M(8.0f), pm.M(8.0f), pm.M(8.0f));
                zm0 c = this.m2.c(this.d2, null, false);
                c.r(pm.M(4.0f));
                c.s(pm.M(28.0f));
                c.q(new sm0(eve.X5, aveVar));
                this.d2.setBackground(c);
                this.b.addView(this.d2, f2i.d(jq7.q4, 64.0f, 81, 0.0f, 0.0f, 0.0f, 5.0f));
                this.n2 = new ipa((qwc) dj0.j(arrayList, qwc.class), (wwc) dj0.j(arrayList, wwc.class), (swc) dj0.j(arrayList, swc.class));
                this.e2.O(false);
                Y0(false);
                a89 a89Var = this.m1;
                ViewGroup viewGroup = this.b;
                Objects.requireNonNull(a89Var);
                this.q2 = new hqf(a89Var, viewGroup, new he5(a89Var, (byte) 0));
                this.Y0.i(this.b);
                this.Y0.a = new fpa(this);
                return;
            }
            a10 a10Var = new a10(context);
            a10Var.setClipChildren(false);
            xo xoVar = new xo(context, true, false, false);
            a10Var.c = xoVar;
            xoVar.setTypeface(pm.o());
            xoVar.setTextSize(pm.M(f2));
            xoVar.setTextColor(i5);
            xoVar.setGravity(b3);
            a10Var.addView(xoVar, f2i.d(-1, 16.0f, 49, 4.0f, 6.0f, 4.0f, 0.0f));
            TextView textView2 = new TextView(context);
            a10Var.b = textView2;
            textView2.setTextSize(1, 12.0f);
            textView2.setTextColor(i7);
            textView2.setGravity(b3);
            a10Var.addView(textView2, f2i.d(-1, -2.0f, 49, 4.0f, 20.0f, 4.0f, 0.0f));
            xo xoVar2 = new xo(context, false, false, false);
            a10Var.d = xoVar2;
            xoVar2.setTypeface(pm.o());
            xoVar2.setTextColor(i5);
            xoVar2.setGravity(5);
            xoVar2.getDrawable().U = true;
            xoVar2.setTextSize(pm.M(11.0f));
            xoVar2.setPadding(pm.M(4.0f), pm.M(1.0f), pm.M(4.0f), pm.M(1.0f));
            xoVar2.setSizeableBackground(new psa(pm.M(10.0f), 285212671));
            a10Var.addView(xoVar2, f2i.d(-1, 16.0f, 53, 0.0f, -9.0f, -4.0f, 0.0f));
            a10VarArr[i8] = a10Var;
            if (i8 == 0) {
                ((TextView) this.T1[i8].b).setText(md6.M0(2131749315, null));
            } else if (i8 == 1) {
                ((TextView) this.T1[i8].b).setText(md6.M0(2131749332, null));
            } else if (i8 == 2) {
                ((TextView) this.T1[i8].b).setText(md6.M0(2131749313, null));
            }
            bai.a(this.T1[i8]);
            this.T1[i8].setOnClickListener(new v0(this, i8, (byte) 26));
            this.T1[i8].setBackground(eve.X(0, 285212671, 10, 10));
            LinearLayout linearLayout2 = this.S1;
            a10[] a10VarArr2 = this.T1;
            linearLayout2.addView(a10VarArr2[i8], f2i.q(0, 42, 1.0f, 7, 0, 0, i8 != a10VarArr2.length - 1 ? 11 : 0, 0));
            i8++;
            f = f2;
            i5 = -1;
            i7 = -1879048193;
            b3 = 17;
        }
    }

    public static double V0(ewc ewcVar) {
        kwc kwcVar = ewcVar.rarity;
        if (kwcVar instanceof lwc) {
            return ((lwc) kwcVar).permille;
        }
        if (kwcVar instanceof nwc) {
            return 0.01d;
        }
        if (kwcVar instanceof mwc) {
            return 0.02d;
        }
        if (kwcVar instanceof owc) {
            return 0.03d;
        }
        return kwcVar instanceof pwc ? 0.04d : 0.0d;
    }

    @Override // nz0
    public final z79 C0(a89 a89Var) {
        zb zbVar = new zb(this, this.m1, getContext(), this.R1, new uk8(this, (byte) 25), this.K0);
        this.e2 = zbVar;
        zbVar.r = false;
        return zbVar;
    }

    @Override // nz0
    public final a89 D0(Context context) {
        return new b78(this, context, this.K0, (byte) 8);
    }

    @Override // nz0
    public final CharSequence F0() {
        return null;
    }

    @Override // ny0
    public final boolean Q(float f, float f2) {
        FrameLayout frameLayout = this.f2;
        return frameLayout.getVisibility() == 0 && frameLayout.getY() > f2;
    }

    public final int U0() {
        return im2.f(0.1f, eve.u0(eve.c5, this.K0), eve.u0(eve.b5, this.K0));
    }

    public final boolean W0(ipa ipaVar) {
        if (this.t2 == 1) {
            return false;
        }
        int i = this.d2.s;
        ipa ipaVar2 = this.n2;
        if (ipaVar2 == null) {
            return false;
        }
        if (i == 1) {
            if (ipaVar.a != ipaVar2.a) {
                return false;
            }
        } else if (i == 2) {
            if (ipaVar.b != ipaVar2.b) {
                return false;
            }
        } else if (i != 0 || ipaVar.c != ipaVar2.c) {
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
        this.j2.setText(md6.M0(i == 2 ? 2131749937 : 2131749938, null));
        Z0();
    }

    public final void Y0(boolean z) {
        hpa hpaVar = this.i2;
        if (hpaVar.getUpgradeImageViewAttribute() == null || hpaVar.getUpgradeBackdropAttribute() == null || hpaVar.getUpgradePatternAttribute() == null) {
            return;
        }
        a10[] a10VarArr = this.T1;
        ((xo) a10VarArr[0].c).c(hpaVar.getUpgradeImageViewAttribute().name, z, true);
        ((xo) a10VarArr[0].d).setText(bta.z1(hpaVar.getUpgradeImageViewAttribute().rarity, new Integer[1]));
        ((xo) a10VarArr[1].c).c(hpaVar.getUpgradeBackdropAttribute().name, z, true);
        ((xo) a10VarArr[1].d).c(fc.R0(uci.a(hpaVar.getUpgradeBackdropAttribute())), z, true);
        ((xo) a10VarArr[2].c).c(hpaVar.getUpgradePatternAttribute().name, z, true);
        ((xo) a10VarArr[2].d).c(fc.R0(uci.a(hpaVar.getUpgradePatternAttribute())), z, true);
    }

    public final void Z0() {
        kpa kpaVar;
        ipa ipaVar;
        a89 a89Var = this.m1;
        int childCount = a89Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = a89Var.getChildAt(i);
            if ((childAt instanceof kpa) && (ipaVar = (kpaVar = (kpa) childAt).w) != null) {
                boolean W0 = W0(ipaVar);
                kpaVar.c.f(W0, true);
                kpaVar.r.a(W0, true);
            }
        }
    }

    @Override // ny0
    public final void i0() {
        WindowInsets windowInsets = this.f;
        int systemWindowInsetBottom = windowInsets != null ? windowInsets.getSystemWindowInsetBottom() : 0;
        if (this.r2 != systemWindowInsetBottom) {
            this.r2 = systemWindowInsetBottom;
            this.m1.setPadding(pm.M(16.0f), 0, pm.M(16.0f), pm.M(74.0f) + systemWindowInsetBottom);
            lpa lpaVar = this.d2;
            ((ViewGroup.MarginLayoutParams) lpaVar.getLayoutParams()).bottomMargin = pm.M(5.0f) + this.r2;
            lpaVar.requestLayout();
        }
    }

    @Override // ny0
    public final void j0() {
        this.Y0.g();
    }

    @Override // ny0
    public final void m0() {
        super.m0();
        try {
            int U0 = U0();
            if (U0 != this.s2) {
                this.s2 = U0;
                p0(U0);
                View view = this.k2;
                if (view != null && (view.getBackground() instanceof GradientDrawable)) {
                    ((GradientDrawable) view.getBackground()).setColors(new int[]{im2.p(U0, jq7.p2), U0 & 16777215});
                }
            }
            lpa lpaVar = this.d2;
            if (lpaVar != null) {
                int i = eve.Fl;
                ave aveVar = lpaVar.r;
                int q1 = eve.q1(0.09411765f, eve.u0(i, aveVar));
                eve.q1(0.1254902f, eve.u0(i, aveVar));
                lpaVar.e.setColor(q1);
                lpaVar.invalidate();
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }
}
