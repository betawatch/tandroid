// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.Locale;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.Premium.LimitPreviewView;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class kh1 extends oa {
    public int d = -1;
    public int e = -1;
    public final /* synthetic */ mh1 f;

    public kh1(mh1 mh1Var) {
        this.f = mh1Var;
    }

    @Override // z79
    public final boolean D(z89 z89Var) {
        return ((lh1) this.f.y.get(z89Var.b())).b;
    }

    @Override // d89
    public final int b() {
        return this.f.y.size();
    }

    @Override // d89
    public final int d(int i) {
        return ((lh1) this.f.y.get(i)).a;
    }

    @Override // d89
    public final void t(z89 z89Var, int i) {
        mh1 mh1Var;
        int i2;
        int i3 = z89Var.f;
        if (i3 != 4) {
            if (i3 == 1 || i3 == 12) {
                gl1 gl1Var = (gl1) z89Var.a;
                gl1Var.setTitle(((lh1) this.f.y.get(i)).c);
                gl1Var.c(false);
                if (z89Var.f == 12) {
                    gl1Var.setPadding(pm.M(3.0f), gl1Var.getPaddingTop(), gl1Var.getPaddingRight(), gl1Var.getPaddingBottom());
                    return;
                }
                return;
            }
            if (i3 == 0) {
                oza ozaVar = (oza) z89Var.a;
                ozaVar.a(Integer.toString(this.f.d.level), 0, null, md6.M0(2131753114, null));
                mh1 mh1Var2 = this.f;
                qzc qzcVar = mh1Var2.d.premium_audience;
                if (qzcVar != null) {
                    double d = qzcVar.total;
                    if (d != 0.0d) {
                        ozaVar.a("≈" + ((int) this.f.d.premium_audience.part), 1, String.format(Locale.US, "%.1f", Float.valueOf((((float) qzcVar.part) / ((float) d)) * 100.0f)).concat("%"), md6.M0(lc2.V(this.f.M) ? 2131746462 : 2131746572, null));
                        ozaVar.a(String.valueOf(this.f.d.boosts), 2, null, md6.M0(2131753117, null));
                        usd usdVar = this.f.d;
                        ozaVar.a(String.valueOf(Math.max(0, usdVar.next_level_boosts - usdVar.boosts)), 3, null, md6.M0(2131753112, null));
                        return;
                    }
                }
                ozaVar.a("≈0", 1, "0%", md6.M0(lc2.V(mh1Var2.M) ? 2131746462 : 2131746572, null));
                ozaVar.a(String.valueOf(this.f.d.boosts), 2, null, md6.M0(2131753117, null));
                usd usdVar2 = this.f.d;
                ozaVar.a(String.valueOf(Math.max(0, usdVar2.next_level_boosts - usdVar2.boosts)), 3, null, md6.M0(2131753112, null));
                return;
            }
            if (i3 == 5) {
                yfb yfbVar = ((lh1) this.f.y.get(i)).d;
                w8d b2 = rd7.w1(this.f.b).b2(Long.valueOf(yfbVar.user_id));
                i05 i05Var = (i05) z89Var.a;
                int i4 = yfbVar.multiplier;
                int i5 = yfbVar.expires;
                i05Var.e(b2, wu2.n(b2), i4 > 1 ? md6.a0("BoostsExpireOn", null, 2131753116, md6.r(i5, false)) : md6.a0("BoostExpireOn", null, 2131753616, md6.r(i5, false)), !((lh1) this.f.y.get(i)).f);
                i05Var.setStatus(yfbVar);
                i05Var.setAvatarPadding(5);
                return;
            }
            if (i3 == 6) {
                ((mse) z89Var.a).setText(((lh1) this.f.y.get(i)).c);
                return;
            }
            if (i3 == 9) {
                fl6 fl6Var = (fl6) z89Var.a;
                mh1 mh1Var3 = this.f;
                if (mh1Var3.H == 0) {
                    fl6Var.b(R.drawable.arrow_more, 5, md6.G(mh1Var3.s, "BoostingShowMoreBoosts", new Object[0]), false);
                    return;
                } else {
                    fl6Var.b(R.drawable.arrow_more, 5, md6.G(mh1Var3.x, "BoostingShowMoreGifts", new Object[0]), false);
                    return;
                }
            }
            if (i3 == 3) {
                ((s66) z89Var.a).setLink(((lh1) this.f.y.get(i)).c);
                return;
            }
            if (i3 == 11) {
                dpc dpcVar = ((lh1) this.f.y.get(i)).e;
                k05 k05Var = (k05) z89Var.a;
                if (dpcVar instanceof epc) {
                    k05Var.e(dpcVar, md6.G(dpcVar.quantity, "BoostingTelegramPremiumCountPlural", new Object[0]), md6.G(dpcVar.quantity, "BoostingSubscriptionsCountPlural", md6.G(((epc) dpcVar).months, "PrepaidGiveawayMonths", new Object[0])), !r11.f);
                } else if (dpcVar instanceof fpc) {
                    fpc fpcVar = (fpc) dpcVar;
                    k05Var.e(dpcVar, md6.H(',', "BoostingStarsCountPlural", (int) fpcVar.stars), md6.G(fpcVar.quantity, "AmongWinners", new Object[0]), !r11.f);
                }
                k05Var.setImage(dpcVar);
                k05Var.setAvatarPadding(5);
                return;
            }
            if (i3 == 13) {
                int i6 = this.d;
                mh1 mh1Var4 = this.f;
                int i7 = mh1Var4.S;
                if (i6 == i7 && this.e == mh1Var4.R) {
                    return;
                }
                this.d = i7;
                this.e = mh1Var4.R;
                mh1Var4.f.g();
                mh1 mh1Var5 = this.f;
                mh1Var5.f.a(0, md6.G(mh1Var5.S, "BoostingBoostsCount", new Object[0]), null);
                if (rd7.w1(this.f.b).r4.g2.f && (i2 = (mh1Var = this.f).R) > 0 && i2 != mh1Var.S) {
                    mh1Var.f.a(1, md6.G(i2, "BoostingGiftsCount", new Object[0]), null);
                }
                mh1 mh1Var6 = this.f;
                mh1Var6.f.setInitialTabId(mh1Var6.H);
                this.f.f.c();
            }
        }
    }

    @Override // d89
    public final z89 x(ViewGroup viewGroup, int i) {
        View view;
        mh1 mh1Var = this.f;
        ave aveVar = mh1Var.e;
        tza tzaVar = mh1Var.c;
        byte b = 1;
        ave aveVar2 = null;
        switch (i) {
            case 0:
                view = new oza(mh1Var.getContext(), 2);
                break;
            case 1:
                View gl1Var = new gl1(mh1Var.getContext(), null);
                gl1Var.setPadding(gl1Var.getPaddingLeft(), pm.M(16.0f), gl1Var.getRight(), pm.M(16.0f));
                view = gl1Var;
                break;
            case 2:
                Context context = viewGroup.getContext();
                int i2 = eve.U6;
                View ubaVar = new uba(context, eve.v0(null, i2, false), 0);
                fwe.h(i2, null, ubaVar);
                view = ubaVar;
                break;
            case 3:
                s66 s66Var = new s66(mh1Var.getContext(), mh1Var.c, null, false, false);
                s66Var.d.setVisibility(8);
                s66Var.a.setGravity(17);
                s66Var.h.setVisibility(8);
                s66Var.w.setVisibility(8);
                s66Var.setPadding(pm.M(11.0f), 0, pm.M(11.0f), pm.M(24.0f));
                view = s66Var;
                break;
            case 4:
                LimitPreviewView limitPreviewView = new LimitPreviewView(mh1Var.getContext(), R.drawable.filled_limit_boost, 0, 0, mh1Var.e);
                limitPreviewView.g0 = true;
                limitPreviewView.setTag(-33024);
                limitPreviewView.setPadding(0, pm.M(20.0f), 0, pm.M(20.0f));
                limitPreviewView.h(mh1Var.d, false);
                view = limitPreviewView;
                break;
            case 5:
                view = new i05(mh1Var.getContext());
                break;
            case 6:
                view = new mse(20, aveVar, viewGroup.getContext());
                break;
            case 7:
                view = new nk4(mh1Var.getContext(), 8, (byte) 0);
                break;
            case 8:
                c6 c6Var = new c6(mh1Var.getContext(), (byte) 4);
                TextView textView = new TextView(mh1Var.getContext());
                vd4.v(14.0f, lc2.V(mh1Var.M) ? 2131747770 : 2131747771, 1, textView, null);
                fwe.X(textView, eve.s6, null);
                textView.setGravity(17);
                c6Var.addView(textView, f2i.d(-1, -2.0f, 0, 0.0f, 16.0f, 0.0f, 0.0f));
                view = c6Var;
                break;
            case 9:
                rp0 rp0Var = new rp0(mh1Var.getContext(), aveVar2, b);
                rp0Var.a(eve.p6, eve.o6);
                view = rp0Var;
                break;
            case 10:
                wre wreVar = new wre(mh1Var.getContext());
                wreVar.o(R.drawable.msg_gift_premium, md6.a0("BoostingGetBoostsViaGifts", null, 2131753467, new Object[0]), false);
                wreVar.s = 64;
                int i3 = eve.k6;
                wreVar.g(i3, i3);
                view = wreVar;
                break;
            case 11:
                view = new k05(mh1Var.getContext());
                break;
            case 12:
                View gl1Var2 = new gl1(mh1Var.getContext(), null);
                gl1Var2.setPadding(gl1Var2.getPaddingLeft(), pm.M(16.0f), gl1Var2.getRight(), pm.M(8.0f));
                view = gl1Var2;
                break;
            case 13:
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = new ScrollSlidingTextTabStrip(tzaVar.getParentActivity(), aveVar);
                mh1Var.f = scrollSlidingTextTabStrip;
                int i4 = eve.oi;
                int i5 = eve.ni;
                scrollSlidingTextTabStrip.P = i4;
                scrollSlidingTextTabStrip.Q = i5;
                scrollSlidingTextTabStrip.updateColors();
                mh1Var.f.setCompactPills(true);
                ey9 ey9Var = new ey9(this, tzaVar.getParentActivity());
                mh1Var.f.setDelegate(new t25(this));
                ey9Var.addView(mh1Var.f, f2i.c(48.0f, -2));
                view = ey9Var;
                break;
            default:
                tag.b();
                return null;
        }
        return tm6.k(view, view, -1, -2);
    }
}
