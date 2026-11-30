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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class tg1 extends ka {
    public int d = -1;
    public int e = -1;
    public final /* synthetic */ vg1 f;

    public tg1(vg1 vg1Var) {
        this.f = vg1Var;
    }

    @Override // k99
    public final boolean D(na9 na9Var) {
        return ((ug1) this.f.y.get(na9Var.b())).b;
    }

    @Override // r99
    public final int b() {
        return this.f.y.size();
    }

    @Override // r99
    public final int d(int i) {
        return ((ug1) this.f.y.get(i)).a;
    }

    @Override // r99
    public final void t(na9 na9Var, int i) {
        vg1 vg1Var;
        int i2;
        int i3 = na9Var.f;
        if (i3 != 4) {
            if (i3 == 1 || i3 == 12) {
                sk1 sk1Var = (sk1) na9Var.a;
                sk1Var.setTitle(((ug1) this.f.y.get(i)).c);
                sk1Var.c(false);
                if (na9Var.f == 12) {
                    sk1Var.setPadding(gl.M(3.0f), sk1Var.getPaddingTop(), sk1Var.getPaddingRight(), sk1Var.getPaddingBottom());
                    return;
                }
                return;
            }
            if (i3 == 0) {
                e4b e4bVar = (e4b) na9Var.a;
                e4bVar.a(Integer.toString(this.f.d.level), 0, null, sc6.M0(2131753144, null));
                vg1 vg1Var2 = this.f;
                TL_stats.TL_statsPercentValue tL_statsPercentValue = vg1Var2.d.premium_audience;
                if (tL_statsPercentValue != null) {
                    double d = tL_statsPercentValue.total;
                    if (d != 0.0d) {
                        e4bVar.a("≈" + ((int) this.f.d.premium_audience.part), 1, String.format(Locale.US, "%.1f", Float.valueOf((((float) tL_statsPercentValue.part) / ((float) d)) * 100.0f)).concat("%"), sc6.M0(fd2.V(this.f.J) ? 2131746650 : 2131746760, null));
                        e4bVar.a(String.valueOf(this.f.d.boosts), 2, null, sc6.M0(2131753147, null));
                        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.f.d;
                        e4bVar.a(String.valueOf(Math.max(0, tL_premium_boostsStatus.next_level_boosts - tL_premium_boostsStatus.boosts)), 3, null, sc6.M0(2131753142, null));
                        return;
                    }
                }
                e4bVar.a("≈0", 1, "0%", sc6.M0(fd2.V(vg1Var2.J) ? 2131746650 : 2131746760, null));
                e4bVar.a(String.valueOf(this.f.d.boosts), 2, null, sc6.M0(2131753147, null));
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = this.f.d;
                e4bVar.a(String.valueOf(Math.max(0, tL_premium_boostsStatus2.next_level_boosts - tL_premium_boostsStatus2.boosts)), 3, null, sc6.M0(2131753142, null));
                return;
            }
            if (i3 == 5) {
                TL_stories.Boost boost = ((ug1) this.f.y.get(i)).d;
                TLRPC.User X1 = ce7.s1(this.f.b).X1(Long.valueOf(boost.user_id));
                wy4 wy4Var = (wy4) na9Var.a;
                int i4 = boost.multiplier;
                int i5 = boost.expires;
                wy4Var.d(X1, uv2.p(X1), i4 > 1 ? sc6.a0("BoostsExpireOn", null, 2131753146, sc6.r(i5, false)) : sc6.a0("BoostExpireOn", null, 2131753646, sc6.r(i5, false)), !((ug1) this.f.y.get(i)).f);
                wy4Var.setStatus(boost);
                wy4Var.setAvatarPadding(5);
                return;
            }
            if (i3 == 6) {
                ((xnb) na9Var.a).setText(((ug1) this.f.y.get(i)).c);
                return;
            }
            if (i3 == 9) {
                nk6 nk6Var = (nk6) na9Var.a;
                vg1 vg1Var3 = this.f;
                if (vg1Var3.E == 0) {
                    nk6Var.b(R.drawable.arrow_more, 5, sc6.G(vg1Var3.s, "BoostingShowMoreBoosts", new Object[0]), false);
                    return;
                } else {
                    nk6Var.b(R.drawable.arrow_more, 5, sc6.G(vg1Var3.x, "BoostingShowMoreGifts", new Object[0]), false);
                    return;
                }
            }
            if (i3 == 3) {
                ((l66) na9Var.a).setLink(((ug1) this.f.y.get(i)).c);
                return;
            }
            if (i3 == 11) {
                TL_stories.PrepaidGiveaway prepaidGiveaway = ((ug1) this.f.y.get(i)).e;
                zy4 zy4Var = (zy4) na9Var.a;
                if (prepaidGiveaway instanceof TL_stories.TL_prepaidGiveaway) {
                    zy4Var.d(prepaidGiveaway, sc6.G(prepaidGiveaway.quantity, "BoostingTelegramPremiumCountPlural", new Object[0]), sc6.G(prepaidGiveaway.quantity, "BoostingSubscriptionsCountPlural", sc6.G(((TL_stories.TL_prepaidGiveaway) prepaidGiveaway).months, "PrepaidGiveawayMonths", new Object[0])), !r11.f);
                } else if (prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway) {
                    TL_stories.TL_prepaidStarsGiveaway tL_prepaidStarsGiveaway = (TL_stories.TL_prepaidStarsGiveaway) prepaidGiveaway;
                    zy4Var.d(prepaidGiveaway, sc6.H(',', "BoostingStarsCountPlural", (int) tL_prepaidStarsGiveaway.stars), sc6.G(tL_prepaidStarsGiveaway.quantity, "AmongWinners", new Object[0]), !r11.f);
                }
                zy4Var.setImage(prepaidGiveaway);
                zy4Var.setAvatarPadding(5);
                return;
            }
            if (i3 == 13) {
                int i6 = this.d;
                vg1 vg1Var4 = this.f;
                int i7 = vg1Var4.P;
                if (i6 == i7 && this.e == vg1Var4.O) {
                    return;
                }
                this.d = i7;
                this.e = vg1Var4.O;
                vg1Var4.f.f();
                vg1 vg1Var5 = this.f;
                vg1Var5.f.a(0, sc6.G(vg1Var5.P, "BoostingBoostsCount", new Object[0]), null);
                if (ce7.s1(this.f.b).l4.W1.f && (i2 = (vg1Var = this.f).O) > 0 && i2 != vg1Var.P) {
                    vg1Var.f.a(1, sc6.G(i2, "BoostingGiftsCount", new Object[0]), null);
                }
                vg1 vg1Var6 = this.f;
                vg1Var6.f.setInitialTabId(vg1Var6.E);
                this.f.f.c();
            }
        }
    }

    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        View view;
        vg1 vg1Var = this.f;
        kqb kqbVar = vg1Var.e;
        k4b k4bVar = vg1Var.c;
        byte b = 1;
        switch (i) {
            case 0:
                view = new e4b(vg1Var.getContext(), 2);
                break;
            case 1:
                View sk1Var = new sk1(vg1Var.getContext(), null);
                sk1Var.setPadding(sk1Var.getPaddingLeft(), gl.M(16.0f), sk1Var.getRight(), gl.M(16.0f));
                view = sk1Var;
                break;
            case 2:
                Context context = viewGroup.getContext();
                int i2 = pqb.a7;
                View efaVar = new efa(context, pqb.w0(null, i2, false), 0);
                nrb.h(i2, null, efaVar);
                view = efaVar;
                break;
            case 3:
                l66 l66Var = new l66(vg1Var.getContext(), vg1Var.c, null, false, false);
                l66Var.d.setVisibility(8);
                l66Var.a.setGravity(17);
                l66Var.h.setVisibility(8);
                l66Var.w.setVisibility(8);
                l66Var.setPadding(gl.M(11.0f), 0, gl.M(11.0f), gl.M(24.0f));
                view = l66Var;
                break;
            case 4:
                LimitPreviewView limitPreviewView = new LimitPreviewView(vg1Var.getContext(), R.drawable.filled_limit_boost, 0, 0, vg1Var.e);
                limitPreviewView.d0 = true;
                limitPreviewView.setTag(-33024);
                limitPreviewView.setPadding(0, gl.M(20.0f), 0, gl.M(20.0f));
                limitPreviewView.h(vg1Var.d, false);
                view = limitPreviewView;
                break;
            case 5:
                view = new wy4(vg1Var.getContext());
                break;
            case 6:
                view = new xnb(20, kqbVar, viewGroup.getContext());
                break;
            case 7:
                view = new wk4(vg1Var.getContext(), 8, (byte) 0);
                break;
            case 8:
                b6 b6Var = new b6(vg1Var.getContext(), (byte) 3);
                TextView textView = new TextView(vg1Var.getContext());
                me4.u(14.0f, fd2.V(vg1Var.J) ? 2131747957 : 2131747958, 1, textView, null);
                nrb.X(textView, pqb.y6, null);
                textView.setGravity(17);
                b6Var.addView(textView, que.d(-1, -2.0f, 0, 0.0f, 16.0f, 0.0f, 0.0f));
                view = b6Var;
                break;
            case 9:
                do0 do0Var = new do0(vg1Var.getContext(), b);
                do0Var.a(pqb.v6, pqb.u6);
                view = do0Var;
                break;
            case 10:
                hnb hnbVar = new hnb(vg1Var.getContext());
                hnbVar.o(R.drawable.msg_gift_premium, sc6.a0("BoostingGetBoostsViaGifts", null, 2131753497, new Object[0]), false);
                hnbVar.s = 64;
                int i3 = pqb.q6;
                hnbVar.g(i3, i3);
                view = hnbVar;
                break;
            case 11:
                view = new zy4(vg1Var.getContext());
                break;
            case 12:
                View sk1Var2 = new sk1(vg1Var.getContext(), null);
                sk1Var2.setPadding(sk1Var2.getPaddingLeft(), gl.M(16.0f), sk1Var2.getRight(), gl.M(8.0f));
                view = sk1Var2;
                break;
            case 13:
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = new ScrollSlidingTextTabStrip(k4bVar.getParentActivity(), kqbVar);
                vg1Var.f = scrollSlidingTextTabStrip;
                int i4 = pqb.wi;
                int i5 = pqb.vi;
                scrollSlidingTextTabStrip.M = i4;
                scrollSlidingTextTabStrip.N = i5;
                scrollSlidingTextTabStrip.updateColors();
                st stVar = new st(this, k4bVar.getParentActivity());
                vg1Var.f.setDelegate(new kp9((Object) this, (byte) 15));
                stVar.addView(vg1Var.f, que.c(48.0f, -2));
                view = stVar;
                break;
            default:
                m6d.a();
                return null;
        }
        return uv6.h(view, view, -1, -2);
    }
}
