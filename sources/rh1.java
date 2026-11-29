// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.Locale;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Components.Premium.LimitPreviewView;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class rh1 extends la {
    public int d = -1;
    public int e = -1;
    public final /* synthetic */ th1 f;

    public rh1(th1 th1Var) {
        this.f = th1Var;
    }

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        return ((sh1) this.f.y.get(xa9Var.b())).b;
    }

    @Override // aa9
    public final int b() {
        return this.f.y.size();
    }

    @Override // aa9
    public final int d(int i) {
        return ((sh1) this.f.y.get(i)).a;
    }

    @Override // aa9
    public final void t(xa9 xa9Var, int i) {
        th1 th1Var;
        int i2;
        int i3 = xa9Var.f;
        if (i3 != 4) {
            if (i3 == 1 || i3 == 12) {
                ql1 ql1Var = (ql1) xa9Var.a;
                ql1Var.setTitle(((sh1) this.f.y.get(i)).c);
                ql1Var.c(false);
                if (xa9Var.f == 12) {
                    ql1Var.setPadding(hm.L(3.0f), ql1Var.getPaddingTop(), ql1Var.getPaddingRight(), ql1Var.getPaddingBottom());
                    return;
                }
                return;
            }
            if (i3 == 0) {
                k4b k4bVar = (k4b) xa9Var.a;
                k4bVar.a(Integer.toString(this.f.d.level), 0, null, nd6.M0(2131753120, null));
                th1 th1Var2 = this.f;
                TL_stats.TL_statsPercentValue tL_statsPercentValue = th1Var2.d.premium_audience;
                if (tL_statsPercentValue != null) {
                    double d = tL_statsPercentValue.total;
                    if (d != 0.0d) {
                        k4bVar.a("≈" + ((int) this.f.d.premium_audience.part), 1, String.format(Locale.US, "%.1f", Float.valueOf((((float) tL_statsPercentValue.part) / ((float) d)) * 100.0f)).concat("%"), nd6.M0(de2.V(this.f.J) ? 2131746626 : 2131746736, null));
                        k4bVar.a(String.valueOf(this.f.d.boosts), 2, null, nd6.M0(2131753123, null));
                        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.f.d;
                        k4bVar.a(String.valueOf(Math.max(0, tL_premium_boostsStatus.next_level_boosts - tL_premium_boostsStatus.boosts)), 3, null, nd6.M0(2131753118, null));
                        return;
                    }
                }
                k4bVar.a("≈0", 1, "0%", nd6.M0(de2.V(th1Var2.J) ? 2131746626 : 2131746736, null));
                k4bVar.a(String.valueOf(this.f.d.boosts), 2, null, nd6.M0(2131753123, null));
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = this.f.d;
                k4bVar.a(String.valueOf(Math.max(0, tL_premium_boostsStatus2.next_level_boosts - tL_premium_boostsStatus2.boosts)), 3, null, nd6.M0(2131753118, null));
                return;
            }
            if (i3 == 5) {
                TL_stories.Boost boost = ((sh1) this.f.y.get(i)).d;
                TLRPC.User Y1 = ye7.t1(this.f.b).Y1(Long.valueOf(boost.user_id));
                sz4 sz4Var = (sz4) xa9Var.a;
                int i4 = boost.multiplier;
                int i5 = boost.expires;
                sz4Var.d(Y1, rw2.p(Y1), i4 > 1 ? nd6.a0("BoostsExpireOn", null, 2131753122, nd6.r(i5, false)) : nd6.a0("BoostExpireOn", null, 2131753622, nd6.r(i5, false)), !((sh1) this.f.y.get(i)).f);
                sz4Var.setStatus(boost);
                sz4Var.setAvatarPadding(5);
                return;
            }
            if (i3 == 6) {
                ((job) xa9Var.a).setText(((sh1) this.f.y.get(i)).c);
                return;
            }
            if (i3 == 9) {
                il6 il6Var = (il6) xa9Var.a;
                th1 th1Var3 = this.f;
                if (th1Var3.E == 0) {
                    il6Var.b(R.drawable.arrow_more, 5, nd6.G(th1Var3.s, "BoostingShowMoreBoosts", new Object[0]), false);
                    return;
                } else {
                    il6Var.b(R.drawable.arrow_more, 5, nd6.G(th1Var3.x, "BoostingShowMoreGifts", new Object[0]), false);
                    return;
                }
            }
            if (i3 == 3) {
                ((g76) xa9Var.a).setLink(((sh1) this.f.y.get(i)).c);
                return;
            }
            if (i3 == 11) {
                TL_stories.PrepaidGiveaway prepaidGiveaway = ((sh1) this.f.y.get(i)).e;
                vz4 vz4Var = (vz4) xa9Var.a;
                if (prepaidGiveaway instanceof TL_stories.TL_prepaidGiveaway) {
                    vz4Var.d(prepaidGiveaway, nd6.G(prepaidGiveaway.quantity, "BoostingTelegramPremiumCountPlural", new Object[0]), nd6.G(prepaidGiveaway.quantity, "BoostingSubscriptionsCountPlural", nd6.G(((TL_stories.TL_prepaidGiveaway) prepaidGiveaway).months, "PrepaidGiveawayMonths", new Object[0])), !r11.f);
                } else if (prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway) {
                    TL_stories.TL_prepaidStarsGiveaway tL_prepaidStarsGiveaway = (TL_stories.TL_prepaidStarsGiveaway) prepaidGiveaway;
                    vz4Var.d(prepaidGiveaway, nd6.H(',', "BoostingStarsCountPlural", (int) tL_prepaidStarsGiveaway.stars), nd6.G(tL_prepaidStarsGiveaway.quantity, "AmongWinners", new Object[0]), !r11.f);
                }
                vz4Var.setImage(prepaidGiveaway);
                vz4Var.setAvatarPadding(5);
                return;
            }
            if (i3 == 13) {
                int i6 = this.d;
                th1 th1Var4 = this.f;
                int i7 = th1Var4.P;
                if (i6 == i7 && this.e == th1Var4.O) {
                    return;
                }
                this.d = i7;
                this.e = th1Var4.O;
                th1Var4.f.f();
                th1 th1Var5 = this.f;
                th1Var5.f.a(0, nd6.G(th1Var5.P, "BoostingBoostsCount", new Object[0]), null);
                if (ye7.t1(this.f.b).m4.W1.f && (i2 = (th1Var = this.f).O) > 0 && i2 != th1Var.P) {
                    th1Var.f.a(1, nd6.G(i2, "BoostingGiftsCount", new Object[0]), null);
                }
                th1 th1Var6 = this.f;
                th1Var6.f.setInitialTabId(th1Var6.E);
                this.f.f.c();
            }
        }
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        View view;
        th1 th1Var = this.f;
        wqb wqbVar = th1Var.e;
        q4b q4bVar = th1Var.c;
        byte b = 1;
        switch (i) {
            case 0:
                view = new k4b(th1Var.getContext(), 2);
                break;
            case 1:
                View ql1Var = new ql1(th1Var.getContext(), null);
                ql1Var.setPadding(ql1Var.getPaddingLeft(), hm.L(16.0f), ql1Var.getRight(), hm.L(16.0f));
                view = ql1Var;
                break;
            case 2:
                Context context = viewGroup.getContext();
                int i2 = brb.a7;
                View kfaVar = new kfa(context, brb.w0(null, i2, false), 0);
                asb.h(i2, null, kfaVar);
                view = kfaVar;
                break;
            case 3:
                g76 g76Var = new g76(th1Var.getContext(), th1Var.c, null, false, false);
                g76Var.d.setVisibility(8);
                g76Var.a.setGravity(17);
                g76Var.h.setVisibility(8);
                g76Var.w.setVisibility(8);
                g76Var.setPadding(hm.L(11.0f), 0, hm.L(11.0f), hm.L(24.0f));
                view = g76Var;
                break;
            case 4:
                LimitPreviewView limitPreviewView = new LimitPreviewView(th1Var.getContext(), R.drawable.filled_limit_boost, 0, 0, th1Var.e);
                limitPreviewView.d0 = true;
                limitPreviewView.setTag(-33024);
                limitPreviewView.setPadding(0, hm.L(20.0f), 0, hm.L(20.0f));
                limitPreviewView.h(th1Var.d, false);
                view = limitPreviewView;
                break;
            case 5:
                view = new sz4(th1Var.getContext());
                break;
            case 6:
                view = new job(20, wqbVar, viewGroup.getContext());
                break;
            case 7:
                view = new el4(th1Var.getContext(), 8, (byte) 0);
                break;
            case 8:
                b6 b6Var = new b6(th1Var.getContext(), (byte) 3);
                TextView textView = new TextView(th1Var.getContext());
                te4.u(14.0f, de2.V(th1Var.J) ? 2131747933 : 2131747934, 1, textView, null);
                asb.X(textView, brb.y6, null);
                textView.setGravity(17);
                b6Var.addView(textView, dve.d(-1, -2.0f, 0, 0.0f, 16.0f, 0.0f, 0.0f));
                view = b6Var;
                break;
            case 9:
                dp0 dp0Var = new dp0(th1Var.getContext(), b);
                dp0Var.a(brb.v6, brb.u6);
                view = dp0Var;
                break;
            case 10:
                tnb tnbVar = new tnb(th1Var.getContext());
                tnbVar.o(R.drawable.msg_gift_premium, nd6.a0("BoostingGetBoostsViaGifts", null, 2131753473, new Object[0]), false);
                tnbVar.s = 64;
                int i3 = brb.q6;
                tnbVar.g(i3, i3);
                view = tnbVar;
                break;
            case 11:
                view = new vz4(th1Var.getContext());
                break;
            case 12:
                View ql1Var2 = new ql1(th1Var.getContext(), null);
                ql1Var2.setPadding(ql1Var2.getPaddingLeft(), hm.L(16.0f), ql1Var2.getRight(), hm.L(8.0f));
                view = ql1Var2;
                break;
            case 13:
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = new ScrollSlidingTextTabStrip(q4bVar.getParentActivity(), wqbVar);
                th1Var.f = scrollSlidingTextTabStrip;
                int i4 = brb.wi;
                int i5 = brb.vi;
                scrollSlidingTextTabStrip.M = i4;
                scrollSlidingTextTabStrip.N = i5;
                scrollSlidingTextTabStrip.updateColors();
                su suVar = new su(this, q4bVar.getParentActivity());
                th1Var.f.setDelegate(new tp9(this, (byte) 16));
                suVar.addView(th1Var.f, dve.c(48.0f, -2));
                view = suVar;
                break;
            default:
                w3d.b();
                return null;
        }
        return ow6.h(view, view, -1, -2);
    }
}
