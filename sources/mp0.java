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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class mp0 extends oa {
    public final /* synthetic */ tp0 d;

    public mp0(tp0 tp0Var) {
        this.d = tp0Var;
    }

    @Override // gf9
    public final boolean D(ig9 ig9Var) {
        return ((sp0) this.d.d0.get(ig9Var.b())).b;
    }

    @Override // mf9
    public final int b() {
        return this.d.d0.size();
    }

    @Override // mf9
    public final int d(int i) {
        return ((sp0) this.d.d0.get(i)).a;
    }

    @Override // mf9
    public final void t(ig9 ig9Var, int i) {
        tp0 tp0Var;
        int i2;
        int i3 = ig9Var.f;
        if (i3 == 4 || i3 == 14 || i3 == 15) {
            return;
        }
        if (i3 == 1 || i3 == 12 || i3 == 16) {
            cm1 cm1Var = (cm1) ig9Var.a;
            cm1Var.setTitle(((sp0) this.d.d0.get(i)).c);
            cm1Var.c(false);
            if (ig9Var.f == 12) {
                cm1Var.setPadding(bm.M(3.0f), cm1Var.getPaddingTop(), cm1Var.getPaddingRight(), cm1Var.getPaddingBottom());
                return;
            }
            return;
        }
        if (i3 == 0) {
            bab babVar = (bab) ig9Var.a;
            babVar.a(Integer.toString(this.d.U.level), 0, null, kh6.M0(2131753145, null));
            tp0 tp0Var2 = this.d;
            TL_stats.TL_statsPercentValue tL_statsPercentValue = tp0Var2.U.premium_audience;
            if (tL_statsPercentValue != null) {
                double d = tL_statsPercentValue.total;
                if (d != 0.0d) {
                    babVar.a("≈" + ((int) this.d.U.premium_audience.part), 1, String.format(Locale.US, "%.1f", Float.valueOf((((float) tL_statsPercentValue.part) / ((float) d)) * 100.0f)).concat("%"), kh6.M0(we2.V(this.d.j0) ? 2131746597 : 2131746707, null));
                    babVar.a(String.valueOf(this.d.U.boosts), 2, null, kh6.M0(2131753148, null));
                    TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.d.U;
                    babVar.a(String.valueOf(Math.max(0, tL_premium_boostsStatus.next_level_boosts - tL_premium_boostsStatus.boosts)), 3, null, kh6.M0(2131753143, null));
                    babVar.setPadding(bm.M(23.0f), babVar.getPaddingTop(), bm.M(23.0f), babVar.getPaddingBottom());
                    return;
                }
            }
            babVar.a("~0", 1, "0%", kh6.M0(we2.V(tp0Var2.j0) ? 2131746597 : 2131746707, null));
            babVar.a(String.valueOf(this.d.U.boosts), 2, null, kh6.M0(2131753148, null));
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = this.d.U;
            babVar.a(String.valueOf(Math.max(0, tL_premium_boostsStatus2.next_level_boosts - tL_premium_boostsStatus2.boosts)), 3, null, kh6.M0(2131753143, null));
            babVar.setPadding(bm.M(23.0f), babVar.getPaddingTop(), bm.M(23.0f), babVar.getPaddingBottom());
            return;
        }
        if (i3 == 5) {
            TL_stories.Boost boost = ((sp0) this.d.d0.get(i)).d;
            TLRPC.User X1 = xi7.s1(this.d.T).X1(Long.valueOf(boost.user_id));
            b35 b35Var = (b35) ig9Var.a;
            int i4 = boost.multiplier;
            long j = boost.expires;
            b35Var.d(X1, sx2.p(X1), i4 > 1 ? kh6.a0("BoostsExpireOn", null, 2131753147, kh6.r(j, false)) : kh6.a0("BoostExpireOn", null, 2131753647, kh6.r(j, false)), !((sp0) this.d.d0.get(i)).f);
            b35Var.setStatus(boost);
            b35Var.setAvatarPadding(5);
            return;
        }
        if (i3 == 6) {
            wtb wtbVar = (wtb) ig9Var.a;
            wtbVar.setText(((sp0) this.d.d0.get(i)).c);
            wtbVar.setTextColor(nwb.r1(0.875f, -1));
            return;
        }
        if (i3 == 9) {
            gp6 gp6Var = (gp6) ig9Var.a;
            tp0 tp0Var3 = this.d;
            if (tp0Var3.e0 == 0) {
                gp6Var.b(R.drawable.arrow_more, 5, kh6.G(tp0Var3.a0, "BoostingShowMoreBoosts", new Object[0]), false);
                return;
            } else {
                gp6Var.b(R.drawable.arrow_more, 5, kh6.G(tp0Var3.c0, "BoostingShowMoreGifts", new Object[0]), false);
                return;
            }
        }
        if (i3 == 3) {
            ((cb6) ig9Var.a).setLink(((sp0) this.d.d0.get(i)).c);
            return;
        }
        if (i3 == 11) {
            TL_stories.PrepaidGiveaway prepaidGiveaway = ((sp0) this.d.d0.get(i)).e;
            f35 f35Var = (f35) ig9Var.a;
            if (prepaidGiveaway instanceof TL_stories.TL_prepaidGiveaway) {
                f35Var.d(prepaidGiveaway, kh6.G(prepaidGiveaway.quantity, "BoostingTelegramPremiumCountPlural", new Object[0]), kh6.G(prepaidGiveaway.quantity, "BoostingSubscriptionsCountPlural", kh6.G(((TL_stories.TL_prepaidGiveaway) prepaidGiveaway).months, "PrepaidGiveawayMonths", new Object[0])), !r12.f);
            } else if (prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway) {
                TL_stories.TL_prepaidStarsGiveaway tL_prepaidStarsGiveaway = (TL_stories.TL_prepaidStarsGiveaway) prepaidGiveaway;
                f35Var.d(prepaidGiveaway, kh6.H(',', "BoostingStarsCountPlural", (int) tL_prepaidStarsGiveaway.stars), kh6.G(tL_prepaidStarsGiveaway.quantity, "AmongWinners", new Object[0]), !r12.f);
            }
            f35Var.setImage(prepaidGiveaway);
            f35Var.setAvatarPadding(5);
            return;
        }
        if (i3 == 13) {
            if (this.d.W.getTag() == null || ((Integer) this.d.W.getTag()).intValue() != Objects.hash(Integer.valueOf(this.d.p0), Integer.valueOf(this.d.o0))) {
                tp0 tp0Var4 = this.d;
                tp0Var4.W.setTag(Integer.valueOf(Objects.hash(Integer.valueOf(tp0Var4.p0), Integer.valueOf(this.d.o0))));
                this.d.W.f();
                tp0 tp0Var5 = this.d;
                tp0Var5.W.a(0, kh6.G(tp0Var5.p0, "BoostingBoostsCount", new Object[0]), null);
                if (xi7.s1(this.d.T).n4.Z1.f && (i2 = (tp0Var = this.d).o0) > 0 && i2 != tp0Var.p0) {
                    tp0Var.W.a(1, kh6.G(i2, "BoostingGiftsCount", new Object[0]), null);
                }
                tp0 tp0Var6 = this.d;
                tp0Var6.W.setInitialTabId(tp0Var6.e0);
                this.d.W.c();
            }
        }
    }

    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        ViewGroup babVar;
        View view;
        iwb iwbVar;
        iwb iwbVar2;
        iwb iwbVar3 = null;
        byte b = 0;
        tp0 tp0Var = this.d;
        switch (i) {
            case 0:
                babVar = new bab(tp0Var.getParentActivity(), 2);
                view = babVar;
                return j07.h(view, view, -1, -2);
            case 1:
            case 16:
                cm1 cm1Var = new cm1(tp0Var.getParentActivity(), null);
                cm1Var.setPadding(cm1Var.getPaddingLeft(), bm.M(16.0f), cm1Var.getRight(), bm.M(16.0f));
                view = cm1Var;
                return j07.h(view, view, -1, -2);
            case 2:
                view = new ska(viewGroup.getContext(), 0, 0);
                return j07.h(view, view, -1, -2);
            case 3:
                cb6 cb6Var = new cb6(tp0Var.getParentActivity(), tp0Var, null, false, false);
                cb6Var.d.setVisibility(8);
                cb6Var.a.setGravity(17);
                cb6Var.h.setVisibility(8);
                cb6Var.w.setVisibility(8);
                cb6Var.setPadding(bm.M(11.0f), 0, bm.M(11.0f), bm.M(24.0f));
                view = cb6Var;
                return j07.h(view, view, -1, -2);
            case 4:
            default:
                c9d.b();
                return null;
            case 5:
                view = new b35(tp0Var.getParentActivity());
                return j07.h(view, view, -1, -2);
            case 6:
                Context context = viewGroup.getContext();
                iwbVar = ((e) tp0Var).resourceProvider;
                view = new wtb(20, iwbVar, context);
                return j07.h(view, view, -1, -2);
            case 7:
                view = new in4(tp0Var.getParentActivity(), 8, (byte) 0);
                return j07.h(view, view, -1, -2);
            case 8:
                babVar = new b6(tp0Var.getParentActivity(), (byte) 2);
                TextView textView = new TextView(tp0Var.getParentActivity());
                bh4.u(14.0f, we2.V(tp0Var.j0) ? 2131747904 : 2131747905, 1, textView, null);
                lxb.X(textView, nwb.y6, null);
                textView.setGravity(17);
                babVar.addView(textView, k1f.d(-1, -2.0f, 0, 0.0f, 16.0f, 0.0f, 0.0f));
                view = babVar;
                return j07.h(view, view, -1, -2);
            case 9:
                lp0 lp0Var = new lp0(tp0Var.getParentActivity(), iwbVar3, b);
                lp0Var.a(nwb.v6, nwb.u6);
                view = lp0Var;
                return j07.h(view, view, -1, -2);
            case 10:
                gtb gtbVar = new gtb(tp0Var.getParentActivity());
                gtbVar.o(R.drawable.msg_gift_premium, kh6.a0(null, null, 2131753498, new Object[0]), false);
                gtbVar.s = 64;
                int i2 = nwb.q6;
                gtbVar.g(i2, i2);
                view = gtbVar;
                return j07.h(view, view, -1, -2);
            case 11:
                view = new f35(tp0Var.getParentActivity());
                return j07.h(view, view, -1, -2);
            case 12:
                cm1 cm1Var2 = new cm1(tp0Var.getParentActivity(), null);
                cm1Var2.setPadding(cm1Var2.getPaddingLeft(), bm.M(16.0f), cm1Var2.getRight(), bm.M(8.0f));
                view = cm1Var2;
                return j07.h(view, view, -1, -2);
            case 13:
                Activity parentActivity = tp0Var.getParentActivity();
                iwbVar2 = ((e) tp0Var).resourceProvider;
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = new ScrollSlidingTextTabStrip(parentActivity, iwbVar2);
                tp0Var.W = scrollSlidingTextTabStrip;
                int i3 = nwb.ui;
                int i4 = nwb.ti;
                scrollSlidingTextTabStrip.M = i3;
                scrollSlidingTextTabStrip.N = i4;
                scrollSlidingTextTabStrip.updateColors();
                pu puVar = new pu(this, tp0Var.getParentActivity());
                tp0Var.W.setDelegate(new oo6(this));
                puVar.addView(tp0Var.W, k1f.c(48.0f, -2));
                view = puVar;
                return j07.h(view, view, -1, -2);
            case 14:
                view = tp0Var.o0(tp0Var.getParentActivity());
                return j07.h(view, view, -1, -2);
            case 15:
                wb wbVar = new wb((byte) 1, tp0Var.getParentActivity(), this);
                wbVar.setTag(-33024);
                view = wbVar;
                return j07.h(view, view, -1, -2);
        }
    }
}
