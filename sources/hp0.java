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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class hp0 extends na {
    public final /* synthetic */ op0 d;

    public hp0(op0 op0Var) {
        this.d = op0Var;
    }

    @Override // be9
    public final boolean D(ef9 ef9Var) {
        return ((np0) this.d.d0.get(ef9Var.b())).b;
    }

    @Override // ie9
    public final int b() {
        return this.d.d0.size();
    }

    @Override // ie9
    public final int d(int i) {
        return ((np0) this.d.d0.get(i)).a;
    }

    @Override // ie9
    public final void t(ef9 ef9Var, int i) {
        op0 op0Var;
        int i2;
        int i3 = ef9Var.f;
        if (i3 == 4 || i3 == 14 || i3 == 15) {
            return;
        }
        if (i3 == 1 || i3 == 12 || i3 == 16) {
            xl1 xl1Var = (xl1) ef9Var.a;
            xl1Var.setTitle(((np0) this.d.d0.get(i)).c);
            xl1Var.c(false);
            if (ef9Var.f == 12) {
                xl1Var.setPadding(ul.M(3.0f), xl1Var.getPaddingTop(), xl1Var.getPaddingRight(), xl1Var.getPaddingBottom());
                return;
            }
            return;
        }
        if (i3 == 0) {
            f9b f9bVar = (f9b) ef9Var.a;
            f9bVar.a(Integer.toString(this.d.U.level), 0, null, fg6.M0(2131753145, null));
            op0 op0Var2 = this.d;
            TL_stats.TL_statsPercentValue tL_statsPercentValue = op0Var2.U.premium_audience;
            if (tL_statsPercentValue != null) {
                double d = tL_statsPercentValue.total;
                if (d != 0.0d) {
                    f9bVar.a("≈" + ((int) this.d.U.premium_audience.part), 1, String.format(Locale.US, "%.1f", Float.valueOf((((float) tL_statsPercentValue.part) / ((float) d)) * 100.0f)).concat("%"), fg6.M0(se2.V(this.d.j0) ? 2131746606 : 2131746716, null));
                    f9bVar.a(String.valueOf(this.d.U.boosts), 2, null, fg6.M0(2131753148, null));
                    TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.d.U;
                    f9bVar.a(String.valueOf(Math.max(0, tL_premium_boostsStatus.next_level_boosts - tL_premium_boostsStatus.boosts)), 3, null, fg6.M0(2131753143, null));
                    f9bVar.setPadding(ul.M(23.0f), f9bVar.getPaddingTop(), ul.M(23.0f), f9bVar.getPaddingBottom());
                    return;
                }
            }
            f9bVar.a("~0", 1, "0%", fg6.M0(se2.V(op0Var2.j0) ? 2131746606 : 2131746716, null));
            f9bVar.a(String.valueOf(this.d.U.boosts), 2, null, fg6.M0(2131753148, null));
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = this.d.U;
            f9bVar.a(String.valueOf(Math.max(0, tL_premium_boostsStatus2.next_level_boosts - tL_premium_boostsStatus2.boosts)), 3, null, fg6.M0(2131753143, null));
            f9bVar.setPadding(ul.M(23.0f), f9bVar.getPaddingTop(), ul.M(23.0f), f9bVar.getPaddingBottom());
            return;
        }
        if (i3 == 5) {
            TL_stories.Boost boost = ((np0) this.d.d0.get(i)).d;
            TLRPC.User X1 = qh7.s1(this.d.T).X1(Long.valueOf(boost.user_id));
            x15 x15Var = (x15) ef9Var.a;
            int i4 = boost.multiplier;
            long j = boost.expires;
            x15Var.d(X1, nx2.p(X1), i4 > 1 ? fg6.a0("BoostsExpireOn", null, 2131753147, fg6.r(j, false)) : fg6.a0("BoostExpireOn", null, 2131753647, fg6.r(j, false)), !((np0) this.d.d0.get(i)).f);
            x15Var.setStatus(boost);
            x15Var.setAvatarPadding(5);
            return;
        }
        if (i3 == 6) {
            atb atbVar = (atb) ef9Var.a;
            atbVar.setText(((np0) this.d.d0.get(i)).c);
            atbVar.setTextColor(svb.r1(0.875f, -1));
            return;
        }
        if (i3 == 9) {
            zn6 zn6Var = (zn6) ef9Var.a;
            op0 op0Var3 = this.d;
            if (op0Var3.e0 == 0) {
                zn6Var.b(R.drawable.arrow_more, 5, fg6.G(op0Var3.a0, "BoostingShowMoreBoosts", new Object[0]), false);
                return;
            } else {
                zn6Var.b(R.drawable.arrow_more, 5, fg6.G(op0Var3.c0, "BoostingShowMoreGifts", new Object[0]), false);
                return;
            }
        }
        if (i3 == 3) {
            ((w96) ef9Var.a).setLink(((np0) this.d.d0.get(i)).c);
            return;
        }
        if (i3 == 11) {
            TL_stories.PrepaidGiveaway prepaidGiveaway = ((np0) this.d.d0.get(i)).e;
            a25 a25Var = (a25) ef9Var.a;
            if (prepaidGiveaway instanceof TL_stories.TL_prepaidGiveaway) {
                a25Var.d(prepaidGiveaway, fg6.G(prepaidGiveaway.quantity, "BoostingTelegramPremiumCountPlural", new Object[0]), fg6.G(prepaidGiveaway.quantity, "BoostingSubscriptionsCountPlural", fg6.G(((TL_stories.TL_prepaidGiveaway) prepaidGiveaway).months, "PrepaidGiveawayMonths", new Object[0])), !r12.f);
            } else if (prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway) {
                TL_stories.TL_prepaidStarsGiveaway tL_prepaidStarsGiveaway = (TL_stories.TL_prepaidStarsGiveaway) prepaidGiveaway;
                a25Var.d(prepaidGiveaway, fg6.H(',', "BoostingStarsCountPlural", (int) tL_prepaidStarsGiveaway.stars), fg6.G(tL_prepaidStarsGiveaway.quantity, "AmongWinners", new Object[0]), !r12.f);
            }
            a25Var.setImage(prepaidGiveaway);
            a25Var.setAvatarPadding(5);
            return;
        }
        if (i3 == 13) {
            if (this.d.W.getTag() == null || ((Integer) this.d.W.getTag()).intValue() != Objects.hash(Integer.valueOf(this.d.p0), Integer.valueOf(this.d.o0))) {
                op0 op0Var4 = this.d;
                op0Var4.W.setTag(Integer.valueOf(Objects.hash(Integer.valueOf(op0Var4.p0), Integer.valueOf(this.d.o0))));
                this.d.W.f();
                op0 op0Var5 = this.d;
                op0Var5.W.a(0, fg6.G(op0Var5.p0, "BoostingBoostsCount", new Object[0]), null);
                if (qh7.s1(this.d.T).n4.Z1.f && (i2 = (op0Var = this.d).o0) > 0 && i2 != op0Var.p0) {
                    op0Var.W.a(1, fg6.G(i2, "BoostingGiftsCount", new Object[0]), null);
                }
                op0 op0Var6 = this.d;
                op0Var6.W.setInitialTabId(op0Var6.e0);
                this.d.W.c();
            }
        }
    }

    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        ViewGroup f9bVar;
        View view;
        nvb nvbVar;
        nvb nvbVar2;
        nvb nvbVar3 = null;
        byte b = 0;
        op0 op0Var = this.d;
        switch (i) {
            case 0:
                f9bVar = new f9b(op0Var.getParentActivity(), 2);
                view = f9bVar;
                return ez6.h(view, view, -1, -2);
            case 1:
            case 16:
                xl1 xl1Var = new xl1(op0Var.getParentActivity(), null);
                xl1Var.setPadding(xl1Var.getPaddingLeft(), ul.M(16.0f), xl1Var.getRight(), ul.M(16.0f));
                view = xl1Var;
                return ez6.h(view, view, -1, -2);
            case 2:
                view = new xja(viewGroup.getContext(), 0, 0);
                return ez6.h(view, view, -1, -2);
            case 3:
                w96 w96Var = new w96(op0Var.getParentActivity(), op0Var, null, false, false);
                w96Var.d.setVisibility(8);
                w96Var.a.setGravity(17);
                w96Var.h.setVisibility(8);
                w96Var.w.setVisibility(8);
                w96Var.setPadding(ul.M(11.0f), 0, ul.M(11.0f), ul.M(24.0f));
                view = w96Var;
                return ez6.h(view, view, -1, -2);
            case 4:
            default:
                i8d.b();
                return null;
            case 5:
                view = new x15(op0Var.getParentActivity());
                return ez6.h(view, view, -1, -2);
            case 6:
                Context context = viewGroup.getContext();
                nvbVar = ((e) op0Var).resourceProvider;
                view = new atb(20, nvbVar, context);
                return ez6.h(view, view, -1, -2);
            case 7:
                view = new en4(op0Var.getParentActivity(), 8, (byte) 0);
                return ez6.h(view, view, -1, -2);
            case 8:
                f9bVar = new b6(op0Var.getParentActivity(), (byte) 2);
                TextView textView = new TextView(op0Var.getParentActivity());
                xg4.u(14.0f, se2.V(op0Var.j0) ? 2131747913 : 2131747914, 1, textView, null);
                qwb.X(textView, svb.y6, null);
                textView.setGravity(17);
                f9bVar.addView(textView, n0f.d(-1, -2.0f, 0, 0.0f, 16.0f, 0.0f, 0.0f));
                view = f9bVar;
                return ez6.h(view, view, -1, -2);
            case 9:
                gp0 gp0Var = new gp0(op0Var.getParentActivity(), nvbVar3, b);
                gp0Var.a(svb.v6, svb.u6);
                view = gp0Var;
                return ez6.h(view, view, -1, -2);
            case 10:
                ksb ksbVar = new ksb(op0Var.getParentActivity());
                ksbVar.o(R.drawable.msg_gift_premium, fg6.a0(null, null, 2131753498, new Object[0]), false);
                ksbVar.s = 64;
                int i2 = svb.q6;
                ksbVar.g(i2, i2);
                view = ksbVar;
                return ez6.h(view, view, -1, -2);
            case 11:
                view = new a25(op0Var.getParentActivity());
                return ez6.h(view, view, -1, -2);
            case 12:
                xl1 xl1Var2 = new xl1(op0Var.getParentActivity(), null);
                xl1Var2.setPadding(xl1Var2.getPaddingLeft(), ul.M(16.0f), xl1Var2.getRight(), ul.M(8.0f));
                view = xl1Var2;
                return ez6.h(view, view, -1, -2);
            case 13:
                Activity parentActivity = op0Var.getParentActivity();
                nvbVar2 = ((e) op0Var).resourceProvider;
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = new ScrollSlidingTextTabStrip(parentActivity, nvbVar2);
                op0Var.W = scrollSlidingTextTabStrip;
                int i3 = svb.ui;
                int i4 = svb.ti;
                scrollSlidingTextTabStrip.M = i3;
                scrollSlidingTextTabStrip.N = i4;
                scrollSlidingTextTabStrip.updateColors();
                ku kuVar = new ku(this, op0Var.getParentActivity());
                op0Var.W.setDelegate(new in6(this));
                kuVar.addView(op0Var.W, n0f.c(48.0f, -2));
                view = kuVar;
                return ez6.h(view, view, -1, -2);
            case 14:
                view = op0Var.o0(op0Var.getParentActivity());
                return ez6.h(view, view, -1, -2);
            case 15:
                vb vbVar = new vb((byte) 1, op0Var.getParentActivity(), this);
                vbVar.setTag(-33024);
                view = vbVar;
                return ez6.h(view, view, -1, -2);
        }
    }
}
