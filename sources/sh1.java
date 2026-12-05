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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class sh1 extends la {
    public int d = -1;
    public int e = -1;
    public final /* synthetic */ uh1 f;

    public sh1(uh1 uh1Var) {
        this.f = uh1Var;
    }

    @Override // sd9
    public final boolean D(ue9 ue9Var) {
        return ((th1) this.f.y.get(ue9Var.b())).b;
    }

    @Override // yd9
    public final int b() {
        return this.f.y.size();
    }

    @Override // yd9
    public final int d(int i) {
        return ((th1) this.f.y.get(i)).a;
    }

    @Override // yd9
    public final void t(ue9 ue9Var, int i) {
        uh1 uh1Var;
        int i2;
        int i3 = ue9Var.f;
        if (i3 != 4) {
            if (i3 == 1 || i3 == 12) {
                rl1 rl1Var = (rl1) ue9Var.a;
                rl1Var.setTitle(((th1) this.f.y.get(i)).c);
                rl1Var.c(false);
                if (ue9Var.f == 12) {
                    rl1Var.setPadding(pl.M(3.0f), rl1Var.getPaddingTop(), rl1Var.getPaddingRight(), rl1Var.getPaddingBottom());
                    return;
                }
                return;
            }
            if (i3 == 0) {
                w8b w8bVar = (w8b) ue9Var.a;
                w8bVar.a(Integer.toString(this.f.d.level), 0, null, ag6.M0(2131753144, null));
                uh1 uh1Var2 = this.f;
                TL_stats.TL_statsPercentValue tL_statsPercentValue = uh1Var2.d.premium_audience;
                if (tL_statsPercentValue != null) {
                    double d = tL_statsPercentValue.total;
                    if (d != 0.0d) {
                        w8bVar.a("≈" + ((int) this.f.d.premium_audience.part), 1, String.format(Locale.US, "%.1f", Float.valueOf((((float) tL_statsPercentValue.part) / ((float) d)) * 100.0f)).concat("%"), ag6.M0(ne2.V(this.f.J) ? 2131746605 : 2131746715, null));
                        w8bVar.a(String.valueOf(this.f.d.boosts), 2, null, ag6.M0(2131753147, null));
                        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.f.d;
                        w8bVar.a(String.valueOf(Math.max(0, tL_premium_boostsStatus.next_level_boosts - tL_premium_boostsStatus.boosts)), 3, null, ag6.M0(2131753142, null));
                        return;
                    }
                }
                w8bVar.a("≈0", 1, "0%", ag6.M0(ne2.V(uh1Var2.J) ? 2131746605 : 2131746715, null));
                w8bVar.a(String.valueOf(this.f.d.boosts), 2, null, ag6.M0(2131753147, null));
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = this.f.d;
                w8bVar.a(String.valueOf(Math.max(0, tL_premium_boostsStatus2.next_level_boosts - tL_premium_boostsStatus2.boosts)), 3, null, ag6.M0(2131753142, null));
                return;
            }
            if (i3 == 5) {
                TL_stories.Boost boost = ((th1) this.f.y.get(i)).d;
                TLRPC.User X1 = kh7.s1(this.f.b).X1(Long.valueOf(boost.user_id));
                r15 r15Var = (r15) ue9Var.a;
                int i4 = boost.multiplier;
                int i5 = boost.expires;
                r15Var.d(X1, ix2.p(X1), i4 > 1 ? ag6.a0("BoostsExpireOn", null, 2131753146, ag6.r(i5, false)) : ag6.a0("BoostExpireOn", null, 2131753646, ag6.r(i5, false)), !((th1) this.f.y.get(i)).f);
                r15Var.setStatus(boost);
                r15Var.setAvatarPadding(5);
                return;
            }
            if (i3 == 6) {
                ((tsb) ue9Var.a).setText(((th1) this.f.y.get(i)).c);
                return;
            }
            if (i3 == 9) {
                tn6 tn6Var = (tn6) ue9Var.a;
                uh1 uh1Var3 = this.f;
                if (uh1Var3.E == 0) {
                    tn6Var.b(R.drawable.arrow_more, 5, ag6.G(uh1Var3.s, "BoostingShowMoreBoosts", new Object[0]), false);
                    return;
                } else {
                    tn6Var.b(R.drawable.arrow_more, 5, ag6.G(uh1Var3.x, "BoostingShowMoreGifts", new Object[0]), false);
                    return;
                }
            }
            if (i3 == 3) {
                ((r96) ue9Var.a).setLink(((th1) this.f.y.get(i)).c);
                return;
            }
            if (i3 == 11) {
                TL_stories.PrepaidGiveaway prepaidGiveaway = ((th1) this.f.y.get(i)).e;
                u15 u15Var = (u15) ue9Var.a;
                if (prepaidGiveaway instanceof TL_stories.TL_prepaidGiveaway) {
                    u15Var.d(prepaidGiveaway, ag6.G(prepaidGiveaway.quantity, "BoostingTelegramPremiumCountPlural", new Object[0]), ag6.G(prepaidGiveaway.quantity, "BoostingSubscriptionsCountPlural", ag6.G(((TL_stories.TL_prepaidGiveaway) prepaidGiveaway).months, "PrepaidGiveawayMonths", new Object[0])), !r11.f);
                } else if (prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway) {
                    TL_stories.TL_prepaidStarsGiveaway tL_prepaidStarsGiveaway = (TL_stories.TL_prepaidStarsGiveaway) prepaidGiveaway;
                    u15Var.d(prepaidGiveaway, ag6.H(',', "BoostingStarsCountPlural", (int) tL_prepaidStarsGiveaway.stars), ag6.G(tL_prepaidStarsGiveaway.quantity, "AmongWinners", new Object[0]), !r11.f);
                }
                u15Var.setImage(prepaidGiveaway);
                u15Var.setAvatarPadding(5);
                return;
            }
            if (i3 == 13) {
                int i6 = this.d;
                uh1 uh1Var4 = this.f;
                int i7 = uh1Var4.P;
                if (i6 == i7 && this.e == uh1Var4.O) {
                    return;
                }
                this.d = i7;
                this.e = uh1Var4.O;
                uh1Var4.f.f();
                uh1 uh1Var5 = this.f;
                uh1Var5.f.a(0, ag6.G(uh1Var5.P, "BoostingBoostsCount", new Object[0]), null);
                if (kh7.s1(this.f.b).n4.Z1.f && (i2 = (uh1Var = this.f).O) > 0 && i2 != uh1Var.P) {
                    uh1Var.f.a(1, ag6.G(i2, "BoostingGiftsCount", new Object[0]), null);
                }
                uh1 uh1Var6 = this.f;
                uh1Var6.f.setInitialTabId(uh1Var6.E);
                this.f.f.c();
            }
        }
    }

    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        View view;
        uh1 uh1Var = this.f;
        hvb hvbVar = uh1Var.e;
        c9b c9bVar = uh1Var.c;
        byte b = 1;
        switch (i) {
            case 0:
                view = new w8b(uh1Var.getContext(), 2);
                break;
            case 1:
                View rl1Var = new rl1(uh1Var.getContext(), null);
                rl1Var.setPadding(rl1Var.getPaddingLeft(), pl.M(16.0f), rl1Var.getRight(), pl.M(16.0f));
                view = rl1Var;
                break;
            case 2:
                Context context = viewGroup.getContext();
                int i2 = lvb.a7;
                View mjaVar = new mja(context, lvb.w0(null, i2, false), 0);
                jwb.h(i2, null, mjaVar);
                view = mjaVar;
                break;
            case 3:
                r96 r96Var = new r96(uh1Var.getContext(), uh1Var.c, null, false, false);
                r96Var.d.setVisibility(8);
                r96Var.a.setGravity(17);
                r96Var.h.setVisibility(8);
                r96Var.w.setVisibility(8);
                r96Var.setPadding(pl.M(11.0f), 0, pl.M(11.0f), pl.M(24.0f));
                view = r96Var;
                break;
            case 4:
                LimitPreviewView limitPreviewView = new LimitPreviewView(uh1Var.getContext(), R.drawable.filled_limit_boost, 0, 0, uh1Var.e);
                limitPreviewView.d0 = true;
                limitPreviewView.setTag(-33024);
                limitPreviewView.setPadding(0, pl.M(20.0f), 0, pl.M(20.0f));
                limitPreviewView.h(uh1Var.d, false);
                view = limitPreviewView;
                break;
            case 5:
                view = new r15(uh1Var.getContext());
                break;
            case 6:
                view = new tsb(20, hvbVar, viewGroup.getContext());
                break;
            case 7:
                view = new cn4(uh1Var.getContext(), 8, (byte) 0);
                break;
            case 8:
                b6 b6Var = new b6(uh1Var.getContext(), (byte) 3);
                TextView textView = new TextView(uh1Var.getContext());
                tg4.v(14.0f, ne2.V(uh1Var.J) ? 2131747912 : 2131747913, 1, textView, null);
                jwb.X(textView, lvb.y6, null);
                textView.setGravity(17);
                b6Var.addView(textView, j0f.d(-1, -2.0f, 0, 0.0f, 16.0f, 0.0f, 0.0f));
                view = b6Var;
                break;
            case 9:
                bp0 bp0Var = new bp0(uh1Var.getContext(), b);
                bp0Var.a(lvb.v6, lvb.u6);
                view = bp0Var;
                break;
            case 10:
                dsb dsbVar = new dsb(uh1Var.getContext());
                dsbVar.o(R.drawable.msg_gift_premium, ag6.a0("BoostingGetBoostsViaGifts", null, 2131753497, new Object[0]), false);
                dsbVar.s = 64;
                int i3 = lvb.q6;
                dsbVar.g(i3, i3);
                view = dsbVar;
                break;
            case 11:
                view = new u15(uh1Var.getContext());
                break;
            case 12:
                View rl1Var2 = new rl1(uh1Var.getContext(), null);
                rl1Var2.setPadding(rl1Var2.getPaddingLeft(), pl.M(16.0f), rl1Var2.getRight(), pl.M(8.0f));
                view = rl1Var2;
                break;
            case 13:
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = new ScrollSlidingTextTabStrip(c9bVar.getParentActivity(), hvbVar);
                uh1Var.f = scrollSlidingTextTabStrip;
                int i4 = lvb.wi;
                int i5 = lvb.vi;
                scrollSlidingTextTabStrip.M = i4;
                scrollSlidingTextTabStrip.N = i5;
                scrollSlidingTextTabStrip.updateColors();
                fu fuVar = new fu(this, c9bVar.getParentActivity());
                uh1Var.f.setDelegate(new qt9((Object) this, (byte) 15));
                fuVar.addView(uh1Var.f, j0f.c(48.0f, -2));
                view = fuVar;
                break;
            default:
                b8d.b();
                return null;
        }
        return wx6.h(view, view, -1, -2);
    }
}
