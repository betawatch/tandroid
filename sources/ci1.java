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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ci1 extends oa {
    public int d = -1;
    public int e = -1;
    public final /* synthetic */ ei1 f;

    public ci1(ei1 ei1Var) {
        this.f = ei1Var;
    }

    @Override // gf9
    public final boolean D(ig9 ig9Var) {
        return ((di1) this.f.y.get(ig9Var.b())).b;
    }

    @Override // mf9
    public final int b() {
        return this.f.y.size();
    }

    @Override // mf9
    public final int d(int i) {
        return ((di1) this.f.y.get(i)).a;
    }

    @Override // mf9
    public final void t(ig9 ig9Var, int i) {
        ei1 ei1Var;
        int i2;
        int i3 = ig9Var.f;
        if (i3 != 4) {
            if (i3 == 1 || i3 == 12) {
                cm1 cm1Var = (cm1) ig9Var.a;
                cm1Var.setTitle(((di1) this.f.y.get(i)).c);
                cm1Var.c(false);
                if (ig9Var.f == 12) {
                    cm1Var.setPadding(bm.M(3.0f), cm1Var.getPaddingTop(), cm1Var.getPaddingRight(), cm1Var.getPaddingBottom());
                    return;
                }
                return;
            }
            if (i3 == 0) {
                bab babVar = (bab) ig9Var.a;
                babVar.a(Integer.toString(this.f.d.level), 0, null, kh6.M0(2131753145, null));
                ei1 ei1Var2 = this.f;
                TL_stats.TL_statsPercentValue tL_statsPercentValue = ei1Var2.d.premium_audience;
                if (tL_statsPercentValue != null) {
                    double d = tL_statsPercentValue.total;
                    if (d != 0.0d) {
                        babVar.a("≈" + ((int) this.f.d.premium_audience.part), 1, String.format(Locale.US, "%.1f", Float.valueOf((((float) tL_statsPercentValue.part) / ((float) d)) * 100.0f)).concat("%"), kh6.M0(we2.V(this.f.J) ? 2131746597 : 2131746707, null));
                        babVar.a(String.valueOf(this.f.d.boosts), 2, null, kh6.M0(2131753148, null));
                        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.f.d;
                        babVar.a(String.valueOf(Math.max(0, tL_premium_boostsStatus.next_level_boosts - tL_premium_boostsStatus.boosts)), 3, null, kh6.M0(2131753143, null));
                        return;
                    }
                }
                babVar.a("≈0", 1, "0%", kh6.M0(we2.V(ei1Var2.J) ? 2131746597 : 2131746707, null));
                babVar.a(String.valueOf(this.f.d.boosts), 2, null, kh6.M0(2131753148, null));
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = this.f.d;
                babVar.a(String.valueOf(Math.max(0, tL_premium_boostsStatus2.next_level_boosts - tL_premium_boostsStatus2.boosts)), 3, null, kh6.M0(2131753143, null));
                return;
            }
            if (i3 == 5) {
                TL_stories.Boost boost = ((di1) this.f.y.get(i)).d;
                TLRPC.User X1 = xi7.s1(this.f.b).X1(Long.valueOf(boost.user_id));
                b35 b35Var = (b35) ig9Var.a;
                int i4 = boost.multiplier;
                int i5 = boost.expires;
                b35Var.d(X1, sx2.p(X1), i4 > 1 ? kh6.a0("BoostsExpireOn", null, 2131753147, kh6.r(i5, false)) : kh6.a0("BoostExpireOn", null, 2131753647, kh6.r(i5, false)), !((di1) this.f.y.get(i)).f);
                b35Var.setStatus(boost);
                b35Var.setAvatarPadding(5);
                return;
            }
            if (i3 == 6) {
                ((wtb) ig9Var.a).setText(((di1) this.f.y.get(i)).c);
                return;
            }
            if (i3 == 9) {
                gp6 gp6Var = (gp6) ig9Var.a;
                ei1 ei1Var3 = this.f;
                if (ei1Var3.E == 0) {
                    gp6Var.b(R.drawable.arrow_more, 5, kh6.G(ei1Var3.s, "BoostingShowMoreBoosts", new Object[0]), false);
                    return;
                } else {
                    gp6Var.b(R.drawable.arrow_more, 5, kh6.G(ei1Var3.x, "BoostingShowMoreGifts", new Object[0]), false);
                    return;
                }
            }
            if (i3 == 3) {
                ((cb6) ig9Var.a).setLink(((di1) this.f.y.get(i)).c);
                return;
            }
            if (i3 == 11) {
                TL_stories.PrepaidGiveaway prepaidGiveaway = ((di1) this.f.y.get(i)).e;
                f35 f35Var = (f35) ig9Var.a;
                if (prepaidGiveaway instanceof TL_stories.TL_prepaidGiveaway) {
                    f35Var.d(prepaidGiveaway, kh6.G(prepaidGiveaway.quantity, "BoostingTelegramPremiumCountPlural", new Object[0]), kh6.G(prepaidGiveaway.quantity, "BoostingSubscriptionsCountPlural", kh6.G(((TL_stories.TL_prepaidGiveaway) prepaidGiveaway).months, "PrepaidGiveawayMonths", new Object[0])), !r11.f);
                } else if (prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway) {
                    TL_stories.TL_prepaidStarsGiveaway tL_prepaidStarsGiveaway = (TL_stories.TL_prepaidStarsGiveaway) prepaidGiveaway;
                    f35Var.d(prepaidGiveaway, kh6.H(',', "BoostingStarsCountPlural", (int) tL_prepaidStarsGiveaway.stars), kh6.G(tL_prepaidStarsGiveaway.quantity, "AmongWinners", new Object[0]), !r11.f);
                }
                f35Var.setImage(prepaidGiveaway);
                f35Var.setAvatarPadding(5);
                return;
            }
            if (i3 == 13) {
                int i6 = this.d;
                ei1 ei1Var4 = this.f;
                int i7 = ei1Var4.P;
                if (i6 == i7 && this.e == ei1Var4.O) {
                    return;
                }
                this.d = i7;
                this.e = ei1Var4.O;
                ei1Var4.f.f();
                ei1 ei1Var5 = this.f;
                ei1Var5.f.a(0, kh6.G(ei1Var5.P, "BoostingBoostsCount", new Object[0]), null);
                if (xi7.s1(this.f.b).n4.Z1.f && (i2 = (ei1Var = this.f).O) > 0 && i2 != ei1Var.P) {
                    ei1Var.f.a(1, kh6.G(i2, "BoostingGiftsCount", new Object[0]), null);
                }
                ei1 ei1Var6 = this.f;
                ei1Var6.f.setInitialTabId(ei1Var6.E);
                this.f.f.c();
            }
        }
    }

    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        View view;
        ei1 ei1Var = this.f;
        iwb iwbVar = ei1Var.e;
        hab habVar = ei1Var.c;
        byte b = 1;
        iwb iwbVar2 = null;
        switch (i) {
            case 0:
                view = new bab(ei1Var.getContext(), 2);
                break;
            case 1:
                View cm1Var = new cm1(ei1Var.getContext(), null);
                cm1Var.setPadding(cm1Var.getPaddingLeft(), bm.M(16.0f), cm1Var.getRight(), bm.M(16.0f));
                view = cm1Var;
                break;
            case 2:
                Context context = viewGroup.getContext();
                int i2 = nwb.a7;
                View skaVar = new ska(context, nwb.x0(null, i2, false), 0);
                lxb.h(i2, null, skaVar);
                view = skaVar;
                break;
            case 3:
                cb6 cb6Var = new cb6(ei1Var.getContext(), ei1Var.c, null, false, false);
                cb6Var.d.setVisibility(8);
                cb6Var.a.setGravity(17);
                cb6Var.h.setVisibility(8);
                cb6Var.w.setVisibility(8);
                cb6Var.setPadding(bm.M(11.0f), 0, bm.M(11.0f), bm.M(24.0f));
                view = cb6Var;
                break;
            case 4:
                LimitPreviewView limitPreviewView = new LimitPreviewView(ei1Var.getContext(), R.drawable.filled_limit_boost, 0, 0, ei1Var.e);
                limitPreviewView.d0 = true;
                limitPreviewView.setTag(-33024);
                limitPreviewView.setPadding(0, bm.M(20.0f), 0, bm.M(20.0f));
                limitPreviewView.h(ei1Var.d, false);
                view = limitPreviewView;
                break;
            case 5:
                view = new b35(ei1Var.getContext());
                break;
            case 6:
                view = new wtb(20, iwbVar, viewGroup.getContext());
                break;
            case 7:
                view = new in4(ei1Var.getContext(), 8, (byte) 0);
                break;
            case 8:
                b6 b6Var = new b6(ei1Var.getContext(), (byte) 3);
                TextView textView = new TextView(ei1Var.getContext());
                bh4.u(14.0f, we2.V(ei1Var.J) ? 2131747904 : 2131747905, 1, textView, null);
                lxb.X(textView, nwb.y6, null);
                textView.setGravity(17);
                b6Var.addView(textView, k1f.d(-1, -2.0f, 0, 0.0f, 16.0f, 0.0f, 0.0f));
                view = b6Var;
                break;
            case 9:
                lp0 lp0Var = new lp0(ei1Var.getContext(), iwbVar2, b);
                lp0Var.a(nwb.v6, nwb.u6);
                view = lp0Var;
                break;
            case 10:
                gtb gtbVar = new gtb(ei1Var.getContext());
                gtbVar.o(R.drawable.msg_gift_premium, kh6.a0("BoostingGetBoostsViaGifts", null, 2131753498, new Object[0]), false);
                gtbVar.s = 64;
                int i3 = nwb.q6;
                gtbVar.g(i3, i3);
                view = gtbVar;
                break;
            case 11:
                view = new f35(ei1Var.getContext());
                break;
            case 12:
                View cm1Var2 = new cm1(ei1Var.getContext(), null);
                cm1Var2.setPadding(cm1Var2.getPaddingLeft(), bm.M(16.0f), cm1Var2.getRight(), bm.M(8.0f));
                view = cm1Var2;
                break;
            case 13:
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = new ScrollSlidingTextTabStrip(habVar.getParentActivity(), iwbVar);
                ei1Var.f = scrollSlidingTextTabStrip;
                int i4 = nwb.ui;
                int i5 = nwb.ti;
                scrollSlidingTextTabStrip.M = i4;
                scrollSlidingTextTabStrip.N = i5;
                scrollSlidingTextTabStrip.updateColors();
                pu puVar = new pu(this, habVar.getParentActivity());
                ei1Var.f.setDelegate(new fid(this, (byte) 16));
                puVar.addView(ei1Var.f, k1f.c(48.0f, -2));
                view = puVar;
                break;
            default:
                c9d.b();
                return null;
        }
        return j07.h(view, view, -1, -2);
    }
}
