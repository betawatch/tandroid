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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class eo0 extends la {
    public final /* synthetic */ lo0 d;

    public eo0(lo0 lo0Var) {
        this.d = lo0Var;
    }

    @Override // qa9
    public final boolean D(ub9 ub9Var) {
        return ((ko0) this.d.d0.get(ub9Var.b())).b;
    }

    @Override // xa9
    public final int b() {
        return this.d.d0.size();
    }

    @Override // xa9
    public final int d(int i) {
        return ((ko0) this.d.d0.get(i)).a;
    }

    @Override // xa9
    public final void t(ub9 ub9Var, int i) {
        lo0 lo0Var;
        int i2;
        int i3 = ub9Var.f;
        if (i3 == 4 || i3 == 14 || i3 == 15) {
            return;
        }
        if (i3 == 1 || i3 == 12 || i3 == 16) {
            sk1 sk1Var = (sk1) ub9Var.a;
            sk1Var.setTitle(((ko0) this.d.d0.get(i)).c);
            sk1Var.c(false);
            if (ub9Var.f == 12) {
                sk1Var.setPadding(hl.M(3.0f), sk1Var.getPaddingTop(), sk1Var.getPaddingRight(), sk1Var.getPaddingBottom());
                return;
            }
            return;
        }
        if (i3 == 0) {
            k5b k5bVar = (k5b) ub9Var.a;
            k5bVar.a(Integer.toString(this.d.U.level), 0, null, xd6.M0(2131753144, null));
            lo0 lo0Var2 = this.d;
            TL_stats.TL_statsPercentValue tL_statsPercentValue = lo0Var2.U.premium_audience;
            if (tL_statsPercentValue != null) {
                double d = tL_statsPercentValue.total;
                if (d != 0.0d) {
                    k5bVar.a("≈" + ((int) this.d.U.premium_audience.part), 1, String.format(Locale.US, "%.1f", Float.valueOf((((float) tL_statsPercentValue.part) / ((float) d)) * 100.0f)).concat("%"), xd6.M0(gd2.V(this.d.j0) ? 2131746650 : 2131746760, null));
                    k5bVar.a(String.valueOf(this.d.U.boosts), 2, null, xd6.M0(2131753147, null));
                    TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.d.U;
                    k5bVar.a(String.valueOf(Math.max(0, tL_premium_boostsStatus.next_level_boosts - tL_premium_boostsStatus.boosts)), 3, null, xd6.M0(2131753142, null));
                    k5bVar.setPadding(hl.M(23.0f), k5bVar.getPaddingTop(), hl.M(23.0f), k5bVar.getPaddingBottom());
                    return;
                }
            }
            k5bVar.a("~0", 1, "0%", xd6.M0(gd2.V(lo0Var2.j0) ? 2131746650 : 2131746760, null));
            k5bVar.a(String.valueOf(this.d.U.boosts), 2, null, xd6.M0(2131753147, null));
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = this.d.U;
            k5bVar.a(String.valueOf(Math.max(0, tL_premium_boostsStatus2.next_level_boosts - tL_premium_boostsStatus2.boosts)), 3, null, xd6.M0(2131753142, null));
            k5bVar.setPadding(hl.M(23.0f), k5bVar.getPaddingTop(), hl.M(23.0f), k5bVar.getPaddingBottom());
            return;
        }
        if (i3 == 5) {
            TL_stories.Boost boost = ((ko0) this.d.d0.get(i)).d;
            TLRPC.User X1 = ef7.s1(this.d.T).X1(Long.valueOf(boost.user_id));
            rz4 rz4Var = (rz4) ub9Var.a;
            int i4 = boost.multiplier;
            long j = boost.expires;
            rz4Var.d(X1, wv2.p(X1), i4 > 1 ? xd6.a0("BoostsExpireOn", null, 2131753146, xd6.r(j, false)) : xd6.a0("BoostExpireOn", null, 2131753646, xd6.r(j, false)), !((ko0) this.d.d0.get(i)).f);
            rz4Var.setStatus(boost);
            rz4Var.setAvatarPadding(5);
            return;
        }
        if (i3 == 6) {
            fpb fpbVar = (fpb) ub9Var.a;
            fpbVar.setText(((ko0) this.d.d0.get(i)).c);
            fpbVar.setTextColor(xrb.p1(0.875f, -1));
            return;
        }
        if (i3 == 9) {
            rl6 rl6Var = (rl6) ub9Var.a;
            lo0 lo0Var3 = this.d;
            if (lo0Var3.e0 == 0) {
                rl6Var.b(R.drawable.arrow_more, 5, xd6.G(lo0Var3.a0, "BoostingShowMoreBoosts", new Object[0]), false);
                return;
            } else {
                rl6Var.b(R.drawable.arrow_more, 5, xd6.G(lo0Var3.c0, "BoostingShowMoreGifts", new Object[0]), false);
                return;
            }
        }
        if (i3 == 3) {
            ((p76) ub9Var.a).setLink(((ko0) this.d.d0.get(i)).c);
            return;
        }
        if (i3 == 11) {
            TL_stories.PrepaidGiveaway prepaidGiveaway = ((ko0) this.d.d0.get(i)).e;
            uz4 uz4Var = (uz4) ub9Var.a;
            if (prepaidGiveaway instanceof TL_stories.TL_prepaidGiveaway) {
                uz4Var.d(prepaidGiveaway, xd6.G(prepaidGiveaway.quantity, "BoostingTelegramPremiumCountPlural", new Object[0]), xd6.G(prepaidGiveaway.quantity, "BoostingSubscriptionsCountPlural", xd6.G(((TL_stories.TL_prepaidGiveaway) prepaidGiveaway).months, "PrepaidGiveawayMonths", new Object[0])), !r12.f);
            } else if (prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway) {
                TL_stories.TL_prepaidStarsGiveaway tL_prepaidStarsGiveaway = (TL_stories.TL_prepaidStarsGiveaway) prepaidGiveaway;
                uz4Var.d(prepaidGiveaway, xd6.H(',', "BoostingStarsCountPlural", (int) tL_prepaidStarsGiveaway.stars), xd6.G(tL_prepaidStarsGiveaway.quantity, "AmongWinners", new Object[0]), !r12.f);
            }
            uz4Var.setImage(prepaidGiveaway);
            uz4Var.setAvatarPadding(5);
            return;
        }
        if (i3 == 13) {
            if (this.d.W.getTag() == null || ((Integer) this.d.W.getTag()).intValue() != Objects.hash(Integer.valueOf(this.d.p0), Integer.valueOf(this.d.o0))) {
                lo0 lo0Var4 = this.d;
                lo0Var4.W.setTag(Integer.valueOf(Objects.hash(Integer.valueOf(lo0Var4.p0), Integer.valueOf(this.d.o0))));
                this.d.W.f();
                lo0 lo0Var5 = this.d;
                lo0Var5.W.a(0, xd6.G(lo0Var5.p0, "BoostingBoostsCount", new Object[0]), null);
                if (ef7.s1(this.d.T).l4.X1.f && (i2 = (lo0Var = this.d).o0) > 0 && i2 != lo0Var.p0) {
                    lo0Var.W.a(1, xd6.G(i2, "BoostingGiftsCount", new Object[0]), null);
                }
                lo0 lo0Var6 = this.d;
                lo0Var6.W.setInitialTabId(lo0Var6.e0);
                this.d.W.c();
            }
        }
    }

    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        ViewGroup k5bVar;
        View view;
        trb trbVar;
        trb trbVar2;
        byte b = 0;
        lo0 lo0Var = this.d;
        switch (i) {
            case 0:
                k5bVar = new k5b(lo0Var.getParentActivity(), 2);
                view = k5bVar;
                return uv6.h(view, view, -1, -2);
            case 1:
            case 16:
                sk1 sk1Var = new sk1(lo0Var.getParentActivity(), null);
                sk1Var.setPadding(sk1Var.getPaddingLeft(), hl.M(16.0f), sk1Var.getRight(), hl.M(16.0f));
                view = sk1Var;
                return uv6.h(view, view, -1, -2);
            case 2:
                view = new kga(viewGroup.getContext(), 0, 0);
                return uv6.h(view, view, -1, -2);
            case 3:
                p76 p76Var = new p76(lo0Var.getParentActivity(), lo0Var, null, false, false);
                p76Var.d.setVisibility(8);
                p76Var.a.setGravity(17);
                p76Var.h.setVisibility(8);
                p76Var.w.setVisibility(8);
                p76Var.setPadding(hl.M(11.0f), 0, hl.M(11.0f), hl.M(24.0f));
                view = p76Var;
                return uv6.h(view, view, -1, -2);
            case 4:
            default:
                p4d.b();
                return null;
            case 5:
                view = new rz4(lo0Var.getParentActivity());
                return uv6.h(view, view, -1, -2);
            case 6:
                Context context = viewGroup.getContext();
                trbVar = ((e) lo0Var).resourceProvider;
                view = new fpb(20, trbVar, context);
                return uv6.h(view, view, -1, -2);
            case 7:
                view = new bl4(lo0Var.getParentActivity(), 8, (byte) 0);
                return uv6.h(view, view, -1, -2);
            case 8:
                k5bVar = new b6(lo0Var.getParentActivity(), (byte) 2);
                TextView textView = new TextView(lo0Var.getParentActivity());
                se4.v(14.0f, gd2.V(lo0Var.j0) ? 2131747957 : 2131747958, 1, textView, null);
                vsb.X(textView, xrb.y6, null);
                textView.setGravity(17);
                k5bVar.addView(textView, rwe.d(-1, -2.0f, 0, 0.0f, 16.0f, 0.0f, 0.0f));
                view = k5bVar;
                return uv6.h(view, view, -1, -2);
            case 9:
                do0 do0Var = new do0(lo0Var.getParentActivity(), b);
                do0Var.a(xrb.v6, xrb.u6);
                view = do0Var;
                return uv6.h(view, view, -1, -2);
            case 10:
                pob pobVar = new pob(lo0Var.getParentActivity());
                pobVar.o(R.drawable.msg_gift_premium, xd6.a0(null, null, 2131753497, new Object[0]), false);
                pobVar.s = 64;
                int i2 = xrb.q6;
                pobVar.g(i2, i2);
                view = pobVar;
                return uv6.h(view, view, -1, -2);
            case 11:
                view = new uz4(lo0Var.getParentActivity());
                return uv6.h(view, view, -1, -2);
            case 12:
                sk1 sk1Var2 = new sk1(lo0Var.getParentActivity(), null);
                sk1Var2.setPadding(sk1Var2.getPaddingLeft(), hl.M(16.0f), sk1Var2.getRight(), hl.M(8.0f));
                view = sk1Var2;
                return uv6.h(view, view, -1, -2);
            case 13:
                Activity parentActivity = lo0Var.getParentActivity();
                trbVar2 = ((e) lo0Var).resourceProvider;
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = new ScrollSlidingTextTabStrip(parentActivity, trbVar2);
                lo0Var.W = scrollSlidingTextTabStrip;
                int i3 = xrb.wi;
                int i4 = xrb.vi;
                scrollSlidingTextTabStrip.M = i3;
                scrollSlidingTextTabStrip.N = i4;
                scrollSlidingTextTabStrip.updateColors();
                st stVar = new st(this, lo0Var.getParentActivity());
                lo0Var.W.setDelegate(new pdd((Object) this, (byte) 12));
                stVar.addView(lo0Var.W, rwe.c(48.0f, -2));
                view = stVar;
                return uv6.h(view, view, -1, -2);
            case 14:
                view = lo0Var.n0(lo0Var.getParentActivity());
                return uv6.h(view, view, -1, -2);
            case 15:
                tb tbVar = new tb((byte) 1, lo0Var.getParentActivity(), this);
                tbVar.setTag(-33024);
                view = tbVar;
                return uv6.h(view, view, -1, -2);
        }
    }
}
