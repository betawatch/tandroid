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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ep0 extends la {
    public final /* synthetic */ lp0 d;

    public ep0(lp0 lp0Var) {
        this.d = lp0Var;
    }

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        return ((kp0) this.d.d0.get(xa9Var.b())).b;
    }

    @Override // aa9
    public final int b() {
        return this.d.d0.size();
    }

    @Override // aa9
    public final int d(int i) {
        return ((kp0) this.d.d0.get(i)).a;
    }

    @Override // aa9
    public final void t(xa9 xa9Var, int i) {
        lp0 lp0Var;
        int i2;
        int i3 = xa9Var.f;
        if (i3 == 4 || i3 == 14 || i3 == 15) {
            return;
        }
        if (i3 == 1 || i3 == 12 || i3 == 16) {
            ql1 ql1Var = (ql1) xa9Var.a;
            ql1Var.setTitle(((kp0) this.d.d0.get(i)).c);
            ql1Var.c(false);
            if (xa9Var.f == 12) {
                ql1Var.setPadding(hm.L(3.0f), ql1Var.getPaddingTop(), ql1Var.getPaddingRight(), ql1Var.getPaddingBottom());
                return;
            }
            return;
        }
        if (i3 == 0) {
            k4b k4bVar = (k4b) xa9Var.a;
            k4bVar.a(Integer.toString(this.d.U.level), 0, null, nd6.M0(2131753120, null));
            lp0 lp0Var2 = this.d;
            TL_stats.TL_statsPercentValue tL_statsPercentValue = lp0Var2.U.premium_audience;
            if (tL_statsPercentValue != null) {
                double d = tL_statsPercentValue.total;
                if (d != 0.0d) {
                    k4bVar.a("≈" + ((int) this.d.U.premium_audience.part), 1, String.format(Locale.US, "%.1f", Float.valueOf((((float) tL_statsPercentValue.part) / ((float) d)) * 100.0f)).concat("%"), nd6.M0(de2.V(this.d.j0) ? 2131746626 : 2131746736, null));
                    k4bVar.a(String.valueOf(this.d.U.boosts), 2, null, nd6.M0(2131753123, null));
                    TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.d.U;
                    k4bVar.a(String.valueOf(Math.max(0, tL_premium_boostsStatus.next_level_boosts - tL_premium_boostsStatus.boosts)), 3, null, nd6.M0(2131753118, null));
                    k4bVar.setPadding(hm.L(23.0f), k4bVar.getPaddingTop(), hm.L(23.0f), k4bVar.getPaddingBottom());
                    return;
                }
            }
            k4bVar.a("~0", 1, "0%", nd6.M0(de2.V(lp0Var2.j0) ? 2131746626 : 2131746736, null));
            k4bVar.a(String.valueOf(this.d.U.boosts), 2, null, nd6.M0(2131753123, null));
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = this.d.U;
            k4bVar.a(String.valueOf(Math.max(0, tL_premium_boostsStatus2.next_level_boosts - tL_premium_boostsStatus2.boosts)), 3, null, nd6.M0(2131753118, null));
            k4bVar.setPadding(hm.L(23.0f), k4bVar.getPaddingTop(), hm.L(23.0f), k4bVar.getPaddingBottom());
            return;
        }
        if (i3 == 5) {
            TL_stories.Boost boost = ((kp0) this.d.d0.get(i)).d;
            TLRPC.User Y1 = ye7.t1(this.d.T).Y1(Long.valueOf(boost.user_id));
            sz4 sz4Var = (sz4) xa9Var.a;
            int i4 = boost.multiplier;
            long j = boost.expires;
            sz4Var.d(Y1, rw2.p(Y1), i4 > 1 ? nd6.a0("BoostsExpireOn", null, 2131753122, nd6.r(j, false)) : nd6.a0("BoostExpireOn", null, 2131753622, nd6.r(j, false)), !((kp0) this.d.d0.get(i)).f);
            sz4Var.setStatus(boost);
            sz4Var.setAvatarPadding(5);
            return;
        }
        if (i3 == 6) {
            job jobVar = (job) xa9Var.a;
            jobVar.setText(((kp0) this.d.d0.get(i)).c);
            jobVar.setTextColor(brb.p1(0.875f, -1));
            return;
        }
        if (i3 == 9) {
            il6 il6Var = (il6) xa9Var.a;
            lp0 lp0Var3 = this.d;
            if (lp0Var3.e0 == 0) {
                il6Var.b(R.drawable.arrow_more, 5, nd6.G(lp0Var3.a0, "BoostingShowMoreBoosts", new Object[0]), false);
                return;
            } else {
                il6Var.b(R.drawable.arrow_more, 5, nd6.G(lp0Var3.c0, "BoostingShowMoreGifts", new Object[0]), false);
                return;
            }
        }
        if (i3 == 3) {
            ((g76) xa9Var.a).setLink(((kp0) this.d.d0.get(i)).c);
            return;
        }
        if (i3 == 11) {
            TL_stories.PrepaidGiveaway prepaidGiveaway = ((kp0) this.d.d0.get(i)).e;
            vz4 vz4Var = (vz4) xa9Var.a;
            if (prepaidGiveaway instanceof TL_stories.TL_prepaidGiveaway) {
                vz4Var.d(prepaidGiveaway, nd6.G(prepaidGiveaway.quantity, "BoostingTelegramPremiumCountPlural", new Object[0]), nd6.G(prepaidGiveaway.quantity, "BoostingSubscriptionsCountPlural", nd6.G(((TL_stories.TL_prepaidGiveaway) prepaidGiveaway).months, "PrepaidGiveawayMonths", new Object[0])), !r12.f);
            } else if (prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway) {
                TL_stories.TL_prepaidStarsGiveaway tL_prepaidStarsGiveaway = (TL_stories.TL_prepaidStarsGiveaway) prepaidGiveaway;
                vz4Var.d(prepaidGiveaway, nd6.H(',', "BoostingStarsCountPlural", (int) tL_prepaidStarsGiveaway.stars), nd6.G(tL_prepaidStarsGiveaway.quantity, "AmongWinners", new Object[0]), !r12.f);
            }
            vz4Var.setImage(prepaidGiveaway);
            vz4Var.setAvatarPadding(5);
            return;
        }
        if (i3 == 13) {
            if (this.d.W.getTag() == null || ((Integer) this.d.W.getTag()).intValue() != Objects.hash(Integer.valueOf(this.d.p0), Integer.valueOf(this.d.o0))) {
                lp0 lp0Var4 = this.d;
                lp0Var4.W.setTag(Integer.valueOf(Objects.hash(Integer.valueOf(lp0Var4.p0), Integer.valueOf(this.d.o0))));
                this.d.W.f();
                lp0 lp0Var5 = this.d;
                lp0Var5.W.a(0, nd6.G(lp0Var5.p0, "BoostingBoostsCount", new Object[0]), null);
                if (ye7.t1(this.d.T).m4.W1.f && (i2 = (lp0Var = this.d).o0) > 0 && i2 != lp0Var.p0) {
                    lp0Var.W.a(1, nd6.G(i2, "BoostingGiftsCount", new Object[0]), null);
                }
                lp0 lp0Var6 = this.d;
                lp0Var6.W.setInitialTabId(lp0Var6.e0);
                this.d.W.c();
            }
        }
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        ViewGroup k4bVar;
        View view;
        wqb wqbVar;
        wqb wqbVar2;
        byte b = 0;
        lp0 lp0Var = this.d;
        switch (i) {
            case 0:
                k4bVar = new k4b(lp0Var.getParentActivity(), 2);
                view = k4bVar;
                return ow6.h(view, view, -1, -2);
            case 1:
            case 16:
                ql1 ql1Var = new ql1(lp0Var.getParentActivity(), null);
                ql1Var.setPadding(ql1Var.getPaddingLeft(), hm.L(16.0f), ql1Var.getRight(), hm.L(16.0f));
                view = ql1Var;
                return ow6.h(view, view, -1, -2);
            case 2:
                view = new kfa(viewGroup.getContext(), 0, 0);
                return ow6.h(view, view, -1, -2);
            case 3:
                g76 g76Var = new g76(lp0Var.getParentActivity(), lp0Var, null, false, false);
                g76Var.d.setVisibility(8);
                g76Var.a.setGravity(17);
                g76Var.h.setVisibility(8);
                g76Var.w.setVisibility(8);
                g76Var.setPadding(hm.L(11.0f), 0, hm.L(11.0f), hm.L(24.0f));
                view = g76Var;
                return ow6.h(view, view, -1, -2);
            case 4:
            default:
                w3d.b();
                return null;
            case 5:
                view = new sz4(lp0Var.getParentActivity());
                return ow6.h(view, view, -1, -2);
            case 6:
                Context context = viewGroup.getContext();
                wqbVar = ((e) lp0Var).resourceProvider;
                view = new job(20, wqbVar, context);
                return ow6.h(view, view, -1, -2);
            case 7:
                view = new el4(lp0Var.getParentActivity(), 8, (byte) 0);
                return ow6.h(view, view, -1, -2);
            case 8:
                k4bVar = new b6(lp0Var.getParentActivity(), (byte) 2);
                TextView textView = new TextView(lp0Var.getParentActivity());
                te4.u(14.0f, de2.V(lp0Var.j0) ? 2131747933 : 2131747934, 1, textView, null);
                asb.X(textView, brb.y6, null);
                textView.setGravity(17);
                k4bVar.addView(textView, dve.d(-1, -2.0f, 0, 0.0f, 16.0f, 0.0f, 0.0f));
                view = k4bVar;
                return ow6.h(view, view, -1, -2);
            case 9:
                dp0 dp0Var = new dp0(lp0Var.getParentActivity(), b);
                dp0Var.a(brb.v6, brb.u6);
                view = dp0Var;
                return ow6.h(view, view, -1, -2);
            case 10:
                tnb tnbVar = new tnb(lp0Var.getParentActivity());
                tnbVar.o(R.drawable.msg_gift_premium, nd6.a0(null, null, 2131753473, new Object[0]), false);
                tnbVar.s = 64;
                int i2 = brb.q6;
                tnbVar.g(i2, i2);
                view = tnbVar;
                return ow6.h(view, view, -1, -2);
            case 11:
                view = new vz4(lp0Var.getParentActivity());
                return ow6.h(view, view, -1, -2);
            case 12:
                ql1 ql1Var2 = new ql1(lp0Var.getParentActivity(), null);
                ql1Var2.setPadding(ql1Var2.getPaddingLeft(), hm.L(16.0f), ql1Var2.getRight(), hm.L(8.0f));
                view = ql1Var2;
                return ow6.h(view, view, -1, -2);
            case 13:
                Activity parentActivity = lp0Var.getParentActivity();
                wqbVar2 = ((e) lp0Var).resourceProvider;
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = new ScrollSlidingTextTabStrip(parentActivity, wqbVar2);
                lp0Var.W = scrollSlidingTextTabStrip;
                int i3 = brb.wi;
                int i4 = brb.vi;
                scrollSlidingTextTabStrip.M = i3;
                scrollSlidingTextTabStrip.N = i4;
                scrollSlidingTextTabStrip.updateColors();
                su suVar = new su(this, lp0Var.getParentActivity());
                lp0Var.W.setDelegate(new jcd((Object) this, (byte) 12));
                suVar.addView(lp0Var.W, dve.c(48.0f, -2));
                view = suVar;
                return ow6.h(view, view, -1, -2);
            case 14:
                view = lp0Var.o0(lp0Var.getParentActivity());
                return ow6.h(view, view, -1, -2);
            case 15:
                tb tbVar = new tb((byte) 1, lp0Var.getParentActivity(), this);
                tbVar.setTag(-33024);
                view = tbVar;
                return ow6.h(view, view, -1, -2);
        }
    }
}
