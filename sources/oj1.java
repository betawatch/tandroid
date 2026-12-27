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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class oj1 extends oa {
    public int d = -1;
    public int e = -1;
    public final /* synthetic */ qj1 f;

    public oj1(qj1 qj1Var) {
        this.f = qj1Var;
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        return ((pj1) this.f.y.get(qo9Var.b())).b;
    }

    @Override // un9
    public final int b() {
        return this.f.y.size();
    }

    @Override // un9
    public final int d(int i) {
        return ((pj1) this.f.y.get(i)).a;
    }

    @Override // un9
    public final void t(qo9 qo9Var, int i) {
        qj1 qj1Var;
        int i2;
        int i3 = qo9Var.f;
        if (i3 != 4) {
            if (i3 == 1 || i3 == 12) {
                pn1 pn1Var = (pn1) qo9Var.a;
                pn1Var.setTitle(((pj1) this.f.y.get(i)).c);
                pn1Var.c(false);
                if (qo9Var.f == 12) {
                    pn1Var.setPadding(an.M(3.0f), pn1Var.getPaddingTop(), pn1Var.getPaddingRight(), pn1Var.getPaddingBottom());
                    return;
                }
                return;
            }
            if (i3 == 0) {
                akb akbVar = (akb) qo9Var.a;
                akbVar.a(Integer.toString(this.f.d.level), 0, null, oo6.M0(2131753114, null));
                qj1 qj1Var2 = this.f;
                d8c d8cVar = qj1Var2.d.premium_audience;
                if (d8cVar != null) {
                    double d = d8cVar.total;
                    if (d != 0.0d) {
                        akbVar.a("≈" + ((int) this.f.d.premium_audience.part), 1, String.format(Locale.US, "%.1f", Float.valueOf((((float) d8cVar.part) / ((float) d)) * 100.0f)).concat("%"), oo6.M0(xg2.V(this.f.M) ? 2131746495 : 2131746605, null));
                        akbVar.a(String.valueOf(this.f.d.boosts), 2, null, oo6.M0(2131753117, null));
                        goc gocVar = this.f.d;
                        akbVar.a(String.valueOf(Math.max(0, gocVar.next_level_boosts - gocVar.boosts)), 3, null, oo6.M0(2131753112, null));
                        return;
                    }
                }
                akbVar.a("≈0", 1, "0%", oo6.M0(xg2.V(qj1Var2.M) ? 2131746495 : 2131746605, null));
                akbVar.a(String.valueOf(this.f.d.boosts), 2, null, oo6.M0(2131753117, null));
                goc gocVar2 = this.f.d;
                akbVar.a(String.valueOf(Math.max(0, gocVar2.next_level_boosts - gocVar2.boosts)), 3, null, oo6.M0(2131753112, null));
                return;
            }
            if (i3 == 5) {
                TL_stories.Boost boost = ((pj1) this.f.y.get(i)).d;
                TLRPC.User b2 = wp7.w1(this.f.b).b2(Long.valueOf(boost.user_id));
                x85 x85Var = (x85) qo9Var.a;
                int i4 = boost.multiplier;
                int i5 = boost.expires;
                x85Var.d(b2, a03.p(b2), i4 > 1 ? oo6.a0("BoostsExpireOn", null, 2131753116, oo6.r(i5, false)) : oo6.a0("BoostExpireOn", null, 2131753616, oo6.r(i5, false)), !((pj1) this.f.y.get(i)).f);
                x85Var.setStatus(boost);
                x85Var.setAvatarPadding(5);
                return;
            }
            if (i3 == 6) {
                ((ond) qo9Var.a).setText(((pj1) this.f.y.get(i)).c);
                return;
            }
            if (i3 == 9) {
                mw6 mw6Var = (mw6) qo9Var.a;
                qj1 qj1Var3 = this.f;
                if (qj1Var3.H == 0) {
                    mw6Var.b(R.drawable.arrow_more, 5, oo6.G(qj1Var3.s, "BoostingShowMoreBoosts", new Object[0]), false);
                    return;
                } else {
                    mw6Var.b(R.drawable.arrow_more, 5, oo6.G(qj1Var3.x, "BoostingShowMoreGifts", new Object[0]), false);
                    return;
                }
            }
            if (i3 == 3) {
                ((hi6) qo9Var.a).setLink(((pj1) this.f.y.get(i)).c);
                return;
            }
            if (i3 == 11) {
                TL_stories.PrepaidGiveaway prepaidGiveaway = ((pj1) this.f.y.get(i)).e;
                a95 a95Var = (a95) qo9Var.a;
                if (prepaidGiveaway instanceof TL_stories.TL_prepaidGiveaway) {
                    a95Var.d(prepaidGiveaway, oo6.G(prepaidGiveaway.quantity, "BoostingTelegramPremiumCountPlural", new Object[0]), oo6.G(prepaidGiveaway.quantity, "BoostingSubscriptionsCountPlural", oo6.G(((TL_stories.TL_prepaidGiveaway) prepaidGiveaway).months, "PrepaidGiveawayMonths", new Object[0])), !r11.f);
                } else if (prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway) {
                    TL_stories.TL_prepaidStarsGiveaway tL_prepaidStarsGiveaway = (TL_stories.TL_prepaidStarsGiveaway) prepaidGiveaway;
                    a95Var.d(prepaidGiveaway, oo6.H(',', "BoostingStarsCountPlural", (int) tL_prepaidStarsGiveaway.stars), oo6.G(tL_prepaidStarsGiveaway.quantity, "AmongWinners", new Object[0]), !r11.f);
                }
                a95Var.setImage(prepaidGiveaway);
                a95Var.setAvatarPadding(5);
                return;
            }
            if (i3 == 13) {
                int i6 = this.d;
                qj1 qj1Var4 = this.f;
                int i7 = qj1Var4.S;
                if (i6 == i7 && this.e == qj1Var4.R) {
                    return;
                }
                this.d = i7;
                this.e = qj1Var4.R;
                qj1Var4.f.g();
                qj1 qj1Var5 = this.f;
                qj1Var5.f.a(0, oo6.G(qj1Var5.S, "BoostingBoostsCount", new Object[0]), null);
                if (wp7.w1(this.f.b).r4.e2.f && (i2 = (qj1Var = this.f).R) > 0 && i2 != qj1Var.S) {
                    qj1Var.f.a(1, oo6.G(i2, "BoostingGiftsCount", new Object[0]), null);
                }
                qj1 qj1Var6 = this.f;
                qj1Var6.f.setInitialTabId(qj1Var6.H);
                this.f.f.c();
            }
        }
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        View view;
        qj1 qj1Var = this.f;
        bqd bqdVar = qj1Var.e;
        fkb fkbVar = qj1Var.c;
        byte b = 17;
        byte b2 = 1;
        bqd bqdVar2 = null;
        switch (i) {
            case 0:
                view = new akb(qj1Var.getContext(), 2);
                break;
            case 1:
                View pn1Var = new pn1(qj1Var.getContext(), null);
                pn1Var.setPadding(pn1Var.getPaddingLeft(), an.M(16.0f), pn1Var.getRight(), an.M(16.0f));
                view = pn1Var;
                break;
            case 2:
                Context context = viewGroup.getContext();
                int i2 = fqd.U6;
                View iuaVar = new iua(context, fqd.v0(null, i2, false), 0);
                hrd.h(i2, null, iuaVar);
                view = iuaVar;
                break;
            case 3:
                hi6 hi6Var = new hi6(qj1Var.getContext(), qj1Var.c, null, false, false);
                hi6Var.d.setVisibility(8);
                hi6Var.a.setGravity(17);
                hi6Var.h.setVisibility(8);
                hi6Var.w.setVisibility(8);
                hi6Var.setPadding(an.M(11.0f), 0, an.M(11.0f), an.M(24.0f));
                view = hi6Var;
                break;
            case 4:
                LimitPreviewView limitPreviewView = new LimitPreviewView(qj1Var.getContext(), R.drawable.filled_limit_boost, 0, 0, qj1Var.e);
                limitPreviewView.g0 = true;
                limitPreviewView.setTag(-33024);
                limitPreviewView.setPadding(0, an.M(20.0f), 0, an.M(20.0f));
                limitPreviewView.h(qj1Var.d, false);
                view = limitPreviewView;
                break;
            case 5:
                view = new x85(qj1Var.getContext());
                break;
            case 6:
                view = new ond(20, bqdVar, viewGroup.getContext());
                break;
            case 7:
                view = new ns4(qj1Var.getContext(), 8, (byte) 0);
                break;
            case 8:
                b6 b6Var = new b6(qj1Var.getContext(), (byte) 4);
                TextView textView = new TextView(qj1Var.getContext());
                jl4.u(14.0f, xg2.V(qj1Var.M) ? 2131747803 : 2131747804, 1, textView, null);
                hrd.X(textView, fqd.s6, null);
                textView.setGravity(17);
                b6Var.addView(textView, hyg.d(-1, -2.0f, 0, 0.0f, 16.0f, 0.0f, 0.0f));
                view = b6Var;
                break;
            case 9:
                yq0 yq0Var = new yq0(qj1Var.getContext(), bqdVar2, b2);
                yq0Var.a(fqd.p6, fqd.o6);
                view = yq0Var;
                break;
            case 10:
                ymd ymdVar = new ymd(qj1Var.getContext());
                ymdVar.o(R.drawable.msg_gift_premium, oo6.a0("BoostingGetBoostsViaGifts", null, 2131753467, new Object[0]), false);
                ymdVar.s = 64;
                int i3 = fqd.k6;
                ymdVar.g(i3, i3);
                view = ymdVar;
                break;
            case 11:
                view = new a95(qj1Var.getContext());
                break;
            case 12:
                View pn1Var2 = new pn1(qj1Var.getContext(), null);
                pn1Var2.setPadding(pn1Var2.getPaddingLeft(), an.M(16.0f), pn1Var2.getRight(), an.M(8.0f));
                view = pn1Var2;
                break;
            case 13:
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = new ScrollSlidingTextTabStrip(fkbVar.getParentActivity(), bqdVar);
                qj1Var.f = scrollSlidingTextTabStrip;
                int i4 = fqd.oi;
                int i5 = fqd.ni;
                scrollSlidingTextTabStrip.P = i4;
                scrollSlidingTextTabStrip.Q = i5;
                scrollSlidingTextTabStrip.updateColors();
                qj1Var.f.setCompactPills(true);
                qfa qfaVar = new qfa(this, fkbVar.getParentActivity());
                qj1Var.f.setDelegate(new h3a(this, b));
                qfaVar.addView(qj1Var.f, hyg.c(48.0f, -2));
                view = qfaVar;
                break;
            default:
                j9f.a();
                return null;
        }
        return cz6.h(view, view, -1, -2);
    }
}
