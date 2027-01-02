// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class a05 extends yef {
    public static final /* synthetic */ int b = 0;

    static {
        yef.h(new a05());
    }

    public static zef i(int i, cwc cwcVar, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        zef M = zef.M(a05.class);
        M.v = 1;
        M.A = i;
        M.H = cwcVar;
        M.e = z;
        M.I = Boolean.valueOf(z2);
        M.s = z4;
        M.r = z3;
        M.u = z5;
        return M;
    }

    public static zef j(btc btcVar, boolean z, boolean z2) {
        zef M = zef.M(a05.class);
        M.v = 1;
        M.A = 0;
        M.H = btcVar;
        M.r = true;
        M.f = z;
        M.s = z2;
        return M;
    }

    @Override // yef
    public final void a(a89 a89Var, View view, zef zefVar) {
        ((b05) view).e(zefVar.h, false);
    }

    @Override // yef
    public final void b(View view, zef zefVar, boolean z, jgf jgfVar, ogf ogfVar) {
        b05 b05Var = (b05) view;
        Object obj = zefVar.H;
        boolean z2 = false;
        if (obj instanceof cz4) {
            cz4 cz4Var = (cz4) obj;
            ke keVar = b05Var.N;
            TextView textView = b05Var.M;
            TextView textView2 = b05Var.L;
            TextView textView3 = b05Var.Q;
            yz4 yz4Var = b05Var.e;
            vf0 vf0Var = b05Var.H;
            TextView textView4 = b05Var.P;
            int d = cz4Var.d();
            if (b05Var.o0 != cz4Var) {
                jwa o1 = oxa.o1(vf0Var, vf0Var.getImageReceiver(), d);
                b05Var.R = o1;
                o1.run();
                b05Var.R = null;
            }
            yz4Var.d(null);
            yz4Var.e(null);
            yz4Var.g(null);
            textView2.setText(md6.G(d, "Gift2Months", new Object[0]));
            textView.setText(md6.M0(2131743581, null));
            textView2.setVisibility(0);
            textView.setVisibility(0);
            vf0Var.setTranslationY(-pm.M(8.0f));
            b05Var.n.setVisibility(8);
            b05Var.J.setVisibility(8);
            if (cz4Var.c != null) {
                textView3.setTextColor(eve.I.o() ? -1333971 : -2722014);
                textView3.setVisibility(0);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(md6.E(cz4Var.g(), ','));
                spannableStringBuilder.setSpan(new wef(pm.o()), 0, spannableStringBuilder.length(), 33);
                jm2[] jm2VarArr = new jm2[1];
                textView3.setText(oxa.j1(false, md6.V(null, null, 2131746561, spannableStringBuilder), 0.48f, jm2VarArr));
                jm2VarArr[0].K = 0.8f;
            } else {
                textView3.setVisibility(8);
            }
            FrameLayout.LayoutParams layoutParams = b05Var.I;
            layoutParams.gravity = 49;
            vf0Var.setLayoutParams(layoutParams);
            textView4.setPadding(pm.M(10.0f), 0, pm.M(10.0f), 0);
            textView4.setTextSize(1, 12.0f);
            textView4.setText(cz4Var.c());
            b05Var.x0 = (byte) 0;
            b05Var.O.setBackground(eve.Z(pm.M(13.0f), 422810068));
            textView4.setTextColor(-13397548);
            ((ViewGroup.MarginLayoutParams) keVar.getLayoutParams()).topMargin = pm.M(130.0f);
            ((FrameLayout.LayoutParams) keVar.getLayoutParams()).gravity = 49;
            b05Var.o0 = cz4Var;
            b05Var.p0 = null;
            b05Var.f0 = cz4Var;
            b05Var.g0 = null;
            b05Var.i0 = false;
            b05Var.j0 = null;
            b05Var.k0 = false;
            b05Var.l0 = false;
            b05Var.m0 = false;
            b05Var.U = null;
            b05Var.V = null;
            b05Var.d(false, false);
            b05Var.l();
        } else if (obj instanceof cwc) {
            cwc cwcVar = (cwc) obj;
            boolean z3 = zefVar.e;
            Object obj2 = zefVar.I;
            b05Var.h(cwcVar, z3, obj2 instanceof Boolean ? ((Boolean) obj2).booleanValue() : false, zefVar.r, zefVar.s, zefVar.u);
        } else if (obj instanceof btc) {
            z2 = b05Var.i((btc) obj, zefVar.r, zefVar.s);
        }
        if (zefVar.f) {
            b05Var.c(zefVar.e, z2);
        }
        b05Var.e(zefVar.h, z2);
        b05Var.d.setAlpha(zefVar.g ? 1.0f : 0.65f);
        b05Var.f.setAlpha(zefVar.g ? 1.0f : 0.5f);
    }

    @Override // yef
    public final View d(Context context, a89 a89Var, int i, ave aveVar) {
        return new b05(i, aveVar, context);
    }

    @Override // yef
    public final boolean e(zef zefVar, zef zefVar2) {
        if (zefVar.r != zefVar2.r) {
            return false;
        }
        Object obj = zefVar.H;
        if (obj != null || zefVar2.H != null) {
            if (obj instanceof cz4) {
                return obj == zefVar2.H;
            }
            if (obj instanceof cwc) {
                Object obj2 = zefVar2.H;
                if (obj2 instanceof cwc) {
                    return ((cwc) obj).id == ((cwc) obj2).id;
                }
            }
            if (obj instanceof btc) {
                Object obj3 = zefVar2.H;
                if (obj3 instanceof btc) {
                    btc btcVar = (btc) obj;
                    btc btcVar2 = (btc) obj3;
                    return btcVar.gift.id == btcVar2.gift.id && btcVar.date == btcVar2.date && btcVar.saved_id == btcVar2.saved_id;
                }
            }
        }
        return zefVar.A == zefVar2.A && zefVar.e == zefVar2.e && zefVar.C == zefVar2.C && TextUtils.equals(zefVar.m, zefVar2.m);
    }
}
