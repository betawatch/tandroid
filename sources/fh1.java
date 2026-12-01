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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class fh1 extends ka {
    public int d = -1;
    public int e = -1;
    public final /* synthetic */ hh1 f;

    public fh1(hh1 hh1Var) {
        this.f = hh1Var;
    }

    @Override // sb9
    public final boolean D(yc9 yc9Var) {
        return ((gh1) this.f.y.get(yc9Var.b())).b;
    }

    @Override // bc9
    public final int b() {
        return this.f.y.size();
    }

    @Override // bc9
    public final int d(int i) {
        return ((gh1) this.f.y.get(i)).a;
    }

    @Override // bc9
    public final void t(yc9 yc9Var, int i) {
        hh1 hh1Var;
        int i2;
        int i3 = yc9Var.f;
        if (i3 != 4) {
            if (i3 == 1 || i3 == 12) {
                el1 el1Var = (el1) yc9Var.a;
                el1Var.setTitle(((gh1) this.f.y.get(i)).c);
                el1Var.c(false);
                if (yc9Var.f == 12) {
                    el1Var.setPadding(gl.M(3.0f), el1Var.getPaddingTop(), el1Var.getPaddingRight(), el1Var.getPaddingBottom());
                    return;
                }
                return;
            }
            if (i3 == 0) {
                p6b p6bVar = (p6b) yc9Var.a;
                p6bVar.a(Integer.toString(this.f.d.level), 0, null, ve6.M0(2131753144, null));
                hh1 hh1Var2 = this.f;
                TL_stats.TL_statsPercentValue tL_statsPercentValue = hh1Var2.d.premium_audience;
                if (tL_statsPercentValue != null) {
                    double d = tL_statsPercentValue.total;
                    if (d != 0.0d) {
                        p6bVar.a("≈" + ((int) this.f.d.premium_audience.part), 1, String.format(Locale.US, "%.1f", Float.valueOf((((float) tL_statsPercentValue.part) / ((float) d)) * 100.0f)).concat("%"), ve6.M0(ae2.V(this.f.J) ? 2131746650 : 2131746760, null));
                        p6bVar.a(String.valueOf(this.f.d.boosts), 2, null, ve6.M0(2131753147, null));
                        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.f.d;
                        p6bVar.a(String.valueOf(Math.max(0, tL_premium_boostsStatus.next_level_boosts - tL_premium_boostsStatus.boosts)), 3, null, ve6.M0(2131753142, null));
                        return;
                    }
                }
                p6bVar.a("≈0", 1, "0%", ve6.M0(ae2.V(hh1Var2.J) ? 2131746650 : 2131746760, null));
                p6bVar.a(String.valueOf(this.f.d.boosts), 2, null, ve6.M0(2131753147, null));
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = this.f.d;
                p6bVar.a(String.valueOf(Math.max(0, tL_premium_boostsStatus2.next_level_boosts - tL_premium_boostsStatus2.boosts)), 3, null, ve6.M0(2131753142, null));
                return;
            }
            if (i3 == 5) {
                TL_stories.Boost boost = ((gh1) this.f.y.get(i)).d;
                TLRPC.User X1 = fg7.s1(this.f.b).X1(Long.valueOf(boost.user_id));
                o05 o05Var = (o05) yc9Var.a;
                int i4 = boost.multiplier;
                int i5 = boost.expires;
                o05Var.d(X1, pw2.p(X1), i4 > 1 ? ve6.a0("BoostsExpireOn", null, 2131753146, ve6.r(i5, false)) : ve6.a0("BoostExpireOn", null, 2131753646, ve6.r(i5, false)), !((gh1) this.f.y.get(i)).f);
                o05Var.setStatus(boost);
                o05Var.setAvatarPadding(5);
                return;
            }
            if (i3 == 6) {
                ((lqb) yc9Var.a).setText(((gh1) this.f.y.get(i)).c);
                return;
            }
            if (i3 == 9) {
                pm6 pm6Var = (pm6) yc9Var.a;
                hh1 hh1Var3 = this.f;
                if (hh1Var3.E == 0) {
                    pm6Var.b(R.drawable.arrow_more, 5, ve6.G(hh1Var3.s, "BoostingShowMoreBoosts", new Object[0]), false);
                    return;
                } else {
                    pm6Var.b(R.drawable.arrow_more, 5, ve6.G(hh1Var3.x, "BoostingShowMoreGifts", new Object[0]), false);
                    return;
                }
            }
            if (i3 == 3) {
                ((m86) yc9Var.a).setLink(((gh1) this.f.y.get(i)).c);
                return;
            }
            if (i3 == 11) {
                TL_stories.PrepaidGiveaway prepaidGiveaway = ((gh1) this.f.y.get(i)).e;
                r05 r05Var = (r05) yc9Var.a;
                if (prepaidGiveaway instanceof TL_stories.TL_prepaidGiveaway) {
                    r05Var.d(prepaidGiveaway, ve6.G(prepaidGiveaway.quantity, "BoostingTelegramPremiumCountPlural", new Object[0]), ve6.G(prepaidGiveaway.quantity, "BoostingSubscriptionsCountPlural", ve6.G(((TL_stories.TL_prepaidGiveaway) prepaidGiveaway).months, "PrepaidGiveawayMonths", new Object[0])), !r11.f);
                } else if (prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway) {
                    TL_stories.TL_prepaidStarsGiveaway tL_prepaidStarsGiveaway = (TL_stories.TL_prepaidStarsGiveaway) prepaidGiveaway;
                    r05Var.d(prepaidGiveaway, ve6.H(',', "BoostingStarsCountPlural", (int) tL_prepaidStarsGiveaway.stars), ve6.G(tL_prepaidStarsGiveaway.quantity, "AmongWinners", new Object[0]), !r11.f);
                }
                r05Var.setImage(prepaidGiveaway);
                r05Var.setAvatarPadding(5);
                return;
            }
            if (i3 == 13) {
                int i6 = this.d;
                hh1 hh1Var4 = this.f;
                int i7 = hh1Var4.P;
                if (i6 == i7 && this.e == hh1Var4.O) {
                    return;
                }
                this.d = i7;
                this.e = hh1Var4.O;
                hh1Var4.f.f();
                hh1 hh1Var5 = this.f;
                hh1Var5.f.a(0, ve6.G(hh1Var5.P, "BoostingBoostsCount", new Object[0]), null);
                if (fg7.s1(this.f.b).l4.X1.f && (i2 = (hh1Var = this.f).O) > 0 && i2 != hh1Var.P) {
                    hh1Var.f.a(1, ve6.G(i2, "BoostingGiftsCount", new Object[0]), null);
                }
                hh1 hh1Var6 = this.f;
                hh1Var6.f.setInitialTabId(hh1Var6.E);
                this.f.f.c();
            }
        }
    }

    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        View view;
        hh1 hh1Var = this.f;
        ysb ysbVar = hh1Var.e;
        v6b v6bVar = hh1Var.c;
        byte b = 1;
        switch (i) {
            case 0:
                view = new p6b(hh1Var.getContext(), 2);
                break;
            case 1:
                View el1Var = new el1(hh1Var.getContext(), null);
                el1Var.setPadding(el1Var.getPaddingLeft(), gl.M(16.0f), el1Var.getRight(), gl.M(16.0f));
                view = el1Var;
                break;
            case 2:
                Context context = viewGroup.getContext();
                int i2 = ctb.a7;
                View ohaVar = new oha(context, ctb.w0(null, i2, false), 0);
                aub.h(i2, null, ohaVar);
                view = ohaVar;
                break;
            case 3:
                m86 m86Var = new m86(hh1Var.getContext(), hh1Var.c, null, false, false);
                m86Var.d.setVisibility(8);
                m86Var.a.setGravity(17);
                m86Var.h.setVisibility(8);
                m86Var.w.setVisibility(8);
                m86Var.setPadding(gl.M(11.0f), 0, gl.M(11.0f), gl.M(24.0f));
                view = m86Var;
                break;
            case 4:
                LimitPreviewView limitPreviewView = new LimitPreviewView(hh1Var.getContext(), R.drawable.filled_limit_boost, 0, 0, hh1Var.e);
                limitPreviewView.d0 = true;
                limitPreviewView.setTag(-33024);
                limitPreviewView.setPadding(0, gl.M(20.0f), 0, gl.M(20.0f));
                limitPreviewView.h(hh1Var.d, false);
                view = limitPreviewView;
                break;
            case 5:
                view = new o05(hh1Var.getContext());
                break;
            case 6:
                view = new lqb(20, ysbVar, viewGroup.getContext());
                break;
            case 7:
                view = new zl4(hh1Var.getContext(), 8, (byte) 0);
                break;
            case 8:
                b6 b6Var = new b6(hh1Var.getContext(), (byte) 3);
                TextView textView = new TextView(hh1Var.getContext());
                of4.v(14.0f, ae2.V(hh1Var.J) ? 2131747957 : 2131747958, 1, textView, null);
                aub.X(textView, ctb.y6, null);
                textView.setGravity(17);
                b6Var.addView(textView, uxe.d(-1, -2.0f, 0, 0.0f, 16.0f, 0.0f, 0.0f));
                view = b6Var;
                break;
            case 9:
                oo0 oo0Var = new oo0(hh1Var.getContext(), b);
                oo0Var.a(ctb.v6, ctb.u6);
                view = oo0Var;
                break;
            case 10:
                vpb vpbVar = new vpb(hh1Var.getContext());
                vpbVar.o(R.drawable.msg_gift_premium, ve6.a0("BoostingGetBoostsViaGifts", null, 2131753497, new Object[0]), false);
                vpbVar.s = 64;
                int i3 = ctb.q6;
                vpbVar.g(i3, i3);
                view = vpbVar;
                break;
            case 11:
                view = new r05(hh1Var.getContext());
                break;
            case 12:
                View el1Var2 = new el1(hh1Var.getContext(), null);
                el1Var2.setPadding(el1Var2.getPaddingLeft(), gl.M(16.0f), el1Var2.getRight(), gl.M(8.0f));
                view = el1Var2;
                break;
            case 13:
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = new ScrollSlidingTextTabStrip(v6bVar.getParentActivity(), ysbVar);
                hh1Var.f = scrollSlidingTextTabStrip;
                int i4 = ctb.wi;
                int i5 = ctb.vi;
                scrollSlidingTextTabStrip.M = i4;
                scrollSlidingTextTabStrip.N = i5;
                scrollSlidingTextTabStrip.updateColors();
                rt rtVar = new rt(this, v6bVar.getParentActivity());
                hh1Var.f.setDelegate(new tr9((Object) this, (byte) 15));
                rtVar.addView(hh1Var.f, uxe.c(48.0f, -2));
                view = rtVar;
                break;
            default:
                s5d.b();
                return null;
        }
        return sw6.h(view, view, -1, -2);
    }
}
