// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.Locale;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Components.Premium.LimitPreviewView;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class pj1 extends oa {
    public int d = -1;
    public int e = -1;
    public final /* synthetic */ rj1 f;

    public pj1(rj1 rj1Var) {
        this.f = rj1Var;
    }

    @Override // no9
    public final boolean D(pp9 pp9Var) {
        return ((qj1) this.f.y.get(pp9Var.b())).b;
    }

    @Override // to9
    public final int b() {
        return this.f.y.size();
    }

    @Override // to9
    public final int d(int i) {
        return ((qj1) this.f.y.get(i)).a;
    }

    @Override // to9
    public final void t(pp9 pp9Var, int i) {
        rj1 rj1Var;
        int i2;
        int i3 = pp9Var.f;
        if (i3 != 4) {
            if (i3 == 1 || i3 == 12) {
                qn1 qn1Var = (qn1) pp9Var.a;
                qn1Var.setTitle(((qj1) this.f.y.get(i)).c);
                qn1Var.c(false);
                if (pp9Var.f == 12) {
                    qn1Var.setPadding(an.M(3.0f), qn1Var.getPaddingTop(), qn1Var.getPaddingRight(), qn1Var.getPaddingBottom());
                    return;
                }
                return;
            }
            if (i3 == 0) {
                zkb zkbVar = (zkb) pp9Var.a;
                zkbVar.a(Integer.toString(this.f.d.level), 0, null, qo6.M0(2131753114, null));
                rj1 rj1Var2 = this.f;
                l9c l9cVar = rj1Var2.d.premium_audience;
                if (l9cVar != null) {
                    double d = l9cVar.total;
                    if (d != 0.0d) {
                        zkbVar.a("≈" + ((int) this.f.d.premium_audience.part), 1, String.format(Locale.US, "%.1f", Float.valueOf((((float) l9cVar.part) / ((float) d)) * 100.0f)).concat("%"), qo6.M0(yg2.V(this.f.M) ? 2131746495 : 2131746605, null));
                        zkbVar.a(String.valueOf(this.f.d.boosts), 2, null, qo6.M0(2131753117, null));
                        opc opcVar = this.f.d;
                        zkbVar.a(String.valueOf(Math.max(0, opcVar.next_level_boosts - opcVar.boosts)), 3, null, qo6.M0(2131753112, null));
                        return;
                    }
                }
                zkbVar.a("≈0", 1, "0%", qo6.M0(yg2.V(rj1Var2.M) ? 2131746495 : 2131746605, null));
                zkbVar.a(String.valueOf(this.f.d.boosts), 2, null, qo6.M0(2131753117, null));
                opc opcVar2 = this.f.d;
                zkbVar.a(String.valueOf(Math.max(0, opcVar2.next_level_boosts - opcVar2.boosts)), 3, null, qo6.M0(2131753112, null));
                return;
            }
            if (i3 == 5) {
                TL_stories.Boost boost = ((qj1) this.f.y.get(i)).d;
                TLRPC.User b2 = kq7.w1(this.f.b).b2(Long.valueOf(boost.user_id));
                y85 y85Var = (y85) pp9Var.a;
                int i4 = boost.multiplier;
                int i5 = boost.expires;
                y85Var.d(b2, b03.p(b2), i4 > 1 ? qo6.a0("BoostsExpireOn", null, 2131753116, qo6.r(i5, false)) : qo6.a0("BoostExpireOn", null, 2131753616, qo6.r(i5, false)), !((qj1) this.f.y.get(i)).f);
                y85Var.setStatus(boost);
                y85Var.setAvatarPadding(5);
                return;
            }
            if (i3 == 6) {
                ((xod) pp9Var.a).setText(((qj1) this.f.y.get(i)).c);
                return;
            }
            if (i3 == 9) {
                ow6 ow6Var = (ow6) pp9Var.a;
                rj1 rj1Var3 = this.f;
                if (rj1Var3.H == 0) {
                    ow6Var.b(R.drawable.arrow_more, 5, qo6.G(rj1Var3.s, "BoostingShowMoreBoosts", new Object[0]), false);
                    return;
                } else {
                    ow6Var.b(R.drawable.arrow_more, 5, qo6.G(rj1Var3.x, "BoostingShowMoreGifts", new Object[0]), false);
                    return;
                }
            }
            if (i3 == 3) {
                ((ji6) pp9Var.a).setLink(((qj1) this.f.y.get(i)).c);
                return;
            }
            if (i3 == 11) {
                TL_stories.PrepaidGiveaway prepaidGiveaway = ((qj1) this.f.y.get(i)).e;
                b95 b95Var = (b95) pp9Var.a;
                if (prepaidGiveaway instanceof TL_stories.TL_prepaidGiveaway) {
                    b95Var.d(prepaidGiveaway, qo6.G(prepaidGiveaway.quantity, "BoostingTelegramPremiumCountPlural", new Object[0]), qo6.G(prepaidGiveaway.quantity, "BoostingSubscriptionsCountPlural", qo6.G(((TL_stories.TL_prepaidGiveaway) prepaidGiveaway).months, "PrepaidGiveawayMonths", new Object[0])), !r11.f);
                } else if (prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway) {
                    TL_stories.TL_prepaidStarsGiveaway tL_prepaidStarsGiveaway = (TL_stories.TL_prepaidStarsGiveaway) prepaidGiveaway;
                    b95Var.d(prepaidGiveaway, qo6.H(',', "BoostingStarsCountPlural", (int) tL_prepaidStarsGiveaway.stars), qo6.G(tL_prepaidStarsGiveaway.quantity, "AmongWinners", new Object[0]), !r11.f);
                }
                b95Var.setImage(prepaidGiveaway);
                b95Var.setAvatarPadding(5);
                return;
            }
            if (i3 == 13) {
                int i6 = this.d;
                rj1 rj1Var4 = this.f;
                int i7 = rj1Var4.S;
                if (i6 == i7 && this.e == rj1Var4.R) {
                    return;
                }
                this.d = i7;
                this.e = rj1Var4.R;
                rj1Var4.f.g();
                rj1 rj1Var5 = this.f;
                rj1Var5.f.a(0, qo6.G(rj1Var5.S, "BoostingBoostsCount", new Object[0]), null);
                if (kq7.w1(this.f.b).r4.f2.f && (i2 = (rj1Var = this.f).R) > 0 && i2 != rj1Var.S) {
                    rj1Var.f.a(1, qo6.G(i2, "BoostingGiftsCount", new Object[0]), null);
                }
                rj1 rj1Var6 = this.f;
                rj1Var6.f.setInitialTabId(rj1Var6.H);
                this.f.f.c();
            }
        }
    }

    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        View view;
        rj1 rj1Var = this.f;
        krd krdVar = rj1Var.e;
        elb elbVar = rj1Var.c;
        byte b = 17;
        byte b2 = 1;
        krd krdVar2 = null;
        switch (i) {
            case 0:
                view = new zkb(rj1Var.getContext(), 2);
                break;
            case 1:
                View qn1Var = new qn1(rj1Var.getContext(), null);
                qn1Var.setPadding(qn1Var.getPaddingLeft(), an.M(16.0f), qn1Var.getRight(), an.M(16.0f));
                view = qn1Var;
                break;
            case 2:
                Context context = viewGroup.getContext();
                int i2 = ord.U6;
                View ivaVar = new iva(context, ord.v0(null, i2, false), 0);
                qsd.h(i2, null, ivaVar);
                view = ivaVar;
                break;
            case 3:
                ji6 ji6Var = new ji6(rj1Var.getContext(), rj1Var.c, null, false, false);
                ji6Var.d.setVisibility(8);
                ji6Var.a.setGravity(17);
                ji6Var.h.setVisibility(8);
                ji6Var.w.setVisibility(8);
                ji6Var.setPadding(an.M(11.0f), 0, an.M(11.0f), an.M(24.0f));
                view = ji6Var;
                break;
            case 4:
                LimitPreviewView limitPreviewView = new LimitPreviewView(rj1Var.getContext(), R.drawable.filled_limit_boost, 0, 0, rj1Var.e);
                limitPreviewView.g0 = true;
                limitPreviewView.setTag(-33024);
                limitPreviewView.setPadding(0, an.M(20.0f), 0, an.M(20.0f));
                limitPreviewView.h(rj1Var.d, false);
                view = limitPreviewView;
                break;
            case 5:
                view = new y85(rj1Var.getContext());
                break;
            case 6:
                view = new xod(20, krdVar, viewGroup.getContext());
                break;
            case 7:
                view = new os4(rj1Var.getContext(), 8, (byte) 0);
                break;
            case 8:
                b6 b6Var = new b6(rj1Var.getContext(), (byte) 4);
                TextView textView = new TextView(rj1Var.getContext());
                kl4.u(14.0f, yg2.V(rj1Var.M) ? 2131747803 : 2131747804, 1, textView, null);
                qsd.X(textView, ord.s6, null);
                textView.setGravity(17);
                b6Var.addView(textView, tzg.d(-1, -2.0f, 0, 0.0f, 16.0f, 0.0f, 0.0f));
                view = b6Var;
                break;
            case 9:
                yq0 yq0Var = new yq0(rj1Var.getContext(), krdVar2, b2);
                yq0Var.a(ord.p6, ord.o6);
                view = yq0Var;
                break;
            case 10:
                hod hodVar = new hod(rj1Var.getContext());
                hodVar.o(R.drawable.msg_gift_premium, qo6.a0("BoostingGetBoostsViaGifts", null, 2131753467, new Object[0]), false);
                hodVar.s = 64;
                int i3 = ord.k6;
                hodVar.g(i3, i3);
                view = hodVar;
                break;
            case 11:
                view = new b95(rj1Var.getContext());
                break;
            case 12:
                View qn1Var2 = new qn1(rj1Var.getContext(), null);
                qn1Var2.setPadding(qn1Var2.getPaddingLeft(), an.M(16.0f), qn1Var2.getRight(), an.M(8.0f));
                view = qn1Var2;
                break;
            case 13:
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = new ScrollSlidingTextTabStrip(elbVar.getParentActivity(), krdVar);
                rj1Var.f = scrollSlidingTextTabStrip;
                int i4 = ord.oi;
                int i5 = ord.ni;
                scrollSlidingTextTabStrip.P = i4;
                scrollSlidingTextTabStrip.Q = i5;
                scrollSlidingTextTabStrip.updateColors();
                rj1Var.f.setCompactPills(true);
                pga pgaVar = new pga(this, elbVar.getParentActivity());
                rj1Var.f.setDelegate(new g4a(this, b));
                pgaVar.addView(rj1Var.f, tzg.c(48.0f, -2));
                view = pgaVar;
                break;
            default:
                yaf.a();
                return null;
        }
        return qz6.h(view, view, -1, -2);
    }
}
