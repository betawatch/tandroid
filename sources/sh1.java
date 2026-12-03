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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class sh1 extends la {
    public int d = -1;
    public int e = -1;
    public final /* synthetic */ uh1 f;

    public sh1(uh1 uh1Var) {
        this.f = uh1Var;
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        return ((th1) this.f.y.get(pd9Var.b())).b;
    }

    @Override // sc9
    public final int b() {
        return this.f.y.size();
    }

    @Override // sc9
    public final int d(int i) {
        return ((th1) this.f.y.get(i)).a;
    }

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        uh1 uh1Var;
        int i2;
        int i3 = pd9Var.f;
        if (i3 != 4) {
            if (i3 == 1 || i3 == 12) {
                rl1 rl1Var = (rl1) pd9Var.a;
                rl1Var.setTitle(((th1) this.f.y.get(i)).c);
                rl1Var.c(false);
                if (pd9Var.f == 12) {
                    rl1Var.setPadding(ol.M(3.0f), rl1Var.getPaddingTop(), rl1Var.getPaddingRight(), rl1Var.getPaddingBottom());
                    return;
                }
                return;
            }
            if (i3 == 0) {
                j7b j7bVar = (j7b) pd9Var.a;
                j7bVar.a(Integer.toString(this.f.d.level), 0, null, pf6.M0(2131753144, null));
                uh1 uh1Var2 = this.f;
                TL_stats.TL_statsPercentValue tL_statsPercentValue = uh1Var2.d.premium_audience;
                if (tL_statsPercentValue != null) {
                    double d = tL_statsPercentValue.total;
                    if (d != 0.0d) {
                        j7bVar.a("≈" + ((int) this.f.d.premium_audience.part), 1, String.format(Locale.US, "%.1f", Float.valueOf((((float) tL_statsPercentValue.part) / ((float) d)) * 100.0f)).concat("%"), pf6.M0(ne2.V(this.f.J) ? 2131746645 : 2131746755, null));
                        j7bVar.a(String.valueOf(this.f.d.boosts), 2, null, pf6.M0(2131753147, null));
                        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.f.d;
                        j7bVar.a(String.valueOf(Math.max(0, tL_premium_boostsStatus.next_level_boosts - tL_premium_boostsStatus.boosts)), 3, null, pf6.M0(2131753142, null));
                        return;
                    }
                }
                j7bVar.a("≈0", 1, "0%", pf6.M0(ne2.V(uh1Var2.J) ? 2131746645 : 2131746755, null));
                j7bVar.a(String.valueOf(this.f.d.boosts), 2, null, pf6.M0(2131753147, null));
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = this.f.d;
                j7bVar.a(String.valueOf(Math.max(0, tL_premium_boostsStatus2.next_level_boosts - tL_premium_boostsStatus2.boosts)), 3, null, pf6.M0(2131753142, null));
                return;
            }
            if (i3 == 5) {
                TL_stories.Boost boost = ((th1) this.f.y.get(i)).d;
                TLRPC.User X1 = zg7.s1(this.f.b).X1(Long.valueOf(boost.user_id));
                i15 i15Var = (i15) pd9Var.a;
                int i4 = boost.multiplier;
                int i5 = boost.expires;
                i15Var.d(X1, ix2.p(X1), i4 > 1 ? pf6.a0("BoostsExpireOn", null, 2131753146, pf6.r(i5, false)) : pf6.a0("BoostExpireOn", null, 2131753646, pf6.r(i5, false)), !((th1) this.f.y.get(i)).f);
                i15Var.setStatus(boost);
                i15Var.setAvatarPadding(5);
                return;
            }
            if (i3 == 6) {
                ((grb) pd9Var.a).setText(((th1) this.f.y.get(i)).c);
                return;
            }
            if (i3 == 9) {
                in6 in6Var = (in6) pd9Var.a;
                uh1 uh1Var3 = this.f;
                if (uh1Var3.E == 0) {
                    in6Var.b(R.drawable.arrow_more, 5, pf6.G(uh1Var3.s, "BoostingShowMoreBoosts", new Object[0]), false);
                    return;
                } else {
                    in6Var.b(R.drawable.arrow_more, 5, pf6.G(uh1Var3.x, "BoostingShowMoreGifts", new Object[0]), false);
                    return;
                }
            }
            if (i3 == 3) {
                ((g96) pd9Var.a).setLink(((th1) this.f.y.get(i)).c);
                return;
            }
            if (i3 == 11) {
                TL_stories.PrepaidGiveaway prepaidGiveaway = ((th1) this.f.y.get(i)).e;
                l15 l15Var = (l15) pd9Var.a;
                if (prepaidGiveaway instanceof TL_stories.TL_prepaidGiveaway) {
                    l15Var.d(prepaidGiveaway, pf6.G(prepaidGiveaway.quantity, "BoostingTelegramPremiumCountPlural", new Object[0]), pf6.G(prepaidGiveaway.quantity, "BoostingSubscriptionsCountPlural", pf6.G(((TL_stories.TL_prepaidGiveaway) prepaidGiveaway).months, "PrepaidGiveawayMonths", new Object[0])), !r11.f);
                } else if (prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway) {
                    TL_stories.TL_prepaidStarsGiveaway tL_prepaidStarsGiveaway = (TL_stories.TL_prepaidStarsGiveaway) prepaidGiveaway;
                    l15Var.d(prepaidGiveaway, pf6.H(',', "BoostingStarsCountPlural", (int) tL_prepaidStarsGiveaway.stars), pf6.G(tL_prepaidStarsGiveaway.quantity, "AmongWinners", new Object[0]), !r11.f);
                }
                l15Var.setImage(prepaidGiveaway);
                l15Var.setAvatarPadding(5);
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
                uh1Var5.f.a(0, pf6.G(uh1Var5.P, "BoostingBoostsCount", new Object[0]), null);
                if (zg7.s1(this.f.b).l4.X1.f && (i2 = (uh1Var = this.f).O) > 0 && i2 != uh1Var.P) {
                    uh1Var.f.a(1, pf6.G(i2, "BoostingGiftsCount", new Object[0]), null);
                }
                uh1 uh1Var6 = this.f;
                uh1Var6.f.setInitialTabId(uh1Var6.E);
                this.f.f.c();
            }
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        View view;
        uh1 uh1Var = this.f;
        stb stbVar = uh1Var.e;
        p7b p7bVar = uh1Var.c;
        byte b = 1;
        switch (i) {
            case 0:
                view = new j7b(uh1Var.getContext(), 2);
                break;
            case 1:
                View rl1Var = new rl1(uh1Var.getContext(), null);
                rl1Var.setPadding(rl1Var.getPaddingLeft(), ol.M(16.0f), rl1Var.getRight(), ol.M(16.0f));
                view = rl1Var;
                break;
            case 2:
                Context context = viewGroup.getContext();
                int i2 = xtb.a7;
                View fiaVar = new fia(context, xtb.w0(null, i2, false), 0);
                vub.h(i2, null, fiaVar);
                view = fiaVar;
                break;
            case 3:
                g96 g96Var = new g96(uh1Var.getContext(), uh1Var.c, null, false, false);
                g96Var.d.setVisibility(8);
                g96Var.a.setGravity(17);
                g96Var.h.setVisibility(8);
                g96Var.w.setVisibility(8);
                g96Var.setPadding(ol.M(11.0f), 0, ol.M(11.0f), ol.M(24.0f));
                view = g96Var;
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
                view = new i15(uh1Var.getContext());
                break;
            case 6:
                view = new grb(20, stbVar, viewGroup.getContext());
                break;
            case 7:
                view = new tm4(uh1Var.getContext(), 8, (byte) 0);
                break;
            case 8:
                b6 b6Var = new b6(uh1Var.getContext(), (byte) 3);
                TextView textView = new TextView(uh1Var.getContext());
                jg4.u(14.0f, ne2.V(uh1Var.J) ? 2131747952 : 2131747953, 1, textView, null);
                vub.X(textView, xtb.y6, null);
                textView.setGravity(17);
                b6Var.addView(textView, tye.d(-1, -2.0f, 0, 0.0f, 16.0f, 0.0f, 0.0f));
                view = b6Var;
                break;
            case 9:
                ap0 ap0Var = new ap0(uh1Var.getContext(), b);
                ap0Var.a(xtb.v6, xtb.u6);
                view = ap0Var;
                break;
            case 10:
                qqb qqbVar = new qqb(uh1Var.getContext());
                qqbVar.o(R.drawable.msg_gift_premium, pf6.a0("BoostingGetBoostsViaGifts", null, 2131753497, new Object[0]), false);
                qqbVar.s = 64;
                int i3 = xtb.q6;
                qqbVar.g(i3, i3);
                view = qqbVar;
                break;
            case 11:
                view = new l15(uh1Var.getContext());
                break;
            case 12:
                View rl1Var2 = new rl1(uh1Var.getContext(), null);
                rl1Var2.setPadding(rl1Var2.getPaddingLeft(), ol.M(16.0f), rl1Var2.getRight(), ol.M(8.0f));
                view = rl1Var2;
                break;
            case 13:
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = new ScrollSlidingTextTabStrip(p7bVar.getParentActivity(), stbVar);
                uh1Var.f = scrollSlidingTextTabStrip;
                int i4 = xtb.wi;
                int i5 = xtb.vi;
                scrollSlidingTextTabStrip.M = i4;
                scrollSlidingTextTabStrip.N = i5;
                scrollSlidingTextTabStrip.updateColors();
                eu euVar = new eu(this, p7bVar.getParentActivity());
                uh1Var.f.setDelegate(new ls9((Object) this, (byte) 15));
                euVar.addView(uh1Var.f, tye.c(48.0f, -2));
                view = euVar;
                break;
            default:
                h7d.b();
                return null;
        }
        return ny6.h(view, view, -1, -2);
    }
}
