// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class t35 extends xkc {
    public static final /* synthetic */ int b = 0;

    static {
        xkc.h(new t35());
    }

    public static ykc i(int i, TL_stars.StarGift starGift, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        ykc M = ykc.M(t35.class);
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

    public static ykc j(TL_stars.SavedStarGift savedStarGift, boolean z, boolean z2) {
        ykc M = ykc.M(t35.class);
        M.v = 1;
        M.A = 0;
        M.H = savedStarGift;
        M.r = true;
        M.f = z;
        M.s = z2;
        return M;
    }

    @Override // xkc
    public final void a(bi9 bi9Var, View view, ykc ykcVar) {
        ((u35) view).e(ykcVar.h, false);
    }

    @Override // xkc
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        u35 u35Var = (u35) view;
        Object obj = ykcVar.H;
        boolean z2 = false;
        if (obj instanceof t25) {
            t25 t25Var = (t25) obj;
            kd kdVar = u35Var.K;
            TextView textView = u35Var.J;
            TextView textView2 = u35Var.I;
            TextView textView3 = u35Var.N;
            r35 r35Var = u35Var.e;
            mf0 mf0Var = u35Var.E;
            TextView textView4 = u35Var.M;
            int d = t25Var.d();
            if (u35Var.l0 != t25Var) {
                w9b h1 = fbb.h1(mf0Var, mf0Var.getImageReceiver(), d);
                u35Var.O = h1;
                h1.run();
                u35Var.O = null;
            }
            r35Var.d(null);
            r35Var.e(null);
            r35Var.g(null);
            textView2.setText(wi6.G(d, "Gift2Months", new Object[0]));
            textView.setText(wi6.M0(2131743707, null));
            textView2.setVisibility(0);
            textView.setVisibility(0);
            mf0Var.setTranslationY(-bm.M(8.0f));
            u35Var.n.setVisibility(8);
            u35Var.G.setVisibility(8);
            if (t25Var.c == null && t25Var.d == null) {
                textView3.setVisibility(8);
            } else {
                textView3.setTextColor(p0c.I.o() ? -1333971 : -2722014);
                textView3.setVisibility(0);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(wi6.E(t25Var.g(), ','));
                spannableStringBuilder.setSpan(new vkc(bm.o()), 0, spannableStringBuilder.length(), 33);
                gp2[] gp2VarArr = new gp2[1];
                textView3.setText(fbb.c1(false, wi6.V(null, null, 2131746622, spannableStringBuilder), 0.48f, gp2VarArr));
                gp2VarArr[0].H = 0.8f;
            }
            FrameLayout.LayoutParams layoutParams = u35Var.F;
            layoutParams.gravity = 49;
            mf0Var.setLayoutParams(layoutParams);
            textView4.setPadding(bm.M(10.0f), 0, bm.M(10.0f), 0);
            textView4.setTextSize(1, 12.0f);
            textView4.setText(t25Var.c());
            u35Var.u0 = (byte) 0;
            u35Var.L.setBackground(p0c.Z(bm.M(13.0f), 422810068));
            textView4.setTextColor(-13397548);
            ((ViewGroup.MarginLayoutParams) kdVar.getLayoutParams()).topMargin = bm.M(130.0f);
            ((FrameLayout.LayoutParams) kdVar.getLayoutParams()).gravity = 49;
            u35Var.l0 = t25Var;
            u35Var.m0 = null;
            u35Var.c0 = t25Var;
            u35Var.d0 = null;
            u35Var.f0 = false;
            u35Var.g0 = null;
            u35Var.h0 = false;
            u35Var.i0 = false;
            u35Var.j0 = false;
            u35Var.R = null;
            u35Var.S = null;
            u35Var.d(false, false);
            u35Var.l();
        } else if (obj instanceof TL_stars.StarGift) {
            TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
            boolean z3 = ykcVar.e;
            Object obj2 = ykcVar.I;
            u35Var.h(starGift, z3, obj2 instanceof Boolean ? ((Boolean) obj2).booleanValue() : false, ykcVar.r, ykcVar.s, ykcVar.u);
        } else if (obj instanceof TL_stars.SavedStarGift) {
            z2 = u35Var.i((TL_stars.SavedStarGift) obj, ykcVar.r, ykcVar.s);
        }
        if (ykcVar.f) {
            u35Var.c(ykcVar.e, z2);
        }
        u35Var.e(ykcVar.h, z2);
        u35Var.d.setAlpha(ykcVar.g ? 1.0f : 0.65f);
        u35Var.f.setAlpha(ykcVar.g ? 1.0f : 0.5f);
    }

    @Override // xkc
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        return new u35(i, k0cVar, context);
    }

    @Override // xkc
    public final boolean e(ykc ykcVar, ykc ykcVar2) {
        if (ykcVar.r != ykcVar2.r) {
            return false;
        }
        Object obj = ykcVar.H;
        if (obj != null || ykcVar2.H != null) {
            if (obj instanceof t25) {
                return obj == ykcVar2.H;
            }
            if (obj instanceof TL_stars.StarGift) {
                Object obj2 = ykcVar2.H;
                if (obj2 instanceof TL_stars.StarGift) {
                    return ((TL_stars.StarGift) obj).id == ((TL_stars.StarGift) obj2).id;
                }
            }
            if (obj instanceof TL_stars.SavedStarGift) {
                Object obj3 = ykcVar2.H;
                if (obj3 instanceof TL_stars.SavedStarGift) {
                    TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj;
                    TL_stars.SavedStarGift savedStarGift2 = (TL_stars.SavedStarGift) obj3;
                    return savedStarGift.gift.id == savedStarGift2.gift.id && savedStarGift.date == savedStarGift2.date && savedStarGift.saved_id == savedStarGift2.saved_id;
                }
            }
        }
        return ykcVar.A == ykcVar2.A && ykcVar.e == ykcVar2.e && ykcVar.C == ykcVar2.C && TextUtils.equals(ykcVar.m, ykcVar2.m);
    }
}
