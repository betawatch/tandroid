// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class p85 extends yae {
    public static final /* synthetic */ int b = 0;

    static {
        yae.h(new p85());
    }

    public static zae i(int i, TL_stars.StarGift starGift, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        zae M = zae.M(p85.class);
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

    public static zae j(TL_stars.SavedStarGift savedStarGift, boolean z, boolean z2) {
        zae M = zae.M(p85.class);
        M.v = 1;
        M.A = 0;
        M.H = savedStarGift;
        M.r = true;
        M.f = z;
        M.s = z2;
        return M;
    }

    @Override // yae
    public final void a(pn9 pn9Var, View view, zae zaeVar) {
        ((q85) view).e(zaeVar.h, false);
    }

    @Override // yae
    public final void b(View view, zae zaeVar, boolean z, kce kceVar, qce qceVar) {
        q85 q85Var = (q85) view;
        Object obj = zaeVar.H;
        boolean z2 = false;
        if (obj instanceof o75) {
            o75 o75Var = (o75) obj;
            me meVar = q85Var.N;
            TextView textView = q85Var.M;
            TextView textView2 = q85Var.L;
            TextView textView3 = q85Var.Q;
            n85 n85Var = q85Var.e;
            vg0 vg0Var = q85Var.H;
            TextView textView4 = q85Var.P;
            int d = o75Var.d();
            if (q85Var.o0 != o75Var) {
                pgb o1 = xhb.o1(vg0Var, vg0Var.getImageReceiver(), d);
                q85Var.R = o1;
                o1.run();
                q85Var.R = null;
            }
            n85Var.d(null);
            n85Var.e(null);
            n85Var.g(null);
            textView2.setText(oo6.G(d, "Gift2Months", new Object[0]));
            textView.setText(oo6.M0(2131743679, null));
            textView2.setVisibility(0);
            textView.setVisibility(0);
            vg0Var.setTranslationY(-an.M(8.0f));
            q85Var.n.setVisibility(8);
            q85Var.J.setVisibility(8);
            if (o75Var.c == null && o75Var.d == null) {
                textView3.setVisibility(8);
            } else {
                textView3.setTextColor(fqd.I.o() ? -1333971 : -2722014);
                textView3.setVisibility(0);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(oo6.E(o75Var.g(), ','));
                spannableStringBuilder.setSpan(new wae(an.o()), 0, spannableStringBuilder.length(), 33);
                gr2[] gr2VarArr = new gr2[1];
                textView3.setText(xhb.j1(false, oo6.V(null, null, 2131746594, spannableStringBuilder), 0.48f, gr2VarArr));
                gr2VarArr[0].K = 0.8f;
            }
            FrameLayout.LayoutParams layoutParams = q85Var.I;
            layoutParams.gravity = 49;
            vg0Var.setLayoutParams(layoutParams);
            textView4.setPadding(an.M(10.0f), 0, an.M(10.0f), 0);
            textView4.setTextSize(1, 12.0f);
            textView4.setText(o75Var.c());
            q85Var.x0 = (byte) 0;
            q85Var.O.setBackground(fqd.Z(an.M(13.0f), 422810068));
            textView4.setTextColor(-13397548);
            ((ViewGroup.MarginLayoutParams) meVar.getLayoutParams()).topMargin = an.M(130.0f);
            ((FrameLayout.LayoutParams) meVar.getLayoutParams()).gravity = 49;
            q85Var.o0 = o75Var;
            q85Var.p0 = null;
            q85Var.f0 = o75Var;
            q85Var.g0 = null;
            q85Var.i0 = false;
            q85Var.j0 = null;
            q85Var.k0 = false;
            q85Var.l0 = false;
            q85Var.m0 = false;
            q85Var.U = null;
            q85Var.V = null;
            q85Var.d(false, false);
            q85Var.l();
        } else if (obj instanceof TL_stars.StarGift) {
            TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
            boolean z3 = zaeVar.e;
            Object obj2 = zaeVar.I;
            q85Var.h(starGift, z3, obj2 instanceof Boolean ? ((Boolean) obj2).booleanValue() : false, zaeVar.r, zaeVar.s, zaeVar.u);
        } else if (obj instanceof TL_stars.SavedStarGift) {
            z2 = q85Var.i((TL_stars.SavedStarGift) obj, zaeVar.r, zaeVar.s);
        }
        if (zaeVar.f) {
            q85Var.c(zaeVar.e, z2);
        }
        q85Var.e(zaeVar.h, z2);
        q85Var.d.setAlpha(zaeVar.g ? 1.0f : 0.65f);
        q85Var.f.setAlpha(zaeVar.g ? 1.0f : 0.5f);
    }

    @Override // yae
    public final View d(Context context, pn9 pn9Var, int i, bqd bqdVar) {
        return new q85(i, bqdVar, context);
    }

    @Override // yae
    public final boolean e(zae zaeVar, zae zaeVar2) {
        if (zaeVar.r != zaeVar2.r) {
            return false;
        }
        Object obj = zaeVar.H;
        if (obj != null || zaeVar2.H != null) {
            if (obj instanceof o75) {
                return obj == zaeVar2.H;
            }
            if (obj instanceof TL_stars.StarGift) {
                Object obj2 = zaeVar2.H;
                if (obj2 instanceof TL_stars.StarGift) {
                    return ((TL_stars.StarGift) obj).id == ((TL_stars.StarGift) obj2).id;
                }
            }
            if (obj instanceof TL_stars.SavedStarGift) {
                Object obj3 = zaeVar2.H;
                if (obj3 instanceof TL_stars.SavedStarGift) {
                    TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj;
                    TL_stars.SavedStarGift savedStarGift2 = (TL_stars.SavedStarGift) obj3;
                    return savedStarGift.gift.id == savedStarGift2.gift.id && savedStarGift.date == savedStarGift2.date && savedStarGift.saved_id == savedStarGift2.saved_id;
                }
            }
        }
        return zaeVar.A == zaeVar2.A && zaeVar.e == zaeVar2.e && zaeVar.C == zaeVar2.C && TextUtils.equals(zaeVar.m, zaeVar2.m);
    }
}
