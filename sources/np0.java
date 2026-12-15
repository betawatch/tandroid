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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class np0 extends oa {
    public final /* synthetic */ up0 d;

    public np0(up0 up0Var) {
        this.d = up0Var;
    }

    @Override // cg9
    public final boolean D(eh9 eh9Var) {
        return ((tp0) this.d.d0.get(eh9Var.b())).b;
    }

    @Override // ig9
    public final int b() {
        return this.d.d0.size();
    }

    @Override // ig9
    public final int d(int i) {
        return ((tp0) this.d.d0.get(i)).a;
    }

    @Override // ig9
    public final void t(eh9 eh9Var, int i) {
        up0 up0Var;
        int i2;
        int i3 = eh9Var.f;
        if (i3 == 4 || i3 == 14 || i3 == 15) {
            return;
        }
        if (i3 == 1 || i3 == 12 || i3 == 16) {
            cm1 cm1Var = (cm1) eh9Var.a;
            cm1Var.setTitle(((tp0) this.d.d0.get(i)).c);
            cm1Var.c(false);
            if (eh9Var.f == 12) {
                cm1Var.setPadding(bm.M(3.0f), cm1Var.getPaddingTop(), cm1Var.getPaddingRight(), cm1Var.getPaddingBottom());
                return;
            }
            return;
        }
        if (i3 == 0) {
            mbb mbbVar = (mbb) eh9Var.a;
            mbbVar.a(Integer.toString(this.d.U.level), 0, null, hi6.M0(2131753146, null));
            up0 up0Var2 = this.d;
            TL_stats.TL_statsPercentValue tL_statsPercentValue = up0Var2.U.premium_audience;
            if (tL_statsPercentValue != null) {
                double d = tL_statsPercentValue.total;
                if (d != 0.0d) {
                    mbbVar.a("≈" + ((int) this.d.U.premium_audience.part), 1, String.format(Locale.US, "%.1f", Float.valueOf((((float) tL_statsPercentValue.part) / ((float) d)) * 100.0f)).concat("%"), hi6.M0(bf2.V(this.d.j0) ? 2131746573 : 2131746683, null));
                    mbbVar.a(String.valueOf(this.d.U.boosts), 2, null, hi6.M0(2131753149, null));
                    TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.d.U;
                    mbbVar.a(String.valueOf(Math.max(0, tL_premium_boostsStatus.next_level_boosts - tL_premium_boostsStatus.boosts)), 3, null, hi6.M0(2131753144, null));
                    mbbVar.setPadding(bm.M(23.0f), mbbVar.getPaddingTop(), bm.M(23.0f), mbbVar.getPaddingBottom());
                    return;
                }
            }
            mbbVar.a("~0", 1, "0%", hi6.M0(bf2.V(up0Var2.j0) ? 2131746573 : 2131746683, null));
            mbbVar.a(String.valueOf(this.d.U.boosts), 2, null, hi6.M0(2131753149, null));
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = this.d.U;
            mbbVar.a(String.valueOf(Math.max(0, tL_premium_boostsStatus2.next_level_boosts - tL_premium_boostsStatus2.boosts)), 3, null, hi6.M0(2131753144, null));
            mbbVar.setPadding(bm.M(23.0f), mbbVar.getPaddingTop(), bm.M(23.0f), mbbVar.getPaddingBottom());
            return;
        }
        if (i3 == 5) {
            TL_stories.Boost boost = ((tp0) this.d.d0.get(i)).d;
            TLRPC.User X1 = lj7.s1(this.d.T).X1(Long.valueOf(boost.user_id));
            q35 q35Var = (q35) eh9Var.a;
            int i4 = boost.multiplier;
            long j = boost.expires;
            q35Var.d(X1, by2.p(X1), i4 > 1 ? hi6.a0("BoostsExpireOn", null, 2131753148, hi6.r(j, false)) : hi6.a0("BoostExpireOn", null, 2131753648, hi6.r(j, false)), !((tp0) this.d.d0.get(i)).f);
            q35Var.setStatus(boost);
            q35Var.setAvatarPadding(5);
            return;
        }
        if (i3 == 6) {
            mvb mvbVar = (mvb) eh9Var.a;
            mvbVar.setText(((tp0) this.d.d0.get(i)).c);
            mvbVar.setTextColor(cyb.p1(0.875f, -1));
            return;
        }
        if (i3 == 9) {
            bq6 bq6Var = (bq6) eh9Var.a;
            up0 up0Var3 = this.d;
            if (up0Var3.e0 == 0) {
                bq6Var.b(R.drawable.arrow_more, 5, hi6.G(up0Var3.a0, "BoostingShowMoreBoosts", new Object[0]), false);
                return;
            } else {
                bq6Var.b(R.drawable.arrow_more, 5, hi6.G(up0Var3.c0, "BoostingShowMoreGifts", new Object[0]), false);
                return;
            }
        }
        if (i3 == 3) {
            ((zb6) eh9Var.a).setLink(((tp0) this.d.d0.get(i)).c);
            return;
        }
        if (i3 == 11) {
            TL_stories.PrepaidGiveaway prepaidGiveaway = ((tp0) this.d.d0.get(i)).e;
            t35 t35Var = (t35) eh9Var.a;
            if (prepaidGiveaway instanceof TL_stories.TL_prepaidGiveaway) {
                t35Var.d(prepaidGiveaway, hi6.G(prepaidGiveaway.quantity, "BoostingTelegramPremiumCountPlural", new Object[0]), hi6.G(prepaidGiveaway.quantity, "BoostingSubscriptionsCountPlural", hi6.G(((TL_stories.TL_prepaidGiveaway) prepaidGiveaway).months, "PrepaidGiveawayMonths", new Object[0])), !r12.f);
            } else if (prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway) {
                TL_stories.TL_prepaidStarsGiveaway tL_prepaidStarsGiveaway = (TL_stories.TL_prepaidStarsGiveaway) prepaidGiveaway;
                t35Var.d(prepaidGiveaway, hi6.H(',', "BoostingStarsCountPlural", (int) tL_prepaidStarsGiveaway.stars), hi6.G(tL_prepaidStarsGiveaway.quantity, "AmongWinners", new Object[0]), !r12.f);
            }
            t35Var.setImage(prepaidGiveaway);
            t35Var.setAvatarPadding(5);
            return;
        }
        if (i3 == 13) {
            if (this.d.W.getTag() == null || ((Integer) this.d.W.getTag()).intValue() != Objects.hash(Integer.valueOf(this.d.p0), Integer.valueOf(this.d.o0))) {
                up0 up0Var4 = this.d;
                up0Var4.W.setTag(Integer.valueOf(Objects.hash(Integer.valueOf(up0Var4.p0), Integer.valueOf(this.d.o0))));
                this.d.W.g();
                up0 up0Var5 = this.d;
                up0Var5.W.a(0, hi6.G(up0Var5.p0, "BoostingBoostsCount", new Object[0]), null);
                if (lj7.s1(this.d.T).n4.X1.f && (i2 = (up0Var = this.d).o0) > 0 && i2 != up0Var.p0) {
                    up0Var.W.a(1, hi6.G(i2, "BoostingGiftsCount", new Object[0]), null);
                }
                up0 up0Var6 = this.d;
                up0Var6.W.setInitialTabId(up0Var6.e0);
                this.d.W.c();
            }
        }
    }

    @Override // ig9
    public final eh9 x(ViewGroup viewGroup, int i) {
        ViewGroup mbbVar;
        View view;
        yxb yxbVar;
        yxb yxbVar2;
        yxb yxbVar3 = null;
        byte b = 0;
        up0 up0Var = this.d;
        switch (i) {
            case 0:
                mbbVar = new mbb(up0Var.getParentActivity(), 2);
                view = mbbVar;
                return d37.h(view, view, -1, -2);
            case 1:
            case 16:
                cm1 cm1Var = new cm1(up0Var.getParentActivity(), null);
                cm1Var.setPadding(cm1Var.getPaddingLeft(), bm.M(16.0f), cm1Var.getRight(), bm.M(16.0f));
                view = cm1Var;
                return d37.h(view, view, -1, -2);
            case 2:
                view = new zla(viewGroup.getContext(), 0, 0);
                return d37.h(view, view, -1, -2);
            case 3:
                zb6 zb6Var = new zb6(up0Var.getParentActivity(), up0Var, null, false, false);
                zb6Var.d.setVisibility(8);
                zb6Var.a.setGravity(17);
                zb6Var.h.setVisibility(8);
                zb6Var.w.setVisibility(8);
                zb6Var.setPadding(bm.M(11.0f), 0, bm.M(11.0f), bm.M(24.0f));
                view = zb6Var;
                return d37.h(view, view, -1, -2);
            case 4:
            default:
                xad.b();
                return null;
            case 5:
                view = new q35(up0Var.getParentActivity());
                return d37.h(view, view, -1, -2);
            case 6:
                Context context = viewGroup.getContext();
                yxbVar = ((e) up0Var).resourceProvider;
                view = new mvb(20, yxbVar, context);
                return d37.h(view, view, -1, -2);
            case 7:
                view = new xn4(up0Var.getParentActivity(), 8, (byte) 0);
                return d37.h(view, view, -1, -2);
            case 8:
                mbbVar = new b6(up0Var.getParentActivity(), (byte) 2);
                TextView textView = new TextView(up0Var.getParentActivity());
                io4.u(14.0f, bf2.V(up0Var.j0) ? 2131747880 : 2131747881, 1, textView, null);
                ezb.X(textView, cyb.s6, null);
                textView.setGravity(17);
                mbbVar.addView(textView, h3f.d(-1, -2.0f, 0, 0.0f, 16.0f, 0.0f, 0.0f));
                view = mbbVar;
                return d37.h(view, view, -1, -2);
            case 9:
                mp0 mp0Var = new mp0(up0Var.getParentActivity(), yxbVar3, b);
                mp0Var.a(cyb.p6, cyb.o6);
                view = mp0Var;
                return d37.h(view, view, -1, -2);
            case 10:
                wub wubVar = new wub(up0Var.getParentActivity());
                wubVar.o(R.drawable.msg_gift_premium, hi6.a0(null, null, 2131753499, new Object[0]), false);
                wubVar.s = 64;
                int i2 = cyb.k6;
                wubVar.g(i2, i2);
                view = wubVar;
                return d37.h(view, view, -1, -2);
            case 11:
                view = new t35(up0Var.getParentActivity());
                return d37.h(view, view, -1, -2);
            case 12:
                cm1 cm1Var2 = new cm1(up0Var.getParentActivity(), null);
                cm1Var2.setPadding(cm1Var2.getPaddingLeft(), bm.M(16.0f), cm1Var2.getRight(), bm.M(8.0f));
                view = cm1Var2;
                return d37.h(view, view, -1, -2);
            case 13:
                Activity parentActivity = up0Var.getParentActivity();
                yxbVar2 = ((e) up0Var).resourceProvider;
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = new ScrollSlidingTextTabStrip(parentActivity, yxbVar2);
                up0Var.W = scrollSlidingTextTabStrip;
                int i3 = cyb.oi;
                int i4 = cyb.ni;
                scrollSlidingTextTabStrip.M = i3;
                scrollSlidingTextTabStrip.N = i4;
                scrollSlidingTextTabStrip.updateColors();
                up0Var.W.setCompactPills(true);
                m7a m7aVar = new m7a(this, up0Var.getParentActivity());
                up0Var.W.setDelegate(new akd(this));
                m7aVar.addView(up0Var.W, h3f.c(48.0f, -2));
                view = m7aVar;
                return d37.h(view, view, -1, -2);
            case 14:
                view = up0Var.p0(up0Var.getParentActivity());
                return d37.h(view, view, -1, -2);
            case 15:
                wb wbVar = new wb((byte) 1, up0Var.getParentActivity(), this);
                wbVar.setTag(-33024);
                view = wbVar;
                return d37.h(view, view, -1, -2);
        }
    }
}
