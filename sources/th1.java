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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class th1 extends la {
    public int d = -1;
    public int e = -1;
    public final /* synthetic */ vh1 f;

    public th1(vh1 vh1Var) {
        this.f = vh1Var;
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        return ((uh1) this.f.y.get(pd9Var.b())).b;
    }

    @Override // sc9
    public final int b() {
        return this.f.y.size();
    }

    @Override // sc9
    public final int d(int i) {
        return ((uh1) this.f.y.get(i)).a;
    }

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        vh1 vh1Var;
        int i2;
        int i3 = pd9Var.f;
        if (i3 != 4) {
            if (i3 == 1 || i3 == 12) {
                sl1 sl1Var = (sl1) pd9Var.a;
                sl1Var.setTitle(((uh1) this.f.y.get(i)).c);
                sl1Var.c(false);
                if (pd9Var.f == 12) {
                    sl1Var.setPadding(pl.M(3.0f), sl1Var.getPaddingTop(), sl1Var.getPaddingRight(), sl1Var.getPaddingBottom());
                    return;
                }
                return;
            }
            if (i3 == 0) {
                j7b j7bVar = (j7b) pd9Var.a;
                j7bVar.a(Integer.toString(this.f.d.level), 0, null, qf6.M0(2131753144, null));
                vh1 vh1Var2 = this.f;
                TL_stats.TL_statsPercentValue tL_statsPercentValue = vh1Var2.d.premium_audience;
                if (tL_statsPercentValue != null) {
                    double d = tL_statsPercentValue.total;
                    if (d != 0.0d) {
                        j7bVar.a("≈" + ((int) this.f.d.premium_audience.part), 1, String.format(Locale.US, "%.1f", Float.valueOf((((float) tL_statsPercentValue.part) / ((float) d)) * 100.0f)).concat("%"), qf6.M0(oe2.V(this.f.J) ? 2131746645 : 2131746755, null));
                        j7bVar.a(String.valueOf(this.f.d.boosts), 2, null, qf6.M0(2131753147, null));
                        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.f.d;
                        j7bVar.a(String.valueOf(Math.max(0, tL_premium_boostsStatus.next_level_boosts - tL_premium_boostsStatus.boosts)), 3, null, qf6.M0(2131753142, null));
                        return;
                    }
                }
                j7bVar.a("≈0", 1, "0%", qf6.M0(oe2.V(vh1Var2.J) ? 2131746645 : 2131746755, null));
                j7bVar.a(String.valueOf(this.f.d.boosts), 2, null, qf6.M0(2131753147, null));
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = this.f.d;
                j7bVar.a(String.valueOf(Math.max(0, tL_premium_boostsStatus2.next_level_boosts - tL_premium_boostsStatus2.boosts)), 3, null, qf6.M0(2131753142, null));
                return;
            }
            if (i3 == 5) {
                TL_stories.Boost boost = ((uh1) this.f.y.get(i)).d;
                TLRPC.User X1 = ah7.s1(this.f.b).X1(Long.valueOf(boost.user_id));
                j15 j15Var = (j15) pd9Var.a;
                int i4 = boost.multiplier;
                int i5 = boost.expires;
                j15Var.d(X1, jx2.p(X1), i4 > 1 ? qf6.a0("BoostsExpireOn", null, 2131753146, qf6.r(i5, false)) : qf6.a0("BoostExpireOn", null, 2131753646, qf6.r(i5, false)), !((uh1) this.f.y.get(i)).f);
                j15Var.setStatus(boost);
                j15Var.setAvatarPadding(5);
                return;
            }
            if (i3 == 6) {
                ((grb) pd9Var.a).setText(((uh1) this.f.y.get(i)).c);
                return;
            }
            if (i3 == 9) {
                jn6 jn6Var = (jn6) pd9Var.a;
                vh1 vh1Var3 = this.f;
                if (vh1Var3.E == 0) {
                    jn6Var.b(R.drawable.arrow_more, 5, qf6.G(vh1Var3.s, "BoostingShowMoreBoosts", new Object[0]), false);
                    return;
                } else {
                    jn6Var.b(R.drawable.arrow_more, 5, qf6.G(vh1Var3.x, "BoostingShowMoreGifts", new Object[0]), false);
                    return;
                }
            }
            if (i3 == 3) {
                ((h96) pd9Var.a).setLink(((uh1) this.f.y.get(i)).c);
                return;
            }
            if (i3 == 11) {
                TL_stories.PrepaidGiveaway prepaidGiveaway = ((uh1) this.f.y.get(i)).e;
                m15 m15Var = (m15) pd9Var.a;
                if (prepaidGiveaway instanceof TL_stories.TL_prepaidGiveaway) {
                    m15Var.d(prepaidGiveaway, qf6.G(prepaidGiveaway.quantity, "BoostingTelegramPremiumCountPlural", new Object[0]), qf6.G(prepaidGiveaway.quantity, "BoostingSubscriptionsCountPlural", qf6.G(((TL_stories.TL_prepaidGiveaway) prepaidGiveaway).months, "PrepaidGiveawayMonths", new Object[0])), !r11.f);
                } else if (prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway) {
                    TL_stories.TL_prepaidStarsGiveaway tL_prepaidStarsGiveaway = (TL_stories.TL_prepaidStarsGiveaway) prepaidGiveaway;
                    m15Var.d(prepaidGiveaway, qf6.H(',', "BoostingStarsCountPlural", (int) tL_prepaidStarsGiveaway.stars), qf6.G(tL_prepaidStarsGiveaway.quantity, "AmongWinners", new Object[0]), !r11.f);
                }
                m15Var.setImage(prepaidGiveaway);
                m15Var.setAvatarPadding(5);
                return;
            }
            if (i3 == 13) {
                int i6 = this.d;
                vh1 vh1Var4 = this.f;
                int i7 = vh1Var4.P;
                if (i6 == i7 && this.e == vh1Var4.O) {
                    return;
                }
                this.d = i7;
                this.e = vh1Var4.O;
                vh1Var4.f.f();
                vh1 vh1Var5 = this.f;
                vh1Var5.f.a(0, qf6.G(vh1Var5.P, "BoostingBoostsCount", new Object[0]), null);
                if (ah7.s1(this.f.b).n4.Y1.f && (i2 = (vh1Var = this.f).O) > 0 && i2 != vh1Var.P) {
                    vh1Var.f.a(1, qf6.G(i2, "BoostingGiftsCount", new Object[0]), null);
                }
                vh1 vh1Var6 = this.f;
                vh1Var6.f.setInitialTabId(vh1Var6.E);
                this.f.f.c();
            }
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        View view;
        vh1 vh1Var = this.f;
        stb stbVar = vh1Var.e;
        p7b p7bVar = vh1Var.c;
        byte b = 1;
        switch (i) {
            case 0:
                view = new j7b(vh1Var.getContext(), 2);
                break;
            case 1:
                View sl1Var = new sl1(vh1Var.getContext(), null);
                sl1Var.setPadding(sl1Var.getPaddingLeft(), pl.M(16.0f), sl1Var.getRight(), pl.M(16.0f));
                view = sl1Var;
                break;
            case 2:
                Context context = viewGroup.getContext();
                int i2 = wtb.a7;
                View fiaVar = new fia(context, wtb.w0(null, i2, false), 0);
                uub.h(i2, null, fiaVar);
                view = fiaVar;
                break;
            case 3:
                h96 h96Var = new h96(vh1Var.getContext(), vh1Var.c, null, false, false);
                h96Var.d.setVisibility(8);
                h96Var.a.setGravity(17);
                h96Var.h.setVisibility(8);
                h96Var.w.setVisibility(8);
                h96Var.setPadding(pl.M(11.0f), 0, pl.M(11.0f), pl.M(24.0f));
                view = h96Var;
                break;
            case 4:
                LimitPreviewView limitPreviewView = new LimitPreviewView(vh1Var.getContext(), R.drawable.filled_limit_boost, 0, 0, vh1Var.e);
                limitPreviewView.d0 = true;
                limitPreviewView.setTag(-33024);
                limitPreviewView.setPadding(0, pl.M(20.0f), 0, pl.M(20.0f));
                limitPreviewView.h(vh1Var.d, false);
                view = limitPreviewView;
                break;
            case 5:
                view = new j15(vh1Var.getContext());
                break;
            case 6:
                view = new grb(20, stbVar, viewGroup.getContext());
                break;
            case 7:
                view = new tm4(vh1Var.getContext(), 8, (byte) 0);
                break;
            case 8:
                b6 b6Var = new b6(vh1Var.getContext(), (byte) 3);
                TextView textView = new TextView(vh1Var.getContext());
                en4.u(14.0f, oe2.V(vh1Var.J) ? 2131747952 : 2131747953, 1, textView, null);
                uub.X(textView, wtb.y6, null);
                textView.setGravity(17);
                b6Var.addView(textView, sye.d(-1, -2.0f, 0, 0.0f, 16.0f, 0.0f, 0.0f));
                view = b6Var;
                break;
            case 9:
                bp0 bp0Var = new bp0(vh1Var.getContext(), b);
                bp0Var.a(wtb.v6, wtb.u6);
                view = bp0Var;
                break;
            case 10:
                qqb qqbVar = new qqb(vh1Var.getContext());
                qqbVar.o(R.drawable.msg_gift_premium, qf6.a0("BoostingGetBoostsViaGifts", null, 2131753497, new Object[0]), false);
                qqbVar.s = 64;
                int i3 = wtb.q6;
                qqbVar.g(i3, i3);
                view = qqbVar;
                break;
            case 11:
                view = new m15(vh1Var.getContext());
                break;
            case 12:
                View sl1Var2 = new sl1(vh1Var.getContext(), null);
                sl1Var2.setPadding(sl1Var2.getPaddingLeft(), pl.M(16.0f), sl1Var2.getRight(), pl.M(8.0f));
                view = sl1Var2;
                break;
            case 13:
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = new ScrollSlidingTextTabStrip(p7bVar.getParentActivity(), stbVar);
                vh1Var.f = scrollSlidingTextTabStrip;
                int i4 = wtb.wi;
                int i5 = wtb.vi;
                scrollSlidingTextTabStrip.M = i4;
                scrollSlidingTextTabStrip.N = i5;
                scrollSlidingTextTabStrip.updateColors();
                fu fuVar = new fu(this, p7bVar.getParentActivity());
                vh1Var.f.setDelegate(new ls9((Object) this, (byte) 15));
                fuVar.addView(vh1Var.f, sye.c(48.0f, -2));
                view = fuVar;
                break;
            default:
                h7d.b();
                return null;
        }
        return x07.h(view, view, -1, -2);
    }
}
