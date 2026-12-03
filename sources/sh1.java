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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class sh1 extends la {
    public int d = -1;
    public int e = -1;
    public final /* synthetic */ uh1 f;

    public sh1(uh1 uh1Var) {
        this.f = uh1Var;
    }

    @Override // kc9
    public final boolean D(od9 od9Var) {
        return ((th1) this.f.y.get(od9Var.b())).b;
    }

    @Override // rc9
    public final int b() {
        return this.f.y.size();
    }

    @Override // rc9
    public final int d(int i) {
        return ((th1) this.f.y.get(i)).a;
    }

    @Override // rc9
    public final void t(od9 od9Var, int i) {
        uh1 uh1Var;
        int i2;
        int i3 = od9Var.f;
        if (i3 != 4) {
            if (i3 == 1 || i3 == 12) {
                rl1 rl1Var = (rl1) od9Var.a;
                rl1Var.setTitle(((th1) this.f.y.get(i)).c);
                rl1Var.c(false);
                if (od9Var.f == 12) {
                    rl1Var.setPadding(ol.M(3.0f), rl1Var.getPaddingTop(), rl1Var.getPaddingRight(), rl1Var.getPaddingBottom());
                    return;
                }
                return;
            }
            if (i3 == 0) {
                i7b i7bVar = (i7b) od9Var.a;
                i7bVar.a(Integer.toString(this.f.d.level), 0, null, of6.M0(2131753144, null));
                uh1 uh1Var2 = this.f;
                TL_stats.TL_statsPercentValue tL_statsPercentValue = uh1Var2.d.premium_audience;
                if (tL_statsPercentValue != null) {
                    double d = tL_statsPercentValue.total;
                    if (d != 0.0d) {
                        i7bVar.a("≈" + ((int) this.f.d.premium_audience.part), 1, String.format(Locale.US, "%.1f", Float.valueOf((((float) tL_statsPercentValue.part) / ((float) d)) * 100.0f)).concat("%"), of6.M0(ne2.V(this.f.J) ? 2131746645 : 2131746755, null));
                        i7bVar.a(String.valueOf(this.f.d.boosts), 2, null, of6.M0(2131753147, null));
                        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.f.d;
                        i7bVar.a(String.valueOf(Math.max(0, tL_premium_boostsStatus.next_level_boosts - tL_premium_boostsStatus.boosts)), 3, null, of6.M0(2131753142, null));
                        return;
                    }
                }
                i7bVar.a("≈0", 1, "0%", of6.M0(ne2.V(uh1Var2.J) ? 2131746645 : 2131746755, null));
                i7bVar.a(String.valueOf(this.f.d.boosts), 2, null, of6.M0(2131753147, null));
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = this.f.d;
                i7bVar.a(String.valueOf(Math.max(0, tL_premium_boostsStatus2.next_level_boosts - tL_premium_boostsStatus2.boosts)), 3, null, of6.M0(2131753142, null));
                return;
            }
            if (i3 == 5) {
                TL_stories.Boost boost = ((th1) this.f.y.get(i)).d;
                TLRPC.User X1 = yg7.s1(this.f.b).X1(Long.valueOf(boost.user_id));
                h15 h15Var = (h15) od9Var.a;
                int i4 = boost.multiplier;
                int i5 = boost.expires;
                h15Var.d(X1, ix2.p(X1), i4 > 1 ? of6.a0("BoostsExpireOn", null, 2131753146, of6.r(i5, false)) : of6.a0("BoostExpireOn", null, 2131753646, of6.r(i5, false)), !((th1) this.f.y.get(i)).f);
                h15Var.setStatus(boost);
                h15Var.setAvatarPadding(5);
                return;
            }
            if (i3 == 6) {
                ((frb) od9Var.a).setText(((th1) this.f.y.get(i)).c);
                return;
            }
            if (i3 == 9) {
                hn6 hn6Var = (hn6) od9Var.a;
                uh1 uh1Var3 = this.f;
                if (uh1Var3.E == 0) {
                    hn6Var.b(R.drawable.arrow_more, 5, of6.G(uh1Var3.s, "BoostingShowMoreBoosts", new Object[0]), false);
                    return;
                } else {
                    hn6Var.b(R.drawable.arrow_more, 5, of6.G(uh1Var3.x, "BoostingShowMoreGifts", new Object[0]), false);
                    return;
                }
            }
            if (i3 == 3) {
                ((f96) od9Var.a).setLink(((th1) this.f.y.get(i)).c);
                return;
            }
            if (i3 == 11) {
                TL_stories.PrepaidGiveaway prepaidGiveaway = ((th1) this.f.y.get(i)).e;
                k15 k15Var = (k15) od9Var.a;
                if (prepaidGiveaway instanceof TL_stories.TL_prepaidGiveaway) {
                    k15Var.d(prepaidGiveaway, of6.G(prepaidGiveaway.quantity, "BoostingTelegramPremiumCountPlural", new Object[0]), of6.G(prepaidGiveaway.quantity, "BoostingSubscriptionsCountPlural", of6.G(((TL_stories.TL_prepaidGiveaway) prepaidGiveaway).months, "PrepaidGiveawayMonths", new Object[0])), !r11.f);
                } else if (prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway) {
                    TL_stories.TL_prepaidStarsGiveaway tL_prepaidStarsGiveaway = (TL_stories.TL_prepaidStarsGiveaway) prepaidGiveaway;
                    k15Var.d(prepaidGiveaway, of6.H(',', "BoostingStarsCountPlural", (int) tL_prepaidStarsGiveaway.stars), of6.G(tL_prepaidStarsGiveaway.quantity, "AmongWinners", new Object[0]), !r11.f);
                }
                k15Var.setImage(prepaidGiveaway);
                k15Var.setAvatarPadding(5);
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
                uh1Var5.f.a(0, of6.G(uh1Var5.P, "BoostingBoostsCount", new Object[0]), null);
                if (yg7.s1(this.f.b).l4.Y1.f && (i2 = (uh1Var = this.f).O) > 0 && i2 != uh1Var.P) {
                    uh1Var.f.a(1, of6.G(i2, "BoostingGiftsCount", new Object[0]), null);
                }
                uh1 uh1Var6 = this.f;
                uh1Var6.f.setInitialTabId(uh1Var6.E);
                this.f.f.c();
            }
        }
    }

    @Override // rc9
    public final od9 x(ViewGroup viewGroup, int i) {
        View view;
        uh1 uh1Var = this.f;
        rtb rtbVar = uh1Var.e;
        o7b o7bVar = uh1Var.c;
        byte b = 1;
        switch (i) {
            case 0:
                view = new i7b(uh1Var.getContext(), 2);
                break;
            case 1:
                View rl1Var = new rl1(uh1Var.getContext(), null);
                rl1Var.setPadding(rl1Var.getPaddingLeft(), ol.M(16.0f), rl1Var.getRight(), ol.M(16.0f));
                view = rl1Var;
                break;
            case 2:
                Context context = viewGroup.getContext();
                int i2 = wtb.a7;
                View eiaVar = new eia(context, wtb.w0(null, i2, false), 0);
                uub.h(i2, null, eiaVar);
                view = eiaVar;
                break;
            case 3:
                f96 f96Var = new f96(uh1Var.getContext(), uh1Var.c, null, false, false);
                f96Var.d.setVisibility(8);
                f96Var.a.setGravity(17);
                f96Var.h.setVisibility(8);
                f96Var.w.setVisibility(8);
                f96Var.setPadding(ol.M(11.0f), 0, ol.M(11.0f), ol.M(24.0f));
                view = f96Var;
                break;
            case 4:
                LimitPreviewView limitPreviewView = new LimitPreviewView(uh1Var.getContext(), R.drawable.filled_limit_boost, 0, 0, uh1Var.e);
                limitPreviewView.d0 = true;
                limitPreviewView.setTag(-33024);
                limitPreviewView.setPadding(0, ol.M(20.0f), 0, ol.M(20.0f));
                limitPreviewView.h(uh1Var.d, false);
                view = limitPreviewView;
                break;
            case 5:
                view = new h15(uh1Var.getContext());
                break;
            case 6:
                view = new frb(20, rtbVar, viewGroup.getContext());
                break;
            case 7:
                view = new sm4(uh1Var.getContext(), 8, (byte) 0);
                break;
            case 8:
                b6 b6Var = new b6(uh1Var.getContext(), (byte) 3);
                TextView textView = new TextView(uh1Var.getContext());
                ig4.u(14.0f, ne2.V(uh1Var.J) ? 2131747952 : 2131747953, 1, textView, null);
                uub.X(textView, wtb.y6, null);
                textView.setGravity(17);
                b6Var.addView(textView, sye.d(-1, -2.0f, 0, 0.0f, 16.0f, 0.0f, 0.0f));
                view = b6Var;
                break;
            case 9:
                ap0 ap0Var = new ap0(uh1Var.getContext(), b);
                ap0Var.a(wtb.v6, wtb.u6);
                view = ap0Var;
                break;
            case 10:
                pqb pqbVar = new pqb(uh1Var.getContext());
                pqbVar.o(R.drawable.msg_gift_premium, of6.a0("BoostingGetBoostsViaGifts", null, 2131753497, new Object[0]), false);
                pqbVar.s = 64;
                int i3 = wtb.q6;
                pqbVar.g(i3, i3);
                view = pqbVar;
                break;
            case 11:
                view = new k15(uh1Var.getContext());
                break;
            case 12:
                View rl1Var2 = new rl1(uh1Var.getContext(), null);
                rl1Var2.setPadding(rl1Var2.getPaddingLeft(), ol.M(16.0f), rl1Var2.getRight(), ol.M(8.0f));
                view = rl1Var2;
                break;
            case 13:
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = new ScrollSlidingTextTabStrip(o7bVar.getParentActivity(), rtbVar);
                uh1Var.f = scrollSlidingTextTabStrip;
                int i4 = wtb.wi;
                int i5 = wtb.vi;
                scrollSlidingTextTabStrip.M = i4;
                scrollSlidingTextTabStrip.N = i5;
                scrollSlidingTextTabStrip.updateColors();
                eu euVar = new eu(this, o7bVar.getParentActivity());
                uh1Var.f.setDelegate(new ks9((Object) this, (byte) 15));
                euVar.addView(uh1Var.f, sye.c(48.0f, -2));
                view = euVar;
                break;
            default:
                g7d.b();
                return null;
        }
        return my6.h(view, view, -1, -2);
    }
}
