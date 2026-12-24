// default package

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import j$.util.Objects;
import java.util.Locale;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class lp0 extends oa {
    public final /* synthetic */ sp0 d;

    public lp0(sp0 sp0Var) {
        this.d = sp0Var;
    }

    @Override // ai9
    public final boolean D(cj9 cj9Var) {
        return ((rp0) this.d.d0.get(cj9Var.b())).b;
    }

    @Override // gi9
    public final int b() {
        return this.d.d0.size();
    }

    @Override // gi9
    public final int d(int i) {
        return ((rp0) this.d.d0.get(i)).a;
    }

    @Override // gi9
    public final void t(cj9 cj9Var, int i) {
        sp0 sp0Var;
        int i2;
        int i3 = cj9Var.f;
        if (i3 == 4 || i3 == 14 || i3 == 15) {
            return;
        }
        if (i3 == 1 || i3 == 12 || i3 == 16) {
            zl1 zl1Var = (zl1) cj9Var.a;
            zl1Var.setTitle(((rp0) this.d.d0.get(i)).c);
            zl1Var.c(false);
            if (cj9Var.f == 12) {
                zl1Var.setPadding(bm.M(3.0f), zl1Var.getPaddingTop(), zl1Var.getPaddingRight(), zl1Var.getPaddingBottom());
                return;
            }
            return;
        }
        if (i3 == 0) {
            jdb jdbVar = (jdb) cj9Var.a;
            jdbVar.a(Integer.toString(this.d.U.level), 0, null, wi6.M0(2131753146, null));
            sp0 sp0Var2 = this.d;
            TL_stats.TL_statsPercentValue tL_statsPercentValue = sp0Var2.U.premium_audience;
            if (tL_statsPercentValue != null) {
                double d = tL_statsPercentValue.total;
                if (d != 0.0d) {
                    jdbVar.a("≈" + ((int) this.d.U.premium_audience.part), 1, String.format(Locale.US, "%.1f", Float.valueOf((((float) tL_statsPercentValue.part) / ((float) d)) * 100.0f)).concat("%"), wi6.M0(bf2.V(this.d.j0) ? 2131746523 : 2131746633, null));
                    jdbVar.a(String.valueOf(this.d.U.boosts), 2, null, wi6.M0(2131753149, null));
                    TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.d.U;
                    jdbVar.a(String.valueOf(Math.max(0, tL_premium_boostsStatus.next_level_boosts - tL_premium_boostsStatus.boosts)), 3, null, wi6.M0(2131753144, null));
                    jdbVar.setPadding(bm.M(23.0f), jdbVar.getPaddingTop(), bm.M(23.0f), jdbVar.getPaddingBottom());
                    return;
                }
            }
            jdbVar.a("~0", 1, "0%", wi6.M0(bf2.V(sp0Var2.j0) ? 2131746523 : 2131746633, null));
            jdbVar.a(String.valueOf(this.d.U.boosts), 2, null, wi6.M0(2131753149, null));
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = this.d.U;
            jdbVar.a(String.valueOf(Math.max(0, tL_premium_boostsStatus2.next_level_boosts - tL_premium_boostsStatus2.boosts)), 3, null, wi6.M0(2131753144, null));
            jdbVar.setPadding(bm.M(23.0f), jdbVar.getPaddingTop(), bm.M(23.0f), jdbVar.getPaddingBottom());
            return;
        }
        if (i3 == 5) {
            TL_stories.Boost boost = ((rp0) this.d.d0.get(i)).d;
            TLRPC.User Z1 = pk7.u1(this.d.T).Z1(Long.valueOf(boost.user_id));
            b45 b45Var = (b45) cj9Var.a;
            int i4 = boost.multiplier;
            long j = boost.expires;
            b45Var.d(Z1, yx2.p(Z1), i4 > 1 ? wi6.a0("BoostsExpireOn", null, 2131753148, wi6.r(j, false)) : wi6.a0("BoostExpireOn", null, 2131753648, wi6.r(j, false)), !((rp0) this.d.d0.get(i)).f);
            b45Var.setStatus(boost);
            b45Var.setAvatarPadding(5);
            return;
        }
        if (i3 == 6) {
            wxb wxbVar = (wxb) cj9Var.a;
            wxbVar.setText(((rp0) this.d.d0.get(i)).c);
            wxbVar.setTextColor(p0c.p1(0.875f, -1));
            return;
        }
        if (i3 == 9) {
            uq6 uq6Var = (uq6) cj9Var.a;
            sp0 sp0Var3 = this.d;
            if (sp0Var3.e0 == 0) {
                uq6Var.b(R.drawable.arrow_more, 5, wi6.G(sp0Var3.a0, "BoostingShowMoreBoosts", new Object[0]), false);
                return;
            } else {
                uq6Var.b(R.drawable.arrow_more, 5, wi6.G(sp0Var3.c0, "BoostingShowMoreGifts", new Object[0]), false);
                return;
            }
        }
        if (i3 == 3) {
            ((oc6) cj9Var.a).setLink(((rp0) this.d.d0.get(i)).c);
            return;
        }
        if (i3 == 11) {
            TL_stories.PrepaidGiveaway prepaidGiveaway = ((rp0) this.d.d0.get(i)).e;
            f45 f45Var = (f45) cj9Var.a;
            if (prepaidGiveaway instanceof TL_stories.TL_prepaidGiveaway) {
                f45Var.d(prepaidGiveaway, wi6.G(prepaidGiveaway.quantity, "BoostingTelegramPremiumCountPlural", new Object[0]), wi6.G(prepaidGiveaway.quantity, "BoostingSubscriptionsCountPlural", wi6.G(((TL_stories.TL_prepaidGiveaway) prepaidGiveaway).months, "PrepaidGiveawayMonths", new Object[0])), !r12.f);
            } else if (prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway) {
                TL_stories.TL_prepaidStarsGiveaway tL_prepaidStarsGiveaway = (TL_stories.TL_prepaidStarsGiveaway) prepaidGiveaway;
                f45Var.d(prepaidGiveaway, wi6.H(',', "BoostingStarsCountPlural", (int) tL_prepaidStarsGiveaway.stars), wi6.G(tL_prepaidStarsGiveaway.quantity, "AmongWinners", new Object[0]), !r12.f);
            }
            f45Var.setImage(prepaidGiveaway);
            f45Var.setAvatarPadding(5);
            return;
        }
        if (i3 == 13) {
            if (this.d.W.getTag() == null || ((Integer) this.d.W.getTag()).intValue() != Objects.hash(Integer.valueOf(this.d.p0), Integer.valueOf(this.d.o0))) {
                sp0 sp0Var4 = this.d;
                sp0Var4.W.setTag(Integer.valueOf(Objects.hash(Integer.valueOf(sp0Var4.p0), Integer.valueOf(this.d.o0))));
                this.d.W.g();
                sp0 sp0Var5 = this.d;
                sp0Var5.W.a(0, wi6.G(sp0Var5.p0, "BoostingBoostsCount", new Object[0]), null);
                if (pk7.u1(this.d.T).n4.d2.f && (i2 = (sp0Var = this.d).o0) > 0 && i2 != sp0Var.p0) {
                    sp0Var.W.a(1, wi6.G(i2, "BoostingGiftsCount", new Object[0]), null);
                }
                sp0 sp0Var6 = this.d;
                sp0Var6.W.setInitialTabId(sp0Var6.e0);
                this.d.W.c();
            }
        }
    }

    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        ViewGroup jdbVar;
        View view;
        k0c k0cVar;
        k0c k0cVar2;
        k0c k0cVar3 = null;
        byte b = 0;
        sp0 sp0Var = this.d;
        switch (i) {
            case 0:
                jdbVar = new jdb(sp0Var.getParentActivity(), 2);
                view = jdbVar;
                return j47.h(view, view, -1, -2);
            case 1:
            case 16:
                zl1 zl1Var = new zl1(sp0Var.getParentActivity(), null);
                zl1Var.setPadding(zl1Var.getPaddingLeft(), bm.M(16.0f), zl1Var.getRight(), bm.M(16.0f));
                view = zl1Var;
                return j47.h(view, view, -1, -2);
            case 2:
                view = new aoa(viewGroup.getContext(), 0, 0);
                return j47.h(view, view, -1, -2);
            case 3:
                oc6 oc6Var = new oc6(sp0Var.getParentActivity(), sp0Var, null, false, false);
                oc6Var.d.setVisibility(8);
                oc6Var.a.setGravity(17);
                oc6Var.h.setVisibility(8);
                oc6Var.w.setVisibility(8);
                oc6Var.setPadding(bm.M(11.0f), 0, bm.M(11.0f), bm.M(24.0f));
                view = oc6Var;
                return j47.h(view, view, -1, -2);
            case 4:
            default:
                hed.b();
                return null;
            case 5:
                view = new b45(sp0Var.getParentActivity());
                return j47.h(view, view, -1, -2);
            case 6:
                Context context = viewGroup.getContext();
                k0cVar = ((e) sp0Var).resourceProvider;
                view = new wxb(20, k0cVar, context);
                return j47.h(view, view, -1, -2);
            case 7:
                view = new vn4(sp0Var.getParentActivity(), 8, (byte) 0);
                return j47.h(view, view, -1, -2);
            case 8:
                jdbVar = new b6(sp0Var.getParentActivity(), (byte) 2);
                TextView textView = new TextView(sp0Var.getParentActivity());
                ho4.u(14.0f, bf2.V(sp0Var.j0) ? 2131747831 : 2131747832, 1, textView, null);
                r1c.X(textView, p0c.s6, null);
                textView.setGravity(17);
                jdbVar.addView(textView, o6f.d(-1, -2.0f, 0, 0.0f, 16.0f, 0.0f, 0.0f));
                view = jdbVar;
                return j47.h(view, view, -1, -2);
            case 9:
                kp0 kp0Var = new kp0(sp0Var.getParentActivity(), k0cVar3, b);
                kp0Var.a(p0c.p6, p0c.o6);
                view = kp0Var;
                return j47.h(view, view, -1, -2);
            case 10:
                gxb gxbVar = new gxb(sp0Var.getParentActivity());
                gxbVar.o(R.drawable.msg_gift_premium, wi6.a0(null, null, 2131753499, new Object[0]), false);
                gxbVar.s = 64;
                int i2 = p0c.k6;
                gxbVar.g(i2, i2);
                view = gxbVar;
                return j47.h(view, view, -1, -2);
            case 11:
                view = new f45(sp0Var.getParentActivity());
                return j47.h(view, view, -1, -2);
            case 12:
                zl1 zl1Var2 = new zl1(sp0Var.getParentActivity(), null);
                zl1Var2.setPadding(zl1Var2.getPaddingLeft(), bm.M(16.0f), zl1Var2.getRight(), bm.M(8.0f));
                view = zl1Var2;
                return j47.h(view, view, -1, -2);
            case 13:
                Activity parentActivity = sp0Var.getParentActivity();
                k0cVar2 = ((e) sp0Var).resourceProvider;
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = new ScrollSlidingTextTabStrip(parentActivity, k0cVar2);
                sp0Var.W = scrollSlidingTextTabStrip;
                int i3 = p0c.oi;
                int i4 = p0c.ni;
                scrollSlidingTextTabStrip.M = i3;
                scrollSlidingTextTabStrip.N = i4;
                scrollSlidingTextTabStrip.updateColors();
                sp0Var.W.setCompactPills(true);
                k9a k9aVar = new k9a(this, sp0Var.getParentActivity());
                sp0Var.W.setDelegate(new mnd((Object) this, (byte) 11));
                k9aVar.addView(sp0Var.W, o6f.c(48.0f, -2));
                view = k9aVar;
                return j47.h(view, view, -1, -2);
            case 14:
                view = sp0Var.p0(sp0Var.getParentActivity());
                return j47.h(view, view, -1, -2);
            case 15:
                wb wbVar = new wb((byte) 1, sp0Var.getParentActivity(), this);
                wbVar.setTag(-33024);
                view = wbVar;
                return j47.h(view, view, -1, -2);
        }
    }
}
