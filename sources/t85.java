// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class t85 extends xrc {
    public static final /* synthetic */ int b = 0;

    static {
        xrc.h(new t85());
    }

    public static yrc i(int i, TL_stars.StarGift starGift, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        yrc M = yrc.M(t85.class);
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

    public static yrc j(TL_stars.SavedStarGift savedStarGift, boolean z, boolean z2) {
        yrc M = yrc.M(t85.class);
        M.v = 1;
        M.A = 0;
        M.H = savedStarGift;
        M.r = true;
        M.f = z;
        M.s = z2;
        return M;
    }

    @Override // xrc
    public final void a(un9 un9Var, View view, yrc yrcVar) {
        ((u85) view).e(yrcVar.h, false);
    }

    @Override // xrc
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        u85 u85Var = (u85) view;
        Object obj = yrcVar.H;
        boolean z2 = false;
        if (obj instanceof s75) {
            s75 s75Var = (s75) obj;
            me meVar = u85Var.N;
            TextView textView = u85Var.M;
            TextView textView2 = u85Var.L;
            TextView textView3 = u85Var.Q;
            r85 r85Var = u85Var.e;
            yg0 yg0Var = u85Var.H;
            TextView textView4 = u85Var.P;
            int d = s75Var.d();
            if (u85Var.o0 != s75Var) {
                vgb o1 = eib.o1(yg0Var, yg0Var.getImageReceiver(), d);
                u85Var.R = o1;
                o1.run();
                u85Var.R = null;
            }
            r85Var.d(null);
            r85Var.e(null);
            r85Var.g(null);
            textView2.setText(uo6.G(d, "Gift2Months", new Object[0]));
            textView.setText(uo6.M0(2131743679, null));
            textView2.setVisibility(0);
            textView.setVisibility(0);
            yg0Var.setTranslationY(-cn.M(8.0f));
            u85Var.n.setVisibility(8);
            u85Var.J.setVisibility(8);
            if (s75Var.c == null && s75Var.d == null) {
                textView3.setVisibility(8);
            } else {
                textView3.setTextColor(d7c.I.o() ? -1333971 : -2722014);
                textView3.setVisibility(0);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(uo6.E(s75Var.g(), ','));
                spannableStringBuilder.setSpan(new vrc(cn.o()), 0, spannableStringBuilder.length(), 33);
                nr2[] nr2VarArr = new nr2[1];
                textView3.setText(eib.j1(false, uo6.V(null, null, 2131746594, spannableStringBuilder), 0.48f, nr2VarArr));
                nr2VarArr[0].K = 0.8f;
            }
            FrameLayout.LayoutParams layoutParams = u85Var.I;
            layoutParams.gravity = 49;
            yg0Var.setLayoutParams(layoutParams);
            textView4.setPadding(cn.M(10.0f), 0, cn.M(10.0f), 0);
            textView4.setTextSize(1, 12.0f);
            textView4.setText(s75Var.c());
            u85Var.x0 = (byte) 0;
            u85Var.O.setBackground(d7c.Z(cn.M(13.0f), 422810068));
            textView4.setTextColor(-13397548);
            ((ViewGroup.MarginLayoutParams) meVar.getLayoutParams()).topMargin = cn.M(130.0f);
            ((FrameLayout.LayoutParams) meVar.getLayoutParams()).gravity = 49;
            u85Var.o0 = s75Var;
            u85Var.p0 = null;
            u85Var.f0 = s75Var;
            u85Var.g0 = null;
            u85Var.i0 = false;
            u85Var.j0 = null;
            u85Var.k0 = false;
            u85Var.l0 = false;
            u85Var.m0 = false;
            u85Var.U = null;
            u85Var.V = null;
            u85Var.d(false, false);
            u85Var.l();
        } else if (obj instanceof TL_stars.StarGift) {
            TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
            boolean z3 = yrcVar.e;
            Object obj2 = yrcVar.I;
            u85Var.h(starGift, z3, obj2 instanceof Boolean ? ((Boolean) obj2).booleanValue() : false, yrcVar.r, yrcVar.s, yrcVar.u);
        } else if (obj instanceof TL_stars.SavedStarGift) {
            z2 = u85Var.i((TL_stars.SavedStarGift) obj, yrcVar.r, yrcVar.s);
        }
        if (yrcVar.f) {
            u85Var.c(yrcVar.e, z2);
        }
        u85Var.e(yrcVar.h, z2);
        u85Var.d.setAlpha(yrcVar.g ? 1.0f : 0.65f);
        u85Var.f.setAlpha(yrcVar.g ? 1.0f : 0.5f);
    }

    @Override // xrc
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        return new u85(i, z6cVar, context);
    }

    @Override // xrc
    public final boolean e(yrc yrcVar, yrc yrcVar2) {
        if (yrcVar.r != yrcVar2.r) {
            return false;
        }
        Object obj = yrcVar.H;
        if (obj != null || yrcVar2.H != null) {
            if (obj instanceof s75) {
                return obj == yrcVar2.H;
            }
            if (obj instanceof TL_stars.StarGift) {
                Object obj2 = yrcVar2.H;
                if (obj2 instanceof TL_stars.StarGift) {
                    return ((TL_stars.StarGift) obj).id == ((TL_stars.StarGift) obj2).id;
                }
            }
            if (obj instanceof TL_stars.SavedStarGift) {
                Object obj3 = yrcVar2.H;
                if (obj3 instanceof TL_stars.SavedStarGift) {
                    TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj;
                    TL_stars.SavedStarGift savedStarGift2 = (TL_stars.SavedStarGift) obj3;
                    return savedStarGift.gift.id == savedStarGift2.gift.id && savedStarGift.date == savedStarGift2.date && savedStarGift.saved_id == savedStarGift2.saved_id;
                }
            }
        }
        return yrcVar.A == yrcVar2.A && yrcVar.e == yrcVar2.e && yrcVar.C == yrcVar2.C && TextUtils.equals(yrcVar.m, yrcVar2.m);
    }
}
