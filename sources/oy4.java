// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class oy4 extends sac {
    public static final /* synthetic */ int b = 0;

    static {
        sac.h(new oy4());
    }

    public static tac i(int i, TL_stars.StarGift starGift, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        tac K = tac.K(oy4.class);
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

    @Override // sac
    public final void a(l99 l99Var, View view, tac tacVar) {
        ((py4) view).e(tacVar.h, false);
    }

    @Override // sac
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        py4 py4Var = (py4) view;
        Object obj = tacVar.H;
        boolean z2 = false;
        if (obj instanceof mx4) {
            mx4 mx4Var = (mx4) obj;
            yc ycVar = py4Var.K;
            TextView textView = py4Var.J;
            TextView textView2 = py4Var.I;
            TextView textView3 = py4Var.N;
            my4 my4Var = py4Var.e;
            de0 de0Var = py4Var.E;
            TextView textView4 = py4Var.M;
            int d = mx4Var.d();
            if (py4Var.k0 != mx4Var) {
                u0b f1 = b2b.f1(de0Var, de0Var.getImageReceiver(), d);
                py4Var.O = f1;
                f1.run();
                py4Var.O = null;
            }
            my4Var.d(null);
            my4Var.e(null);
            my4Var.g(null);
            textView2.setText(sc6.G(d, "Gift2Months", new Object[0]));
            textView.setText(sc6.M0(2131743875, null));
            textView2.setVisibility(0);
            textView.setVisibility(0);
            de0Var.setTranslationY(-gl.M(8.0f));
            py4Var.n.setVisibility(8);
            py4Var.G.setVisibility(8);
            if (mx4Var.c == null && mx4Var.d == null) {
                textView3.setVisibility(8);
            } else {
                textView3.setTextColor(pqb.I.o() ? -1333971 : -2722014);
                textView3.setVisibility(0);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(sc6.E(mx4Var.g(), ','));
                spannableStringBuilder.setSpan(new qac(gl.o()), 0, spannableStringBuilder.length(), 33);
                fn2[] fn2VarArr = new fn2[1];
                textView3.setText(b2b.a1(false, sc6.V(null, null, 2131746749, spannableStringBuilder), 0.48f, fn2VarArr));
                fn2VarArr[0].H = 0.8f;
            }
            FrameLayout.LayoutParams layoutParams = py4Var.F;
            layoutParams.gravity = 49;
            de0Var.setLayoutParams(layoutParams);
            textView4.setPadding(gl.M(10.0f), 0, gl.M(10.0f), 0);
            textView4.setTextSize(1, 12.0f);
            textView4.setText(mx4Var.c());
            py4Var.t0 = (byte) 0;
            py4Var.L.setBackground(pqb.b0(gl.M(13.0f), 422810068));
            textView4.setTextColor(-13397548);
            ((ViewGroup.MarginLayoutParams) ycVar.getLayoutParams()).topMargin = gl.M(130.0f);
            ((FrameLayout.LayoutParams) ycVar.getLayoutParams()).gravity = 49;
            py4Var.k0 = mx4Var;
            py4Var.l0 = null;
            py4Var.b0 = mx4Var;
            py4Var.c0 = null;
            py4Var.e0 = false;
            py4Var.f0 = null;
            py4Var.g0 = false;
            py4Var.h0 = false;
            py4Var.i0 = false;
            py4Var.R = null;
            py4Var.S = null;
            py4Var.d(false, false);
            py4Var.l();
        } else if (obj instanceof TL_stars.StarGift) {
            TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
            boolean z3 = tacVar.e;
            Object obj2 = tacVar.I;
            py4Var.h(starGift, z3, obj2 instanceof Boolean ? ((Boolean) obj2).booleanValue() : false, tacVar.r, tacVar.s, tacVar.u);
        } else if (obj instanceof TL_stars.SavedStarGift) {
            z2 = py4Var.i((TL_stars.SavedStarGift) obj, tacVar.r, tacVar.s);
        }
        if (tacVar.f) {
            py4Var.c(tacVar.e, z2);
        }
        py4Var.e(tacVar.h, z2);
        py4Var.d.setAlpha(tacVar.g ? 1.0f : 0.65f);
        py4Var.f.setAlpha(tacVar.g ? 1.0f : 0.5f);
    }

    @Override // sac
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        return new py4(i, kqbVar, context);
    }

    @Override // sac
    public final boolean e(tac tacVar, tac tacVar2) {
        if (tacVar.r != tacVar2.r) {
            return false;
        }
        Object obj = tacVar.H;
        if (obj != null || tacVar2.H != null) {
            if (obj instanceof mx4) {
                return obj == tacVar2.H;
            }
            if (obj instanceof TL_stars.StarGift) {
                Object obj2 = tacVar2.H;
                if (obj2 instanceof TL_stars.StarGift) {
                    return ((TL_stars.StarGift) obj).id == ((TL_stars.StarGift) obj2).id;
                }
            }
            if (obj instanceof TL_stars.SavedStarGift) {
                Object obj3 = tacVar2.H;
                if (obj3 instanceof TL_stars.SavedStarGift) {
                    TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj;
                    TL_stars.SavedStarGift savedStarGift2 = (TL_stars.SavedStarGift) obj3;
                    return savedStarGift.gift.id == savedStarGift2.gift.id && savedStarGift.date == savedStarGift2.date && savedStarGift.saved_id == savedStarGift2.saved_id;
                }
            }
        }
        return tacVar.A == tacVar2.A && tacVar.e == tacVar2.e && tacVar.C == tacVar2.C && TextUtils.equals(tacVar.m, tacVar2.m);
    }
}
