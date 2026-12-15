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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class di1 extends oa {
    public int d = -1;
    public int e = -1;
    public final /* synthetic */ fi1 f;

    public di1(fi1 fi1Var) {
        this.f = fi1Var;
    }

    @Override // cg9
    public final boolean D(eh9 eh9Var) {
        return ((ei1) this.f.y.get(eh9Var.b())).b;
    }

    @Override // ig9
    public final int b() {
        return this.f.y.size();
    }

    @Override // ig9
    public final int d(int i) {
        return ((ei1) this.f.y.get(i)).a;
    }

    @Override // ig9
    public final void t(eh9 eh9Var, int i) {
        fi1 fi1Var;
        int i2;
        int i3 = eh9Var.f;
        if (i3 != 4) {
            if (i3 == 1 || i3 == 12) {
                cm1 cm1Var = (cm1) eh9Var.a;
                cm1Var.setTitle(((ei1) this.f.y.get(i)).c);
                cm1Var.c(false);
                if (eh9Var.f == 12) {
                    cm1Var.setPadding(bm.M(3.0f), cm1Var.getPaddingTop(), cm1Var.getPaddingRight(), cm1Var.getPaddingBottom());
                    return;
                }
                return;
            }
            if (i3 == 0) {
                mbb mbbVar = (mbb) eh9Var.a;
                mbbVar.a(Integer.toString(this.f.d.level), 0, null, hi6.M0(2131753146, null));
                fi1 fi1Var2 = this.f;
                TL_stats.TL_statsPercentValue tL_statsPercentValue = fi1Var2.d.premium_audience;
                if (tL_statsPercentValue != null) {
                    double d = tL_statsPercentValue.total;
                    if (d != 0.0d) {
                        mbbVar.a("≈" + ((int) this.f.d.premium_audience.part), 1, String.format(Locale.US, "%.1f", Float.valueOf((((float) tL_statsPercentValue.part) / ((float) d)) * 100.0f)).concat("%"), hi6.M0(bf2.V(this.f.J) ? 2131746573 : 2131746683, null));
                        mbbVar.a(String.valueOf(this.f.d.boosts), 2, null, hi6.M0(2131753149, null));
                        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.f.d;
                        mbbVar.a(String.valueOf(Math.max(0, tL_premium_boostsStatus.next_level_boosts - tL_premium_boostsStatus.boosts)), 3, null, hi6.M0(2131753144, null));
                        return;
                    }
                }
                mbbVar.a("≈0", 1, "0%", hi6.M0(bf2.V(fi1Var2.J) ? 2131746573 : 2131746683, null));
                mbbVar.a(String.valueOf(this.f.d.boosts), 2, null, hi6.M0(2131753149, null));
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = this.f.d;
                mbbVar.a(String.valueOf(Math.max(0, tL_premium_boostsStatus2.next_level_boosts - tL_premium_boostsStatus2.boosts)), 3, null, hi6.M0(2131753144, null));
                return;
            }
            if (i3 == 5) {
                TL_stories.Boost boost = ((ei1) this.f.y.get(i)).d;
                TLRPC.User X1 = lj7.s1(this.f.b).X1(Long.valueOf(boost.user_id));
                q35 q35Var = (q35) eh9Var.a;
                int i4 = boost.multiplier;
                int i5 = boost.expires;
                q35Var.d(X1, by2.p(X1), i4 > 1 ? hi6.a0("BoostsExpireOn", null, 2131753148, hi6.r(i5, false)) : hi6.a0("BoostExpireOn", null, 2131753648, hi6.r(i5, false)), !((ei1) this.f.y.get(i)).f);
                q35Var.setStatus(boost);
                q35Var.setAvatarPadding(5);
                return;
            }
            if (i3 == 6) {
                ((mvb) eh9Var.a).setText(((ei1) this.f.y.get(i)).c);
                return;
            }
            if (i3 == 9) {
                bq6 bq6Var = (bq6) eh9Var.a;
                fi1 fi1Var3 = this.f;
                if (fi1Var3.E == 0) {
                    bq6Var.b(R.drawable.arrow_more, 5, hi6.G(fi1Var3.s, "BoostingShowMoreBoosts", new Object[0]), false);
                    return;
                } else {
                    bq6Var.b(R.drawable.arrow_more, 5, hi6.G(fi1Var3.x, "BoostingShowMoreGifts", new Object[0]), false);
                    return;
                }
            }
            if (i3 == 3) {
                ((zb6) eh9Var.a).setLink(((ei1) this.f.y.get(i)).c);
                return;
            }
            if (i3 == 11) {
                TL_stories.PrepaidGiveaway prepaidGiveaway = ((ei1) this.f.y.get(i)).e;
                t35 t35Var = (t35) eh9Var.a;
                if (prepaidGiveaway instanceof TL_stories.TL_prepaidGiveaway) {
                    t35Var.d(prepaidGiveaway, hi6.G(prepaidGiveaway.quantity, "BoostingTelegramPremiumCountPlural", new Object[0]), hi6.G(prepaidGiveaway.quantity, "BoostingSubscriptionsCountPlural", hi6.G(((TL_stories.TL_prepaidGiveaway) prepaidGiveaway).months, "PrepaidGiveawayMonths", new Object[0])), !r11.f);
                } else if (prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway) {
                    TL_stories.TL_prepaidStarsGiveaway tL_prepaidStarsGiveaway = (TL_stories.TL_prepaidStarsGiveaway) prepaidGiveaway;
                    t35Var.d(prepaidGiveaway, hi6.H(',', "BoostingStarsCountPlural", (int) tL_prepaidStarsGiveaway.stars), hi6.G(tL_prepaidStarsGiveaway.quantity, "AmongWinners", new Object[0]), !r11.f);
                }
                t35Var.setImage(prepaidGiveaway);
                t35Var.setAvatarPadding(5);
                return;
            }
            if (i3 == 13) {
                int i6 = this.d;
                fi1 fi1Var4 = this.f;
                int i7 = fi1Var4.P;
                if (i6 == i7 && this.e == fi1Var4.O) {
                    return;
                }
                this.d = i7;
                this.e = fi1Var4.O;
                fi1Var4.f.g();
                fi1 fi1Var5 = this.f;
                fi1Var5.f.a(0, hi6.G(fi1Var5.P, "BoostingBoostsCount", new Object[0]), null);
                if (lj7.s1(this.f.b).n4.X1.f && (i2 = (fi1Var = this.f).O) > 0 && i2 != fi1Var.P) {
                    fi1Var.f.a(1, hi6.G(i2, "BoostingGiftsCount", new Object[0]), null);
                }
                fi1 fi1Var6 = this.f;
                fi1Var6.f.setInitialTabId(fi1Var6.E);
                this.f.f.c();
            }
        }
    }

    @Override // ig9
    public final eh9 x(ViewGroup viewGroup, int i) {
        View view;
        fi1 fi1Var = this.f;
        yxb yxbVar = fi1Var.e;
        sbb sbbVar = fi1Var.c;
        byte b = 17;
        byte b2 = 1;
        yxb yxbVar2 = null;
        switch (i) {
            case 0:
                view = new mbb(fi1Var.getContext(), 2);
                break;
            case 1:
                View cm1Var = new cm1(fi1Var.getContext(), null);
                cm1Var.setPadding(cm1Var.getPaddingLeft(), bm.M(16.0f), cm1Var.getRight(), bm.M(16.0f));
                view = cm1Var;
                break;
            case 2:
                Context context = viewGroup.getContext();
                int i2 = cyb.U6;
                View zlaVar = new zla(context, cyb.v0(null, i2, false), 0);
                ezb.h(i2, null, zlaVar);
                view = zlaVar;
                break;
            case 3:
                zb6 zb6Var = new zb6(fi1Var.getContext(), fi1Var.c, null, false, false);
                zb6Var.d.setVisibility(8);
                zb6Var.a.setGravity(17);
                zb6Var.h.setVisibility(8);
                zb6Var.w.setVisibility(8);
                zb6Var.setPadding(bm.M(11.0f), 0, bm.M(11.0f), bm.M(24.0f));
                view = zb6Var;
                break;
            case 4:
                LimitPreviewView limitPreviewView = new LimitPreviewView(fi1Var.getContext(), R.drawable.filled_limit_boost, 0, 0, fi1Var.e);
                limitPreviewView.d0 = true;
                limitPreviewView.setTag(-33024);
                limitPreviewView.setPadding(0, bm.M(20.0f), 0, bm.M(20.0f));
                limitPreviewView.h(fi1Var.d, false);
                view = limitPreviewView;
                break;
            case 5:
                view = new q35(fi1Var.getContext());
                break;
            case 6:
                view = new mvb(20, yxbVar, viewGroup.getContext());
                break;
            case 7:
                view = new xn4(fi1Var.getContext(), 8, (byte) 0);
                break;
            case 8:
                b6 b6Var = new b6(fi1Var.getContext(), (byte) 3);
                TextView textView = new TextView(fi1Var.getContext());
                io4.u(14.0f, bf2.V(fi1Var.J) ? 2131747880 : 2131747881, 1, textView, null);
                ezb.X(textView, cyb.s6, null);
                textView.setGravity(17);
                b6Var.addView(textView, h3f.d(-1, -2.0f, 0, 0.0f, 16.0f, 0.0f, 0.0f));
                view = b6Var;
                break;
            case 9:
                mp0 mp0Var = new mp0(fi1Var.getContext(), yxbVar2, b2);
                mp0Var.a(cyb.p6, cyb.o6);
                view = mp0Var;
                break;
            case 10:
                wub wubVar = new wub(fi1Var.getContext());
                wubVar.o(R.drawable.msg_gift_premium, hi6.a0("BoostingGetBoostsViaGifts", null, 2131753499, new Object[0]), false);
                wubVar.s = 64;
                int i3 = cyb.k6;
                wubVar.g(i3, i3);
                view = wubVar;
                break;
            case 11:
                view = new t35(fi1Var.getContext());
                break;
            case 12:
                View cm1Var2 = new cm1(fi1Var.getContext(), null);
                cm1Var2.setPadding(cm1Var2.getPaddingLeft(), bm.M(16.0f), cm1Var2.getRight(), bm.M(8.0f));
                view = cm1Var2;
                break;
            case 13:
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = new ScrollSlidingTextTabStrip(sbbVar.getParentActivity(), yxbVar);
                fi1Var.f = scrollSlidingTextTabStrip;
                int i4 = cyb.oi;
                int i5 = cyb.ni;
                scrollSlidingTextTabStrip.M = i4;
                scrollSlidingTextTabStrip.N = i5;
                scrollSlidingTextTabStrip.updateColors();
                fi1Var.f.setCompactPills(true);
                m7a m7aVar = new m7a(this, sbbVar.getParentActivity());
                fi1Var.f.setDelegate(new yv9(this, b));
                m7aVar.addView(fi1Var.f, h3f.c(48.0f, -2));
                view = m7aVar;
                break;
            default:
                xad.b();
                return null;
        }
        return d37.h(view, view, -1, -2);
    }
}
