// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class q85 extends kce {
    public static final /* synthetic */ int b = 0;

    static {
        kce.h(new q85());
    }

    public static lce i(int i, TL_stars.StarGift starGift, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        lce M = lce.M(q85.class);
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

    public static lce j(TL_stars.SavedStarGift savedStarGift, boolean z, boolean z2) {
        lce M = lce.M(q85.class);
        M.v = 1;
        M.A = 0;
        M.H = savedStarGift;
        M.r = true;
        M.f = z;
        M.s = z2;
        return M;
    }

    @Override // kce
    public final void a(oo9 oo9Var, View view, lce lceVar) {
        ((r85) view).e(lceVar.h, false);
    }

    @Override // kce
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        r85 r85Var = (r85) view;
        Object obj = lceVar.H;
        boolean z2 = false;
        if (obj instanceof p75) {
            p75 p75Var = (p75) obj;
            me meVar = r85Var.N;
            TextView textView = r85Var.M;
            TextView textView2 = r85Var.L;
            TextView textView3 = r85Var.Q;
            o85 o85Var = r85Var.e;
            vg0 vg0Var = r85Var.H;
            TextView textView4 = r85Var.P;
            int d = p75Var.d();
            if (r85Var.o0 != p75Var) {
                ohb o1 = wib.o1(vg0Var, vg0Var.getImageReceiver(), d);
                r85Var.R = o1;
                o1.run();
                r85Var.R = null;
            }
            o85Var.d(null);
            o85Var.e(null);
            o85Var.g(null);
            textView2.setText(qo6.G(d, "Gift2Months", new Object[0]));
            textView.setText(qo6.M0(2131743679, null));
            textView2.setVisibility(0);
            textView.setVisibility(0);
            vg0Var.setTranslationY(-an.M(8.0f));
            r85Var.n.setVisibility(8);
            r85Var.J.setVisibility(8);
            if (p75Var.c == null && p75Var.d == null) {
                textView3.setVisibility(8);
            } else {
                textView3.setTextColor(ord.I.o() ? -1333971 : -2722014);
                textView3.setVisibility(0);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(qo6.E(p75Var.g(), ','));
                spannableStringBuilder.setSpan(new ice(an.o()), 0, spannableStringBuilder.length(), 33);
                hr2[] hr2VarArr = new hr2[1];
                textView3.setText(wib.j1(false, qo6.V(null, null, 2131746594, spannableStringBuilder), 0.48f, hr2VarArr));
                hr2VarArr[0].K = 0.8f;
            }
            FrameLayout.LayoutParams layoutParams = r85Var.I;
            layoutParams.gravity = 49;
            vg0Var.setLayoutParams(layoutParams);
            textView4.setPadding(an.M(10.0f), 0, an.M(10.0f), 0);
            textView4.setTextSize(1, 12.0f);
            textView4.setText(p75Var.c());
            r85Var.x0 = (byte) 0;
            r85Var.O.setBackground(ord.Z(an.M(13.0f), 422810068));
            textView4.setTextColor(-13397548);
            ((ViewGroup.MarginLayoutParams) meVar.getLayoutParams()).topMargin = an.M(130.0f);
            ((FrameLayout.LayoutParams) meVar.getLayoutParams()).gravity = 49;
            r85Var.o0 = p75Var;
            r85Var.p0 = null;
            r85Var.f0 = p75Var;
            r85Var.g0 = null;
            r85Var.i0 = false;
            r85Var.j0 = null;
            r85Var.k0 = false;
            r85Var.l0 = false;
            r85Var.m0 = false;
            r85Var.U = null;
            r85Var.V = null;
            r85Var.d(false, false);
            r85Var.l();
        } else if (obj instanceof TL_stars.StarGift) {
            TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
            boolean z3 = lceVar.e;
            Object obj2 = lceVar.I;
            r85Var.h(starGift, z3, obj2 instanceof Boolean ? ((Boolean) obj2).booleanValue() : false, lceVar.r, lceVar.s, lceVar.u);
        } else if (obj instanceof TL_stars.SavedStarGift) {
            z2 = r85Var.i((TL_stars.SavedStarGift) obj, lceVar.r, lceVar.s);
        }
        if (lceVar.f) {
            r85Var.c(lceVar.e, z2);
        }
        r85Var.e(lceVar.h, z2);
        r85Var.d.setAlpha(lceVar.g ? 1.0f : 0.65f);
        r85Var.f.setAlpha(lceVar.g ? 1.0f : 0.5f);
    }

    @Override // kce
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        return new r85(i, krdVar, context);
    }

    @Override // kce
    public final boolean e(lce lceVar, lce lceVar2) {
        if (lceVar.r != lceVar2.r) {
            return false;
        }
        Object obj = lceVar.H;
        if (obj != null || lceVar2.H != null) {
            if (obj instanceof p75) {
                return obj == lceVar2.H;
            }
            if (obj instanceof TL_stars.StarGift) {
                Object obj2 = lceVar2.H;
                if (obj2 instanceof TL_stars.StarGift) {
                    return ((TL_stars.StarGift) obj).id == ((TL_stars.StarGift) obj2).id;
                }
            }
            if (obj instanceof TL_stars.SavedStarGift) {
                Object obj3 = lceVar2.H;
                if (obj3 instanceof TL_stars.SavedStarGift) {
                    TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj;
                    TL_stars.SavedStarGift savedStarGift2 = (TL_stars.SavedStarGift) obj3;
                    return savedStarGift.gift.id == savedStarGift2.gift.id && savedStarGift.date == savedStarGift2.date && savedStarGift.saved_id == savedStarGift2.saved_id;
                }
            }
        }
        return lceVar.A == lceVar2.A && lceVar.e == lceVar2.e && lceVar.C == lceVar2.C && TextUtils.equals(lceVar.m, lceVar2.m);
    }
}
