// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class kz4 extends dbc {
    public static final /* synthetic */ int b = 0;

    static {
        dbc.h(new kz4());
    }

    public static ebc i(int i, TL_stars.StarGift starGift, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        ebc K = ebc.K(kz4.class);
        K.v = 1;
        K.A = i;
        K.H = starGift;
        K.e = z;
        K.I = Boolean.valueOf(z2);
        K.s = z4;
        K.r = z3;
        K.u = z5;
        return K;
    }

    @Override // dbc
    public final void a(u99 u99Var, View view, ebc ebcVar) {
        ((lz4) view).e(ebcVar.h, false);
    }

    @Override // dbc
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        lz4 lz4Var = (lz4) view;
        Object obj = ebcVar.H;
        boolean z2 = false;
        if (obj instanceof iy4) {
            iy4 iy4Var = (iy4) obj;
            zd zdVar = lz4Var.K;
            TextView textView = lz4Var.J;
            TextView textView2 = lz4Var.I;
            TextView textView3 = lz4Var.N;
            iz4 iz4Var = lz4Var.e;
            df0 df0Var = lz4Var.E;
            TextView textView4 = lz4Var.M;
            int d = iy4Var.d();
            if (lz4Var.k0 != iy4Var) {
                a1b g1 = h2b.g1(df0Var, df0Var.getImageReceiver(), d);
                lz4Var.O = g1;
                g1.run();
                lz4Var.O = null;
            }
            iz4Var.d(null);
            iz4Var.e(null);
            iz4Var.g(null);
            textView2.setText(nd6.G(d, "Gift2Months", new Object[0]));
            textView.setText(nd6.M0(2131743851, null));
            textView2.setVisibility(0);
            textView.setVisibility(0);
            df0Var.setTranslationY(-hm.L(8.0f));
            lz4Var.n.setVisibility(8);
            lz4Var.G.setVisibility(8);
            if (iy4Var.c == null && iy4Var.d == null) {
                textView3.setVisibility(8);
            } else {
                textView3.setTextColor(brb.I.o() ? -1333971 : -2722014);
                textView3.setVisibility(0);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(nd6.E(iy4Var.g(), ','));
                spannableStringBuilder.setSpan(new bbc(hm.o()), 0, spannableStringBuilder.length(), 33);
                do2[] do2VarArr = new do2[1];
                textView3.setText(h2b.b1(false, nd6.V(null, null, 2131746725, spannableStringBuilder), 0.48f, do2VarArr));
                do2VarArr[0].H = 0.8f;
            }
            FrameLayout.LayoutParams layoutParams = lz4Var.F;
            layoutParams.gravity = 49;
            df0Var.setLayoutParams(layoutParams);
            textView4.setPadding(hm.L(10.0f), 0, hm.L(10.0f), 0);
            textView4.setTextSize(1, 12.0f);
            textView4.setText(iy4Var.c());
            lz4Var.t0 = (byte) 0;
            lz4Var.L.setBackground(brb.b0(hm.L(13.0f), 422810068));
            textView4.setTextColor(-13397548);
            ((ViewGroup.MarginLayoutParams) zdVar.getLayoutParams()).topMargin = hm.L(130.0f);
            ((FrameLayout.LayoutParams) zdVar.getLayoutParams()).gravity = 49;
            lz4Var.k0 = iy4Var;
            lz4Var.l0 = null;
            lz4Var.b0 = iy4Var;
            lz4Var.c0 = null;
            lz4Var.e0 = false;
            lz4Var.f0 = null;
            lz4Var.g0 = false;
            lz4Var.h0 = false;
            lz4Var.i0 = false;
            lz4Var.R = null;
            lz4Var.S = null;
            lz4Var.d(false, false);
            lz4Var.l();
        } else if (obj instanceof TL_stars.StarGift) {
            TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
            boolean z3 = ebcVar.e;
            Object obj2 = ebcVar.I;
            lz4Var.h(starGift, z3, obj2 instanceof Boolean ? ((Boolean) obj2).booleanValue() : false, ebcVar.r, ebcVar.s, ebcVar.u);
        } else if (obj instanceof TL_stars.SavedStarGift) {
            z2 = lz4Var.i((TL_stars.SavedStarGift) obj, ebcVar.r, ebcVar.s);
        }
        if (ebcVar.f) {
            lz4Var.c(ebcVar.e, z2);
        }
        lz4Var.e(ebcVar.h, z2);
        lz4Var.d.setAlpha(ebcVar.g ? 1.0f : 0.65f);
        lz4Var.f.setAlpha(ebcVar.g ? 1.0f : 0.5f);
    }

    @Override // dbc
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        return new lz4(i, wqbVar, context);
    }

    @Override // dbc
    public final boolean e(ebc ebcVar, ebc ebcVar2) {
        if (ebcVar.r != ebcVar2.r) {
            return false;
        }
        Object obj = ebcVar.H;
        if (obj != null || ebcVar2.H != null) {
            if (obj instanceof iy4) {
                return obj == ebcVar2.H;
            }
            if (obj instanceof TL_stars.StarGift) {
                Object obj2 = ebcVar2.H;
                if (obj2 instanceof TL_stars.StarGift) {
                    return ((TL_stars.StarGift) obj).id == ((TL_stars.StarGift) obj2).id;
                }
            }
            if (obj instanceof TL_stars.SavedStarGift) {
                Object obj3 = ebcVar2.H;
                if (obj3 instanceof TL_stars.SavedStarGift) {
                    TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj;
                    TL_stars.SavedStarGift savedStarGift2 = (TL_stars.SavedStarGift) obj3;
                    return savedStarGift.gift.id == savedStarGift2.gift.id && savedStarGift.date == savedStarGift2.date && savedStarGift.saved_id == savedStarGift2.saved_id;
                }
            }
        }
        return ebcVar.A == ebcVar2.A && ebcVar.e == ebcVar2.e && ebcVar.C == ebcVar2.C && TextUtils.equals(ebcVar.m, ebcVar2.m);
    }
}
