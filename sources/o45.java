// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class o45 extends c3f {
    public static final /* synthetic */ int b = 0;

    static {
        c3f.h(new o45());
    }

    public static d3f i(int i, TL_stars.StarGift starGift, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        d3f M = d3f.M(o45.class);
        M.v = 1;
        M.A = i;
        M.H = starGift;
        M.e = z;
        M.I = Boolean.valueOf(z2);
        M.s = z4;
        M.r = z3;
        M.u = z5;
        return M;
    }

    public static d3f j(dmc dmcVar, boolean z, boolean z2) {
        d3f M = d3f.M(o45.class);
        M.v = 1;
        M.A = 0;
        M.H = dmcVar;
        M.r = true;
        M.f = z;
        M.s = z2;
        return M;
    }

    @Override // c3f
    public final void a(kf9 kf9Var, View view, d3f d3fVar) {
        ((p45) view).e(d3fVar.h, false);
    }

    @Override // c3f
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        p45 p45Var = (p45) view;
        Object obj = d3fVar.H;
        boolean z2 = false;
        if (obj instanceof o35) {
            o35 o35Var = (o35) obj;
            ie ieVar = p45Var.N;
            TextView textView = p45Var.M;
            TextView textView2 = p45Var.L;
            TextView textView3 = p45Var.Q;
            m45 m45Var = p45Var.e;
            cg0 cg0Var = p45Var.H;
            TextView textView4 = p45Var.P;
            int d = o35Var.d();
            if (p45Var.o0 != o35Var) {
                k6b o1 = s7b.o1(cg0Var, cg0Var.getImageReceiver(), d);
                p45Var.R = o1;
                o1.run();
                p45Var.R = null;
            }
            m45Var.d(null);
            m45Var.e(null);
            m45Var.g(null);
            textView2.setText(ki6.G(d, "Gift2Months", new Object[0]));
            textView.setText(ki6.M0(2131743679, null));
            textView2.setVisibility(0);
            textView.setVisibility(0);
            cg0Var.setTranslationY(-nm.M(8.0f));
            p45Var.n.setVisibility(8);
            p45Var.J.setVisibility(8);
            if (o35Var.c != null) {
                textView3.setTextColor(aje.I.o() ? -1333971 : -2722014);
                textView3.setVisibility(0);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ki6.E(o35Var.g(), ','));
                spannableStringBuilder.setSpan(new a3f(nm.o()), 0, spannableStringBuilder.length(), 33);
                so2[] so2VarArr = new so2[1];
                textView3.setText(s7b.j1(false, ki6.V(null, null, 2131746594, spannableStringBuilder), 0.48f, so2VarArr));
                so2VarArr[0].K = 0.8f;
            } else {
                textView3.setVisibility(8);
            }
            FrameLayout.LayoutParams layoutParams = p45Var.I;
            layoutParams.gravity = 49;
            cg0Var.setLayoutParams(layoutParams);
            textView4.setPadding(nm.M(10.0f), 0, nm.M(10.0f), 0);
            textView4.setTextSize(1, 12.0f);
            textView4.setText(o35Var.c());
            p45Var.x0 = (byte) 0;
            p45Var.O.setBackground(aje.Z(nm.M(13.0f), 422810068));
            textView4.setTextColor(-13397548);
            ((ViewGroup.MarginLayoutParams) ieVar.getLayoutParams()).topMargin = nm.M(130.0f);
            ((FrameLayout.LayoutParams) ieVar.getLayoutParams()).gravity = 49;
            p45Var.o0 = o35Var;
            p45Var.p0 = null;
            p45Var.f0 = o35Var;
            p45Var.g0 = null;
            p45Var.i0 = false;
            p45Var.j0 = null;
            p45Var.k0 = false;
            p45Var.l0 = false;
            p45Var.m0 = false;
            p45Var.U = null;
            p45Var.V = null;
            p45Var.d(false, false);
            p45Var.l();
        } else if (obj instanceof TL_stars.StarGift) {
            TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
            boolean z3 = d3fVar.e;
            Object obj2 = d3fVar.I;
            p45Var.h(starGift, z3, obj2 instanceof Boolean ? ((Boolean) obj2).booleanValue() : false, d3fVar.r, d3fVar.s, d3fVar.u);
        } else if (obj instanceof dmc) {
            z2 = p45Var.i((dmc) obj, d3fVar.r, d3fVar.s);
        }
        if (d3fVar.f) {
            p45Var.c(d3fVar.e, z2);
        }
        p45Var.e(d3fVar.h, z2);
        p45Var.d.setAlpha(d3fVar.g ? 1.0f : 0.65f);
        p45Var.f.setAlpha(d3fVar.g ? 1.0f : 0.5f);
    }

    @Override // c3f
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        return new p45(i, wieVar, context);
    }

    @Override // c3f
    public final boolean e(d3f d3fVar, d3f d3fVar2) {
        if (d3fVar.r != d3fVar2.r) {
            return false;
        }
        Object obj = d3fVar.H;
        if (obj != null || d3fVar2.H != null) {
            if (obj instanceof o35) {
                return obj == d3fVar2.H;
            }
            if (obj instanceof TL_stars.StarGift) {
                Object obj2 = d3fVar2.H;
                if (obj2 instanceof TL_stars.StarGift) {
                    return ((TL_stars.StarGift) obj).id == ((TL_stars.StarGift) obj2).id;
                }
            }
            if (obj instanceof dmc) {
                Object obj3 = d3fVar2.H;
                if (obj3 instanceof dmc) {
                    dmc dmcVar = (dmc) obj;
                    dmc dmcVar2 = (dmc) obj3;
                    return dmcVar.gift.id == dmcVar2.gift.id && dmcVar.date == dmcVar2.date && dmcVar.saved_id == dmcVar2.saved_id;
                }
            }
        }
        return d3fVar.A == d3fVar2.A && d3fVar.e == d3fVar2.e && d3fVar.C == d3fVar2.C && TextUtils.equals(d3fVar.m, d3fVar2.m);
    }
}
