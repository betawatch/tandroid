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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class bp0 extends la {
    public final /* synthetic */ ip0 d;

    public bp0(ip0 ip0Var) {
        this.d = ip0Var;
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        return ((hp0) this.d.d0.get(pd9Var.b())).b;
    }

    @Override // sc9
    public final int b() {
        return this.d.d0.size();
    }

    @Override // sc9
    public final int d(int i) {
        return ((hp0) this.d.d0.get(i)).a;
    }

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        ip0 ip0Var;
        int i2;
        int i3 = pd9Var.f;
        if (i3 == 4 || i3 == 14 || i3 == 15) {
            return;
        }
        if (i3 == 1 || i3 == 12 || i3 == 16) {
            rl1 rl1Var = (rl1) pd9Var.a;
            rl1Var.setTitle(((hp0) this.d.d0.get(i)).c);
            rl1Var.c(false);
            if (pd9Var.f == 12) {
                rl1Var.setPadding(ol.M(3.0f), rl1Var.getPaddingTop(), rl1Var.getPaddingRight(), rl1Var.getPaddingBottom());
                return;
            }
            return;
        }
        if (i3 == 0) {
            j7b j7bVar = (j7b) pd9Var.a;
            j7bVar.a(Integer.toString(this.d.U.level), 0, null, pf6.M0(2131753144, null));
            ip0 ip0Var2 = this.d;
            TL_stats.TL_statsPercentValue tL_statsPercentValue = ip0Var2.U.premium_audience;
            if (tL_statsPercentValue != null) {
                double d = tL_statsPercentValue.total;
                if (d != 0.0d) {
                    j7bVar.a("≈" + ((int) this.d.U.premium_audience.part), 1, String.format(Locale.US, "%.1f", Float.valueOf((((float) tL_statsPercentValue.part) / ((float) d)) * 100.0f)).concat("%"), pf6.M0(ne2.V(this.d.j0) ? 2131746645 : 2131746755, null));
                    j7bVar.a(String.valueOf(this.d.U.boosts), 2, null, pf6.M0(2131753147, null));
                    TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.d.U;
                    j7bVar.a(String.valueOf(Math.max(0, tL_premium_boostsStatus.next_level_boosts - tL_premium_boostsStatus.boosts)), 3, null, pf6.M0(2131753142, null));
                    j7bVar.setPadding(ol.M(23.0f), j7bVar.getPaddingTop(), ol.M(23.0f), j7bVar.getPaddingBottom());
                    return;
                }
            }
            j7bVar.a("~0", 1, "0%", pf6.M0(ne2.V(ip0Var2.j0) ? 2131746645 : 2131746755, null));
            j7bVar.a(String.valueOf(this.d.U.boosts), 2, null, pf6.M0(2131753147, null));
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = this.d.U;
            j7bVar.a(String.valueOf(Math.max(0, tL_premium_boostsStatus2.next_level_boosts - tL_premium_boostsStatus2.boosts)), 3, null, pf6.M0(2131753142, null));
            j7bVar.setPadding(ol.M(23.0f), j7bVar.getPaddingTop(), ol.M(23.0f), j7bVar.getPaddingBottom());
            return;
        }
        if (i3 == 5) {
            TL_stories.Boost boost = ((hp0) this.d.d0.get(i)).d;
            TLRPC.User X1 = zg7.s1(this.d.T).X1(Long.valueOf(boost.user_id));
            i15 i15Var = (i15) pd9Var.a;
            int i4 = boost.multiplier;
            long j = boost.expires;
            i15Var.d(X1, ix2.p(X1), i4 > 1 ? pf6.a0("BoostsExpireOn", null, 2131753146, pf6.r(j, false)) : pf6.a0("BoostExpireOn", null, 2131753646, pf6.r(j, false)), !((hp0) this.d.d0.get(i)).f);
            i15Var.setStatus(boost);
            i15Var.setAvatarPadding(5);
            return;
        }
        if (i3 == 6) {
            grb grbVar = (grb) pd9Var.a;
            grbVar.setText(((hp0) this.d.d0.get(i)).c);
            grbVar.setTextColor(xtb.p1(0.875f, -1));
            return;
        }
        if (i3 == 9) {
            in6 in6Var = (in6) pd9Var.a;
            ip0 ip0Var3 = this.d;
            if (ip0Var3.e0 == 0) {
                in6Var.b(R.drawable.arrow_more, 5, pf6.G(ip0Var3.a0, "BoostingShowMoreBoosts", new Object[0]), false);
                return;
            } else {
                in6Var.b(R.drawable.arrow_more, 5, pf6.G(ip0Var3.c0, "BoostingShowMoreGifts", new Object[0]), false);
                return;
            }
        }
        if (i3 == 3) {
            ((g96) pd9Var.a).setLink(((hp0) this.d.d0.get(i)).c);
            return;
        }
        if (i3 == 11) {
            TL_stories.PrepaidGiveaway prepaidGiveaway = ((hp0) this.d.d0.get(i)).e;
            l15 l15Var = (l15) pd9Var.a;
            if (prepaidGiveaway instanceof TL_stories.TL_prepaidGiveaway) {
                l15Var.d(prepaidGiveaway, pf6.G(prepaidGiveaway.quantity, "BoostingTelegramPremiumCountPlural", new Object[0]), pf6.G(prepaidGiveaway.quantity, "BoostingSubscriptionsCountPlural", pf6.G(((TL_stories.TL_prepaidGiveaway) prepaidGiveaway).months, "PrepaidGiveawayMonths", new Object[0])), !r12.f);
            } else if (prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway) {
                TL_stories.TL_prepaidStarsGiveaway tL_prepaidStarsGiveaway = (TL_stories.TL_prepaidStarsGiveaway) prepaidGiveaway;
                l15Var.d(prepaidGiveaway, pf6.H(',', "BoostingStarsCountPlural", (int) tL_prepaidStarsGiveaway.stars), pf6.G(tL_prepaidStarsGiveaway.quantity, "AmongWinners", new Object[0]), !r12.f);
            }
            l15Var.setImage(prepaidGiveaway);
            l15Var.setAvatarPadding(5);
            return;
        }
        if (i3 == 13) {
            if (this.d.W.getTag() == null || ((Integer) this.d.W.getTag()).intValue() != Objects.hash(Integer.valueOf(this.d.p0), Integer.valueOf(this.d.o0))) {
                ip0 ip0Var4 = this.d;
                ip0Var4.W.setTag(Integer.valueOf(Objects.hash(Integer.valueOf(ip0Var4.p0), Integer.valueOf(this.d.o0))));
                this.d.W.f();
                ip0 ip0Var5 = this.d;
                ip0Var5.W.a(0, pf6.G(ip0Var5.p0, "BoostingBoostsCount", new Object[0]), null);
                if (zg7.s1(this.d.T).l4.X1.f && (i2 = (ip0Var = this.d).o0) > 0 && i2 != ip0Var.p0) {
                    ip0Var.W.a(1, pf6.G(i2, "BoostingGiftsCount", new Object[0]), null);
                }
                ip0 ip0Var6 = this.d;
                ip0Var6.W.setInitialTabId(ip0Var6.e0);
                this.d.W.c();
            }
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        ViewGroup j7bVar;
        View view;
        stb stbVar;
        stb stbVar2;
        byte b = 0;
        ip0 ip0Var = this.d;
        switch (i) {
            case 0:
                j7bVar = new j7b(ip0Var.getParentActivity(), 2);
                view = j7bVar;
                return ny6.h(view, view, -1, -2);
            case 1:
            case 16:
                rl1 rl1Var = new rl1(ip0Var.getParentActivity(), null);
                rl1Var.setPadding(rl1Var.getPaddingLeft(), ol.M(16.0f), rl1Var.getRight(), ol.M(16.0f));
                view = rl1Var;
                return ny6.h(view, view, -1, -2);
            case 2:
                view = new fia(viewGroup.getContext(), 0, 0);
                return ny6.h(view, view, -1, -2);
            case 3:
                g96 g96Var = new g96(ip0Var.getParentActivity(), ip0Var, null, false, false);
                g96Var.d.setVisibility(8);
                g96Var.a.setGravity(17);
                g96Var.h.setVisibility(8);
                g96Var.w.setVisibility(8);
                g96Var.setPadding(ol.M(11.0f), 0, ol.M(11.0f), ol.M(24.0f));
                view = g96Var;
                return ny6.h(view, view, -1, -2);
            case 4:
            default:
                h7d.b();
                return null;
            case 5:
                view = new i15(ip0Var.getParentActivity());
                return ny6.h(view, view, -1, -2);
            case 6:
                Context context = viewGroup.getContext();
                stbVar = ((e) ip0Var).resourceProvider;
                view = new grb(20, stbVar, context);
                return ny6.h(view, view, -1, -2);
            case 7:
                view = new tm4(ip0Var.getParentActivity(), 8, (byte) 0);
                return ny6.h(view, view, -1, -2);
            case 8:
                j7bVar = new b6(ip0Var.getParentActivity(), (byte) 2);
                TextView textView = new TextView(ip0Var.getParentActivity());
                jg4.u(14.0f, ne2.V(ip0Var.j0) ? 2131747952 : 2131747953, 1, textView, null);
                vub.X(textView, xtb.y6, null);
                textView.setGravity(17);
                j7bVar.addView(textView, tye.d(-1, -2.0f, 0, 0.0f, 16.0f, 0.0f, 0.0f));
                view = j7bVar;
                return ny6.h(view, view, -1, -2);
            case 9:
                ap0 ap0Var = new ap0(ip0Var.getParentActivity(), b);
                ap0Var.a(xtb.v6, xtb.u6);
                view = ap0Var;
                return ny6.h(view, view, -1, -2);
            case 10:
                qqb qqbVar = new qqb(ip0Var.getParentActivity());
                qqbVar.o(R.drawable.msg_gift_premium, pf6.a0(null, null, 2131753497, new Object[0]), false);
                qqbVar.s = 64;
                int i2 = xtb.q6;
                qqbVar.g(i2, i2);
                view = qqbVar;
                return ny6.h(view, view, -1, -2);
            case 11:
                view = new l15(ip0Var.getParentActivity());
                return ny6.h(view, view, -1, -2);
            case 12:
                rl1 rl1Var2 = new rl1(ip0Var.getParentActivity(), null);
                rl1Var2.setPadding(rl1Var2.getPaddingLeft(), ol.M(16.0f), rl1Var2.getRight(), ol.M(8.0f));
                view = rl1Var2;
                return ny6.h(view, view, -1, -2);
            case 13:
                Activity parentActivity = ip0Var.getParentActivity();
                stbVar2 = ((e) ip0Var).resourceProvider;
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = new ScrollSlidingTextTabStrip(parentActivity, stbVar2);
                ip0Var.W = scrollSlidingTextTabStrip;
                int i3 = xtb.wi;
                int i4 = xtb.vi;
                scrollSlidingTextTabStrip.M = i3;
                scrollSlidingTextTabStrip.N = i4;
                scrollSlidingTextTabStrip.updateColors();
                eu euVar = new eu(this, ip0Var.getParentActivity());
                ip0Var.W.setDelegate(new sfd(this));
                euVar.addView(ip0Var.W, tye.c(48.0f, -2));
                view = euVar;
                return ny6.h(view, view, -1, -2);
            case 14:
                view = ip0Var.o0(ip0Var.getParentActivity());
                return ny6.h(view, view, -1, -2);
            case 15:
                tb tbVar = new tb((byte) 1, ip0Var.getParentActivity(), this);
                tbVar.setTag(-33024);
                view = tbVar;
                return ny6.h(view, view, -1, -2);
        }
    }
}
