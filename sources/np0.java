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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class np0 extends na {
    public final /* synthetic */ up0 d;

    public np0(up0 up0Var) {
        this.d = up0Var;
    }

    @Override // xe9
    public final boolean D(zf9 zf9Var) {
        return ((tp0) this.d.d0.get(zf9Var.b())).b;
    }

    @Override // df9
    public final int b() {
        return this.d.d0.size();
    }

    @Override // df9
    public final int d(int i) {
        return ((tp0) this.d.d0.get(i)).a;
    }

    @Override // df9
    public final void t(zf9 zf9Var, int i) {
        up0 up0Var;
        int i2;
        int i3 = zf9Var.f;
        if (i3 == 4 || i3 == 14 || i3 == 15) {
            return;
        }
        if (i3 == 1 || i3 == 12 || i3 == 16) {
            zl1 zl1Var = (zl1) zf9Var.a;
            zl1Var.setTitle(((tp0) this.d.d0.get(i)).c);
            zl1Var.c(false);
            if (zf9Var.f == 12) {
                zl1Var.setPadding(am.M(3.0f), zl1Var.getPaddingTop(), zl1Var.getPaddingRight(), zl1Var.getPaddingBottom());
                return;
            }
            return;
        }
        if (i3 == 0) {
            w9b w9bVar = (w9b) zf9Var.a;
            w9bVar.a(Integer.toString(this.d.U.level), 0, null, jh6.M0(2131753146, null));
            up0 up0Var2 = this.d;
            TL_stats.TL_statsPercentValue tL_statsPercentValue = up0Var2.U.premium_audience;
            if (tL_statsPercentValue != null) {
                double d = tL_statsPercentValue.total;
                if (d != 0.0d) {
                    w9bVar.a("≈" + ((int) this.d.U.premium_audience.part), 1, String.format(Locale.US, "%.1f", Float.valueOf((((float) tL_statsPercentValue.part) / ((float) d)) * 100.0f)).concat("%"), jh6.M0(ve2.V(this.d.j0) ? 2131746589 : 2131746699, null));
                    w9bVar.a(String.valueOf(this.d.U.boosts), 2, null, jh6.M0(2131753149, null));
                    TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.d.U;
                    w9bVar.a(String.valueOf(Math.max(0, tL_premium_boostsStatus.next_level_boosts - tL_premium_boostsStatus.boosts)), 3, null, jh6.M0(2131753144, null));
                    w9bVar.setPadding(am.M(23.0f), w9bVar.getPaddingTop(), am.M(23.0f), w9bVar.getPaddingBottom());
                    return;
                }
            }
            w9bVar.a("~0", 1, "0%", jh6.M0(ve2.V(up0Var2.j0) ? 2131746589 : 2131746699, null));
            w9bVar.a(String.valueOf(this.d.U.boosts), 2, null, jh6.M0(2131753149, null));
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = this.d.U;
            w9bVar.a(String.valueOf(Math.max(0, tL_premium_boostsStatus2.next_level_boosts - tL_premium_boostsStatus2.boosts)), 3, null, jh6.M0(2131753144, null));
            w9bVar.setPadding(am.M(23.0f), w9bVar.getPaddingTop(), am.M(23.0f), w9bVar.getPaddingBottom());
            return;
        }
        if (i3 == 5) {
            TL_stories.Boost boost = ((tp0) this.d.d0.get(i)).d;
            TLRPC.User X1 = li7.s1(this.d.T).X1(Long.valueOf(boost.user_id));
            b35 b35Var = (b35) zf9Var.a;
            int i4 = boost.multiplier;
            long j = boost.expires;
            b35Var.d(X1, px2.p(X1), i4 > 1 ? jh6.a0("BoostsExpireOn", null, 2131753148, jh6.r(j, false)) : jh6.a0("BoostExpireOn", null, 2131753648, jh6.r(j, false)), !((tp0) this.d.d0.get(i)).f);
            b35Var.setStatus(boost);
            b35Var.setAvatarPadding(5);
            return;
        }
        if (i3 == 6) {
            rtb rtbVar = (rtb) zf9Var.a;
            rtbVar.setText(((tp0) this.d.d0.get(i)).c);
            rtbVar.setTextColor(jwb.r1(0.875f, -1));
            return;
        }
        if (i3 == 9) {
            fp6 fp6Var = (fp6) zf9Var.a;
            up0 up0Var3 = this.d;
            if (up0Var3.e0 == 0) {
                fp6Var.b(R.drawable.arrow_more, 5, jh6.G(up0Var3.a0, "BoostingShowMoreBoosts", new Object[0]), false);
                return;
            } else {
                fp6Var.b(R.drawable.arrow_more, 5, jh6.G(up0Var3.c0, "BoostingShowMoreGifts", new Object[0]), false);
                return;
            }
        }
        if (i3 == 3) {
            ((bb6) zf9Var.a).setLink(((tp0) this.d.d0.get(i)).c);
            return;
        }
        if (i3 == 11) {
            TL_stories.PrepaidGiveaway prepaidGiveaway = ((tp0) this.d.d0.get(i)).e;
            f35 f35Var = (f35) zf9Var.a;
            if (prepaidGiveaway instanceof TL_stories.TL_prepaidGiveaway) {
                f35Var.d(prepaidGiveaway, jh6.G(prepaidGiveaway.quantity, "BoostingTelegramPremiumCountPlural", new Object[0]), jh6.G(prepaidGiveaway.quantity, "BoostingSubscriptionsCountPlural", jh6.G(((TL_stories.TL_prepaidGiveaway) prepaidGiveaway).months, "PrepaidGiveawayMonths", new Object[0])), !r12.f);
            } else if (prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway) {
                TL_stories.TL_prepaidStarsGiveaway tL_prepaidStarsGiveaway = (TL_stories.TL_prepaidStarsGiveaway) prepaidGiveaway;
                f35Var.d(prepaidGiveaway, jh6.H(',', "BoostingStarsCountPlural", (int) tL_prepaidStarsGiveaway.stars), jh6.G(tL_prepaidStarsGiveaway.quantity, "AmongWinners", new Object[0]), !r12.f);
            }
            f35Var.setImage(prepaidGiveaway);
            f35Var.setAvatarPadding(5);
            return;
        }
        if (i3 == 13) {
            if (this.d.W.getTag() == null || ((Integer) this.d.W.getTag()).intValue() != Objects.hash(Integer.valueOf(this.d.p0), Integer.valueOf(this.d.o0))) {
                up0 up0Var4 = this.d;
                up0Var4.W.setTag(Integer.valueOf(Objects.hash(Integer.valueOf(up0Var4.p0), Integer.valueOf(this.d.o0))));
                this.d.W.g();
                up0 up0Var5 = this.d;
                up0Var5.W.a(0, jh6.G(up0Var5.p0, "BoostingBoostsCount", new Object[0]), null);
                if (li7.s1(this.d.T).n4.Y1.f && (i2 = (up0Var = this.d).o0) > 0 && i2 != up0Var.p0) {
                    up0Var.W.a(1, jh6.G(i2, "BoostingGiftsCount", new Object[0]), null);
                }
                up0 up0Var6 = this.d;
                up0Var6.W.setInitialTabId(up0Var6.e0);
                this.d.W.c();
            }
        }
    }

    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        ViewGroup w9bVar;
        View view;
        ewb ewbVar;
        ewb ewbVar2;
        ewb ewbVar3 = null;
        byte b = 0;
        up0 up0Var = this.d;
        switch (i) {
            case 0:
                w9bVar = new w9b(up0Var.getParentActivity(), 2);
                view = w9bVar;
                return xz6.h(view, view, -1, -2);
            case 1:
            case 16:
                zl1 zl1Var = new zl1(up0Var.getParentActivity(), null);
                zl1Var.setPadding(zl1Var.getPaddingLeft(), am.M(16.0f), zl1Var.getRight(), am.M(16.0f));
                view = zl1Var;
                return xz6.h(view, view, -1, -2);
            case 2:
                view = new mka(viewGroup.getContext(), 0, 0);
                return xz6.h(view, view, -1, -2);
            case 3:
                bb6 bb6Var = new bb6(up0Var.getParentActivity(), up0Var, null, false, false);
                bb6Var.d.setVisibility(8);
                bb6Var.a.setGravity(17);
                bb6Var.h.setVisibility(8);
                bb6Var.w.setVisibility(8);
                bb6Var.setPadding(am.M(11.0f), 0, am.M(11.0f), am.M(24.0f));
                view = bb6Var;
                return xz6.h(view, view, -1, -2);
            case 4:
            default:
                t8d.b();
                return null;
            case 5:
                view = new b35(up0Var.getParentActivity());
                return xz6.h(view, view, -1, -2);
            case 6:
                Context context = viewGroup.getContext();
                ewbVar = ((e) up0Var).resourceProvider;
                view = new rtb(20, ewbVar, context);
                return xz6.h(view, view, -1, -2);
            case 7:
                view = new hn4(up0Var.getParentActivity(), 8, (byte) 0);
                return xz6.h(view, view, -1, -2);
            case 8:
                w9bVar = new b6(up0Var.getParentActivity(), (byte) 2);
                TextView textView = new TextView(up0Var.getParentActivity());
                ah4.u(14.0f, ve2.V(up0Var.j0) ? 2131747896 : 2131747897, 1, textView, null);
                hxb.X(textView, jwb.y6, null);
                textView.setGravity(17);
                w9bVar.addView(textView, b1f.d(-1, -2.0f, 0, 0.0f, 16.0f, 0.0f, 0.0f));
                view = w9bVar;
                return xz6.h(view, view, -1, -2);
            case 9:
                mp0 mp0Var = new mp0(up0Var.getParentActivity(), ewbVar3, b);
                mp0Var.a(jwb.v6, jwb.u6);
                view = mp0Var;
                return xz6.h(view, view, -1, -2);
            case 10:
                btb btbVar = new btb(up0Var.getParentActivity());
                btbVar.o(R.drawable.msg_gift_premium, jh6.a0(null, null, 2131753499, new Object[0]), false);
                btbVar.s = 64;
                int i2 = jwb.q6;
                btbVar.g(i2, i2);
                view = btbVar;
                return xz6.h(view, view, -1, -2);
            case 11:
                view = new f35(up0Var.getParentActivity());
                return xz6.h(view, view, -1, -2);
            case 12:
                zl1 zl1Var2 = new zl1(up0Var.getParentActivity(), null);
                zl1Var2.setPadding(zl1Var2.getPaddingLeft(), am.M(16.0f), zl1Var2.getRight(), am.M(8.0f));
                view = zl1Var2;
                return xz6.h(view, view, -1, -2);
            case 13:
                Activity parentActivity = up0Var.getParentActivity();
                ewbVar2 = ((e) up0Var).resourceProvider;
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = new ScrollSlidingTextTabStrip(parentActivity, ewbVar2);
                up0Var.W = scrollSlidingTextTabStrip;
                int i3 = jwb.ui;
                int i4 = jwb.ti;
                scrollSlidingTextTabStrip.M = i3;
                scrollSlidingTextTabStrip.N = i4;
                scrollSlidingTextTabStrip.updateColors();
                up0Var.W.setCompactPills(true);
                f6a f6aVar = new f6a(this, up0Var.getParentActivity());
                up0Var.W.setDelegate(new xhd(this));
                f6aVar.addView(up0Var.W, b1f.c(48.0f, -2));
                view = f6aVar;
                return xz6.h(view, view, -1, -2);
            case 14:
                view = up0Var.p0(up0Var.getParentActivity());
                return xz6.h(view, view, -1, -2);
            case 15:
                vb vbVar = new vb((byte) 1, up0Var.getParentActivity(), this);
                vbVar.setTag(-33024);
                view = vbVar;
                return xz6.h(view, view, -1, -2);
        }
    }
}
