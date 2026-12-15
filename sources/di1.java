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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class di1 extends oa {
    public int d = -1;
    public int e = -1;
    public final /* synthetic */ fi1 f;

    public di1(fi1 fi1Var) {
        this.f = fi1Var;
    }

    @Override // zf9
    public final boolean D(bh9 bh9Var) {
        return ((ei1) this.f.y.get(bh9Var.b())).b;
    }

    @Override // fg9
    public final int b() {
        return this.f.y.size();
    }

    @Override // fg9
    public final int d(int i) {
        return ((ei1) this.f.y.get(i)).a;
    }

    @Override // fg9
    public final void t(bh9 bh9Var, int i) {
        fi1 fi1Var;
        int i2;
        int i3 = bh9Var.f;
        if (i3 != 4) {
            if (i3 == 1 || i3 == 12) {
                cm1 cm1Var = (cm1) bh9Var.a;
                cm1Var.setTitle(((ei1) this.f.y.get(i)).c);
                cm1Var.c(false);
                if (bh9Var.f == 12) {
                    cm1Var.setPadding(bm.M(3.0f), cm1Var.getPaddingTop(), cm1Var.getPaddingRight(), cm1Var.getPaddingBottom());
                    return;
                }
                return;
            }
            if (i3 == 0) {
                jbb jbbVar = (jbb) bh9Var.a;
                jbbVar.a(Integer.toString(this.f.d.level), 0, null, fi6.M0(2131753146, null));
                fi1 fi1Var2 = this.f;
                TL_stats.TL_statsPercentValue tL_statsPercentValue = fi1Var2.d.premium_audience;
                if (tL_statsPercentValue != null) {
                    double d = tL_statsPercentValue.total;
                    if (d != 0.0d) {
                        jbbVar.a("≈" + ((int) this.f.d.premium_audience.part), 1, String.format(Locale.US, "%.1f", Float.valueOf((((float) tL_statsPercentValue.part) / ((float) d)) * 100.0f)).concat("%"), fi6.M0(bf2.V(this.f.J) ? 2131746573 : 2131746683, null));
                        jbbVar.a(String.valueOf(this.f.d.boosts), 2, null, fi6.M0(2131753149, null));
                        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.f.d;
                        jbbVar.a(String.valueOf(Math.max(0, tL_premium_boostsStatus.next_level_boosts - tL_premium_boostsStatus.boosts)), 3, null, fi6.M0(2131753144, null));
                        return;
                    }
                }
                jbbVar.a("≈0", 1, "0%", fi6.M0(bf2.V(fi1Var2.J) ? 2131746573 : 2131746683, null));
                jbbVar.a(String.valueOf(this.f.d.boosts), 2, null, fi6.M0(2131753149, null));
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = this.f.d;
                jbbVar.a(String.valueOf(Math.max(0, tL_premium_boostsStatus2.next_level_boosts - tL_premium_boostsStatus2.boosts)), 3, null, fi6.M0(2131753144, null));
                return;
            }
            if (i3 == 5) {
                TL_stories.Boost boost = ((ei1) this.f.y.get(i)).d;
                TLRPC.User X1 = ij7.s1(this.f.b).X1(Long.valueOf(boost.user_id));
                o35 o35Var = (o35) bh9Var.a;
                int i4 = boost.multiplier;
                int i5 = boost.expires;
                o35Var.d(X1, by2.p(X1), i4 > 1 ? fi6.a0("BoostsExpireOn", null, 2131753148, fi6.r(i5, false)) : fi6.a0("BoostExpireOn", null, 2131753648, fi6.r(i5, false)), !((ei1) this.f.y.get(i)).f);
                o35Var.setStatus(boost);
                o35Var.setAvatarPadding(5);
                return;
            }
            if (i3 == 6) {
                ((fvb) bh9Var.a).setText(((ei1) this.f.y.get(i)).c);
                return;
            }
            if (i3 == 9) {
                zp6 zp6Var = (zp6) bh9Var.a;
                fi1 fi1Var3 = this.f;
                if (fi1Var3.E == 0) {
                    zp6Var.b(R.drawable.arrow_more, 5, fi6.G(fi1Var3.s, "BoostingShowMoreBoosts", new Object[0]), false);
                    return;
                } else {
                    zp6Var.b(R.drawable.arrow_more, 5, fi6.G(fi1Var3.x, "BoostingShowMoreGifts", new Object[0]), false);
                    return;
                }
            }
            if (i3 == 3) {
                ((xb6) bh9Var.a).setLink(((ei1) this.f.y.get(i)).c);
                return;
            }
            if (i3 == 11) {
                TL_stories.PrepaidGiveaway prepaidGiveaway = ((ei1) this.f.y.get(i)).e;
                r35 r35Var = (r35) bh9Var.a;
                if (prepaidGiveaway instanceof TL_stories.TL_prepaidGiveaway) {
                    r35Var.d(prepaidGiveaway, fi6.G(prepaidGiveaway.quantity, "BoostingTelegramPremiumCountPlural", new Object[0]), fi6.G(prepaidGiveaway.quantity, "BoostingSubscriptionsCountPlural", fi6.G(((TL_stories.TL_prepaidGiveaway) prepaidGiveaway).months, "PrepaidGiveawayMonths", new Object[0])), !r11.f);
                } else if (prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway) {
                    TL_stories.TL_prepaidStarsGiveaway tL_prepaidStarsGiveaway = (TL_stories.TL_prepaidStarsGiveaway) prepaidGiveaway;
                    r35Var.d(prepaidGiveaway, fi6.H(',', "BoostingStarsCountPlural", (int) tL_prepaidStarsGiveaway.stars), fi6.G(tL_prepaidStarsGiveaway.quantity, "AmongWinners", new Object[0]), !r11.f);
                }
                r35Var.setImage(prepaidGiveaway);
                r35Var.setAvatarPadding(5);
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
                fi1Var5.f.a(0, fi6.G(fi1Var5.P, "BoostingBoostsCount", new Object[0]), null);
                if (ij7.s1(this.f.b).n4.X1.f && (i2 = (fi1Var = this.f).O) > 0 && i2 != fi1Var.P) {
                    fi1Var.f.a(1, fi6.G(i2, "BoostingGiftsCount", new Object[0]), null);
                }
                fi1 fi1Var6 = this.f;
                fi1Var6.f.setInitialTabId(fi1Var6.E);
                this.f.f.c();
            }
        }
    }

    @Override // fg9
    public final bh9 x(ViewGroup viewGroup, int i) {
        View view;
        fi1 fi1Var = this.f;
        rxb rxbVar = fi1Var.e;
        pbb pbbVar = fi1Var.c;
        byte b = 17;
        byte b2 = 1;
        rxb rxbVar2 = null;
        switch (i) {
            case 0:
                view = new jbb(fi1Var.getContext(), 2);
                break;
            case 1:
                View cm1Var = new cm1(fi1Var.getContext(), null);
                cm1Var.setPadding(cm1Var.getPaddingLeft(), bm.M(16.0f), cm1Var.getRight(), bm.M(16.0f));
                view = cm1Var;
                break;
            case 2:
                Context context = viewGroup.getContext();
                int i2 = vxb.U6;
                View wlaVar = new wla(context, vxb.v0(null, i2, false), 0);
                xyb.h(i2, null, wlaVar);
                view = wlaVar;
                break;
            case 3:
                xb6 xb6Var = new xb6(fi1Var.getContext(), fi1Var.c, null, false, false);
                xb6Var.d.setVisibility(8);
                xb6Var.a.setGravity(17);
                xb6Var.h.setVisibility(8);
                xb6Var.w.setVisibility(8);
                xb6Var.setPadding(bm.M(11.0f), 0, bm.M(11.0f), bm.M(24.0f));
                view = xb6Var;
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
                view = new o35(fi1Var.getContext());
                break;
            case 6:
                view = new fvb(20, rxbVar, viewGroup.getContext());
                break;
            case 7:
                view = new vn4(fi1Var.getContext(), 8, (byte) 0);
                break;
            case 8:
                b6 b6Var = new b6(fi1Var.getContext(), (byte) 3);
                TextView textView = new TextView(fi1Var.getContext());
                go4.u(14.0f, bf2.V(fi1Var.J) ? 2131747880 : 2131747881, 1, textView, null);
                xyb.X(textView, vxb.s6, null);
                textView.setGravity(17);
                b6Var.addView(textView, x2f.d(-1, -2.0f, 0, 0.0f, 16.0f, 0.0f, 0.0f));
                view = b6Var;
                break;
            case 9:
                mp0 mp0Var = new mp0(fi1Var.getContext(), rxbVar2, b2);
                mp0Var.a(vxb.p6, vxb.o6);
                view = mp0Var;
                break;
            case 10:
                pub pubVar = new pub(fi1Var.getContext());
                pubVar.o(R.drawable.msg_gift_premium, fi6.a0("BoostingGetBoostsViaGifts", null, 2131753499, new Object[0]), false);
                pubVar.s = 64;
                int i3 = vxb.k6;
                pubVar.g(i3, i3);
                view = pubVar;
                break;
            case 11:
                view = new r35(fi1Var.getContext());
                break;
            case 12:
                View cm1Var2 = new cm1(fi1Var.getContext(), null);
                cm1Var2.setPadding(cm1Var2.getPaddingLeft(), bm.M(16.0f), cm1Var2.getRight(), bm.M(8.0f));
                view = cm1Var2;
                break;
            case 13:
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = new ScrollSlidingTextTabStrip(pbbVar.getParentActivity(), rxbVar);
                fi1Var.f = scrollSlidingTextTabStrip;
                int i4 = vxb.oi;
                int i5 = vxb.ni;
                scrollSlidingTextTabStrip.M = i4;
                scrollSlidingTextTabStrip.N = i5;
                scrollSlidingTextTabStrip.updateColors();
                fi1Var.f.setCompactPills(true);
                j7a j7aVar = new j7a(this, pbbVar.getParentActivity());
                fi1Var.f.setDelegate(new vv9(this, b));
                j7aVar.addView(fi1Var.f, x2f.c(48.0f, -2));
                view = j7aVar;
                break;
            default:
                oad.b();
                return null;
        }
        return a37.h(view, view, -1, -2);
    }
}
