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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class dq0 extends oa {
    public final /* synthetic */ kq0 d;

    public dq0(kq0 kq0Var) {
        this.d = kq0Var;
    }

    @Override // an9
    public final boolean D(co9 co9Var) {
        return ((jq0) this.d.g0.get(co9Var.b())).b;
    }

    @Override // gn9
    public final int b() {
        return this.d.g0.size();
    }

    @Override // gn9
    public final int d(int i) {
        return ((jq0) this.d.g0.get(i)).a;
    }

    @Override // gn9
    public final void t(co9 co9Var, int i) {
        kq0 kq0Var;
        int i2;
        int i3 = co9Var.f;
        if (i3 == 4 || i3 == 14 || i3 == 15) {
            return;
        }
        if (i3 == 1 || i3 == 12 || i3 == 16) {
            ym1 ym1Var = (ym1) co9Var.a;
            ym1Var.setTitle(((jq0) this.d.g0.get(i)).c);
            ym1Var.c(false);
            if (co9Var.f == 12) {
                ym1Var.setPadding(cm.M(3.0f), ym1Var.getPaddingTop(), ym1Var.getPaddingRight(), ym1Var.getPaddingBottom());
                return;
            }
            return;
        }
        if (i3 == 0) {
            ijb ijbVar = (ijb) co9Var.a;
            ijbVar.a(Integer.toString(this.d.X.level), 0, null, on6.M0(2131753146, null));
            kq0 kq0Var2 = this.d;
            TL_stats.TL_statsPercentValue tL_statsPercentValue = kq0Var2.X.premium_audience;
            if (tL_statsPercentValue != null) {
                double d = tL_statsPercentValue.total;
                if (d != 0.0d) {
                    ijbVar.a("≈" + ((int) this.d.X.premium_audience.part), 1, String.format(Locale.US, "%.1f", Float.valueOf((((float) tL_statsPercentValue.part) / ((float) d)) * 100.0f)).concat("%"), on6.M0(dg2.V(this.d.m0) ? 2131746537 : 2131746647, null));
                    ijbVar.a(String.valueOf(this.d.X.boosts), 2, null, on6.M0(2131753149, null));
                    TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.d.X;
                    ijbVar.a(String.valueOf(Math.max(0, tL_premium_boostsStatus.next_level_boosts - tL_premium_boostsStatus.boosts)), 3, null, on6.M0(2131753144, null));
                    ijbVar.setPadding(cm.M(23.0f), ijbVar.getPaddingTop(), cm.M(23.0f), ijbVar.getPaddingBottom());
                    return;
                }
            }
            ijbVar.a("~0", 1, "0%", on6.M0(dg2.V(kq0Var2.m0) ? 2131746537 : 2131746647, null));
            ijbVar.a(String.valueOf(this.d.X.boosts), 2, null, on6.M0(2131753149, null));
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = this.d.X;
            ijbVar.a(String.valueOf(Math.max(0, tL_premium_boostsStatus2.next_level_boosts - tL_premium_boostsStatus2.boosts)), 3, null, on6.M0(2131753144, null));
            ijbVar.setPadding(cm.M(23.0f), ijbVar.getPaddingTop(), cm.M(23.0f), ijbVar.getPaddingBottom());
            return;
        }
        if (i3 == 5) {
            TL_stories.Boost boost = ((jq0) this.d.g0.get(i)).d;
            TLRPC.User X1 = ep7.s1(this.d.W).X1(Long.valueOf(boost.user_id));
            v75 v75Var = (v75) co9Var.a;
            int i4 = boost.multiplier;
            long j = boost.expires;
            v75Var.d(X1, gz2.p(X1), i4 > 1 ? on6.a0("BoostsExpireOn", null, 2131753148, on6.r(j, false)) : on6.a0("BoostExpireOn", null, 2131753648, on6.r(j, false)), !((jq0) this.d.g0.get(i)).f);
            v75Var.setStatus(boost);
            v75Var.setAvatarPadding(5);
            return;
        }
        if (i3 == 6) {
            r3c r3cVar = (r3c) co9Var.a;
            r3cVar.setText(((jq0) this.d.g0.get(i)).c);
            r3cVar.setTextColor(j6c.p1(0.875f, -1));
            return;
        }
        if (i3 == 9) {
            lv6 lv6Var = (lv6) co9Var.a;
            kq0 kq0Var3 = this.d;
            if (kq0Var3.h0 == 0) {
                lv6Var.b(R.drawable.arrow_more, 5, on6.G(kq0Var3.d0, "BoostingShowMoreBoosts", new Object[0]), false);
                return;
            } else {
                lv6Var.b(R.drawable.arrow_more, 5, on6.G(kq0Var3.f0, "BoostingShowMoreGifts", new Object[0]), false);
                return;
            }
        }
        if (i3 == 3) {
            ((gh6) co9Var.a).setLink(((jq0) this.d.g0.get(i)).c);
            return;
        }
        if (i3 == 11) {
            TL_stories.PrepaidGiveaway prepaidGiveaway = ((jq0) this.d.g0.get(i)).e;
            y75 y75Var = (y75) co9Var.a;
            if (prepaidGiveaway instanceof TL_stories.TL_prepaidGiveaway) {
                y75Var.d(prepaidGiveaway, on6.G(prepaidGiveaway.quantity, "BoostingTelegramPremiumCountPlural", new Object[0]), on6.G(prepaidGiveaway.quantity, "BoostingSubscriptionsCountPlural", on6.G(((TL_stories.TL_prepaidGiveaway) prepaidGiveaway).months, "PrepaidGiveawayMonths", new Object[0])), !r12.f);
            } else if (prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway) {
                TL_stories.TL_prepaidStarsGiveaway tL_prepaidStarsGiveaway = (TL_stories.TL_prepaidStarsGiveaway) prepaidGiveaway;
                y75Var.d(prepaidGiveaway, on6.H(',', "BoostingStarsCountPlural", (int) tL_prepaidStarsGiveaway.stars), on6.G(tL_prepaidStarsGiveaway.quantity, "AmongWinners", new Object[0]), !r12.f);
            }
            y75Var.setImage(prepaidGiveaway);
            y75Var.setAvatarPadding(5);
            return;
        }
        if (i3 == 13) {
            if (this.d.Z.getTag() == null || ((Integer) this.d.Z.getTag()).intValue() != Objects.hash(Integer.valueOf(this.d.s0), Integer.valueOf(this.d.r0))) {
                kq0 kq0Var4 = this.d;
                kq0Var4.Z.setTag(Integer.valueOf(Objects.hash(Integer.valueOf(kq0Var4.s0), Integer.valueOf(this.d.r0))));
                this.d.Z.g();
                kq0 kq0Var5 = this.d;
                kq0Var5.Z.a(0, on6.G(kq0Var5.s0, "BoostingBoostsCount", new Object[0]), null);
                if (ep7.s1(this.d.W).q4.Y1.f && (i2 = (kq0Var = this.d).r0) > 0 && i2 != kq0Var.s0) {
                    kq0Var.Z.a(1, on6.G(i2, "BoostingGiftsCount", new Object[0]), null);
                }
                kq0 kq0Var6 = this.d;
                kq0Var6.Z.setInitialTabId(kq0Var6.h0);
                this.d.Z.c();
            }
        }
    }

    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        ViewGroup ijbVar;
        View view;
        f6c f6cVar;
        f6c f6cVar2;
        f6c f6cVar3 = null;
        byte b = 0;
        kq0 kq0Var = this.d;
        switch (i) {
            case 0:
                ijbVar = new ijb(kq0Var.getParentActivity(), 2);
                view = ijbVar;
                return ny6.g(view, view, -1, -2);
            case 1:
            case 16:
                ym1 ym1Var = new ym1(kq0Var.getParentActivity(), null);
                ym1Var.setPadding(ym1Var.getPaddingLeft(), cm.M(16.0f), ym1Var.getRight(), cm.M(16.0f));
                view = ym1Var;
                return ny6.g(view, view, -1, -2);
            case 2:
                view = new aua(viewGroup.getContext(), 0, 0);
                return ny6.g(view, view, -1, -2);
            case 3:
                gh6 gh6Var = new gh6(kq0Var.getParentActivity(), kq0Var, null, false, false);
                gh6Var.d.setVisibility(8);
                gh6Var.a.setGravity(17);
                gh6Var.h.setVisibility(8);
                gh6Var.w.setVisibility(8);
                gh6Var.setPadding(cm.M(11.0f), 0, cm.M(11.0f), cm.M(24.0f));
                view = gh6Var;
                return ny6.g(view, view, -1, -2);
            case 4:
            default:
                hpd.a();
                return null;
            case 5:
                view = new v75(kq0Var.getParentActivity());
                return ny6.g(view, view, -1, -2);
            case 6:
                Context context = viewGroup.getContext();
                f6cVar = ((e) kq0Var).resourceProvider;
                view = new r3c(20, f6cVar, context);
                return ny6.g(view, view, -1, -2);
            case 7:
                view = new qr4(kq0Var.getParentActivity(), 8, (byte) 0);
                return ny6.g(view, view, -1, -2);
            case 8:
                ijbVar = new b6(kq0Var.getParentActivity(), (byte) 2);
                TextView textView = new TextView(kq0Var.getParentActivity());
                nk4.u(14.0f, dg2.V(kq0Var.m0) ? 2131747844 : 2131747845, 1, textView, null);
                m7c.X(textView, j6c.s6, null);
                textView.setGravity(17);
                ijbVar.addView(textView, zdf.d(-1, -2.0f, 0, 0.0f, 16.0f, 0.0f, 0.0f));
                view = ijbVar;
                return ny6.g(view, view, -1, -2);
            case 9:
                cq0 cq0Var = new cq0(kq0Var.getParentActivity(), f6cVar3, b);
                cq0Var.a(j6c.p6, j6c.o6);
                view = cq0Var;
                return ny6.g(view, view, -1, -2);
            case 10:
                b3c b3cVar = new b3c(kq0Var.getParentActivity());
                b3cVar.o(R.drawable.msg_gift_premium, on6.a0(null, null, 2131753499, new Object[0]), false);
                b3cVar.s = 64;
                int i2 = j6c.k6;
                b3cVar.g(i2, i2);
                view = b3cVar;
                return ny6.g(view, view, -1, -2);
            case 11:
                view = new y75(kq0Var.getParentActivity());
                return ny6.g(view, view, -1, -2);
            case 12:
                ym1 ym1Var2 = new ym1(kq0Var.getParentActivity(), null);
                ym1Var2.setPadding(ym1Var2.getPaddingLeft(), cm.M(16.0f), ym1Var2.getRight(), cm.M(8.0f));
                view = ym1Var2;
                return ny6.g(view, view, -1, -2);
            case 13:
                Activity parentActivity = kq0Var.getParentActivity();
                f6cVar2 = ((e) kq0Var).resourceProvider;
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = new ScrollSlidingTextTabStrip(parentActivity, f6cVar2);
                kq0Var.Z = scrollSlidingTextTabStrip;
                int i3 = j6c.oi;
                int i4 = j6c.ni;
                scrollSlidingTextTabStrip.P = i3;
                scrollSlidingTextTabStrip.Q = i4;
                scrollSlidingTextTabStrip.updateColors();
                kq0Var.Z.setCompactPills(true);
                gfa gfaVar = new gfa(this, kq0Var.getParentActivity());
                kq0Var.Z.setDelegate(new sud((Object) this, (byte) 11));
                gfaVar.addView(kq0Var.Z, zdf.c(48.0f, -2));
                view = gfaVar;
                return ny6.g(view, view, -1, -2);
            case 14:
                view = kq0Var.v0(kq0Var.getParentActivity());
                return ny6.g(view, view, -1, -2);
            case 15:
                wb wbVar = new wb((byte) 1, kq0Var.getParentActivity(), this);
                wbVar.setTag(-33024);
                view = wbVar;
                return ny6.g(view, view, -1, -2);
        }
    }
}
