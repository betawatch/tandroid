// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.Locale;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Components.Premium.LimitPreviewView;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ei1 extends ma {
    public int d = -1;
    public int e = -1;
    public final /* synthetic */ gi1 f;

    public ei1(gi1 gi1Var) {
        this.f = gi1Var;
    }

    @Override // jf9
    public final boolean D(kg9 kg9Var) {
        return ((fi1) this.f.y.get(kg9Var.b())).b;
    }

    @Override // of9
    public final int b() {
        return this.f.y.size();
    }

    @Override // of9
    public final int d(int i) {
        return ((fi1) this.f.y.get(i)).a;
    }

    @Override // of9
    public final void t(kg9 kg9Var, int i) {
        gi1 gi1Var;
        int i2;
        int i3 = kg9Var.f;
        if (i3 != 4) {
            if (i3 == 1 || i3 == 12) {
                fm1 fm1Var = (fm1) kg9Var.a;
                fm1Var.setTitle(((fi1) this.f.y.get(i)).c);
                fm1Var.c(false);
                if (kg9Var.f == 12) {
                    fm1Var.setPadding(nm.M(3.0f), fm1Var.getPaddingTop(), fm1Var.getPaddingRight(), fm1Var.getPaddingBottom());
                    return;
                }
                return;
            }
            if (i3 == 0) {
                u9b u9bVar = (u9b) kg9Var.a;
                u9bVar.a(Integer.toString(this.f.d.level), 0, null, ki6.M0(2131753114, null));
                gi1 gi1Var2 = this.f;
                nrc nrcVar = gi1Var2.d.premium_audience;
                if (nrcVar != null) {
                    double d = nrcVar.total;
                    if (d != 0.0d) {
                        u9bVar.a("≈" + ((int) this.f.d.premium_audience.part), 1, String.format(Locale.US, "%.1f", Float.valueOf((((float) nrcVar.part) / ((float) d)) * 100.0f)).concat("%"), ki6.M0(pe2.V(this.f.M) ? 2131746495 : 2131746605, null));
                        u9bVar.a(String.valueOf(this.f.d.boosts), 2, null, ki6.M0(2131753117, null));
                        ahd ahdVar = this.f.d;
                        u9bVar.a(String.valueOf(Math.max(0, ahdVar.next_level_boosts - ahdVar.boosts)), 3, null, ki6.M0(2131753112, null));
                        return;
                    }
                }
                u9bVar.a("≈0", 1, "0%", ki6.M0(pe2.V(gi1Var2.M) ? 2131746495 : 2131746605, null));
                u9bVar.a(String.valueOf(this.f.d.boosts), 2, null, ki6.M0(2131753117, null));
                ahd ahdVar2 = this.f.d;
                u9bVar.a(String.valueOf(Math.max(0, ahdVar2.next_level_boosts - ahdVar2.boosts)), 3, null, ki6.M0(2131753112, null));
                return;
            }
            if (i3 == 5) {
                TL_stories.Boost boost = ((fi1) this.f.y.get(i)).d;
                qzc b2 = gj7.w1(this.f.b).b2(Long.valueOf(boost.user_id));
                x45 x45Var = (x45) kg9Var.a;
                int i4 = boost.multiplier;
                int i5 = boost.expires;
                x45Var.e(b2, hx2.n(b2), i4 > 1 ? ki6.a0("BoostsExpireOn", null, 2131753116, ki6.r(i5, false)) : ki6.a0("BoostExpireOn", null, 2131753616, ki6.r(i5, false)), !((fi1) this.f.y.get(i)).f);
                x45Var.setStatus(boost);
                x45Var.setAvatarPadding(5);
                return;
            }
            if (i3 == 6) {
                ((jge) kg9Var.a).setText(((fi1) this.f.y.get(i)).c);
                return;
            }
            if (i3 == 9) {
                gq6 gq6Var = (gq6) kg9Var.a;
                gi1 gi1Var3 = this.f;
                if (gi1Var3.H == 0) {
                    gq6Var.b(R.drawable.arrow_more, 5, ki6.G(gi1Var3.s, "BoostingShowMoreBoosts", new Object[0]), false);
                    return;
                } else {
                    gq6Var.b(R.drawable.arrow_more, 5, ki6.G(gi1Var3.x, "BoostingShowMoreGifts", new Object[0]), false);
                    return;
                }
            }
            if (i3 == 3) {
                ((fc6) kg9Var.a).setLink(((fi1) this.f.y.get(i)).c);
                return;
            }
            if (i3 == 11) {
                gkc gkcVar = ((fi1) this.f.y.get(i)).e;
                z45 z45Var = (z45) kg9Var.a;
                if (gkcVar instanceof hkc) {
                    z45Var.e(gkcVar, ki6.G(gkcVar.quantity, "BoostingTelegramPremiumCountPlural", new Object[0]), ki6.G(gkcVar.quantity, "BoostingSubscriptionsCountPlural", ki6.G(((hkc) gkcVar).months, "PrepaidGiveawayMonths", new Object[0])), !r11.f);
                } else if (gkcVar instanceof ikc) {
                    ikc ikcVar = (ikc) gkcVar;
                    z45Var.e(gkcVar, ki6.H(',', "BoostingStarsCountPlural", (int) ikcVar.stars), ki6.G(ikcVar.quantity, "AmongWinners", new Object[0]), !r11.f);
                }
                z45Var.setImage(gkcVar);
                z45Var.setAvatarPadding(5);
                return;
            }
            if (i3 == 13) {
                int i6 = this.d;
                gi1 gi1Var4 = this.f;
                int i7 = gi1Var4.S;
                if (i6 == i7 && this.e == gi1Var4.R) {
                    return;
                }
                this.d = i7;
                this.e = gi1Var4.R;
                gi1Var4.f.g();
                gi1 gi1Var5 = this.f;
                gi1Var5.f.a(0, ki6.G(gi1Var5.S, "BoostingBoostsCount", new Object[0]), null);
                if (gj7.w1(this.f.b).r4.e2.f && (i2 = (gi1Var = this.f).R) > 0 && i2 != gi1Var.S) {
                    gi1Var.f.a(1, ki6.G(i2, "BoostingGiftsCount", new Object[0]), null);
                }
                gi1 gi1Var6 = this.f;
                gi1Var6.f.setInitialTabId(gi1Var6.H);
                this.f.f.c();
            }
        }
    }

    @Override // of9
    public final kg9 x(ViewGroup viewGroup, int i) {
        View view;
        gi1 gi1Var = this.f;
        wie wieVar = gi1Var.e;
        z9b z9bVar = gi1Var.c;
        byte b = 17;
        byte b2 = 1;
        wie wieVar2 = null;
        switch (i) {
            case 0:
                view = new u9b(gi1Var.getContext(), 2);
                break;
            case 1:
                View fm1Var = new fm1(gi1Var.getContext(), null);
                fm1Var.setPadding(fm1Var.getPaddingLeft(), nm.M(16.0f), fm1Var.getRight(), nm.M(16.0f));
                view = fm1Var;
                break;
            case 2:
                Context context = viewGroup.getContext();
                int i2 = aje.U6;
                View ykaVar = new yka(context, aje.v0(null, i2, false), 0);
                cke.h(i2, null, ykaVar);
                view = ykaVar;
                break;
            case 3:
                fc6 fc6Var = new fc6(gi1Var.getContext(), gi1Var.c, null, false, false);
                fc6Var.d.setVisibility(8);
                fc6Var.a.setGravity(17);
                fc6Var.h.setVisibility(8);
                fc6Var.w.setVisibility(8);
                fc6Var.setPadding(nm.M(11.0f), 0, nm.M(11.0f), nm.M(24.0f));
                view = fc6Var;
                break;
            case 4:
                LimitPreviewView limitPreviewView = new LimitPreviewView(gi1Var.getContext(), R.drawable.filled_limit_boost, 0, 0, gi1Var.e);
                limitPreviewView.g0 = true;
                limitPreviewView.setTag(-33024);
                limitPreviewView.setPadding(0, nm.M(20.0f), 0, nm.M(20.0f));
                limitPreviewView.h(gi1Var.d, false);
                view = limitPreviewView;
                break;
            case 5:
                view = new x45(gi1Var.getContext());
                break;
            case 6:
                view = new jge(20, wieVar, viewGroup.getContext());
                break;
            case 7:
                view = new so4(gi1Var.getContext(), 8, (byte) 0);
                break;
            case 8:
                a6 a6Var = new a6(gi1Var.getContext(), (byte) 4);
                TextView textView = new TextView(gi1Var.getContext());
                rh4.u(14.0f, pe2.V(gi1Var.M) ? 2131747803 : 2131747804, 1, textView, null);
                cke.X(textView, aje.s6, null);
                textView.setGravity(17);
                a6Var.addView(textView, nqh.d(-1, -2.0f, 0, 0.0f, 16.0f, 0.0f, 0.0f));
                view = a6Var;
                break;
            case 9:
                bq0 bq0Var = new bq0(gi1Var.getContext(), wieVar2, b2);
                bq0Var.a(aje.p6, aje.o6);
                view = bq0Var;
                break;
            case 10:
                tfe tfeVar = new tfe(gi1Var.getContext());
                tfeVar.o(R.drawable.msg_gift_premium, ki6.a0("BoostingGetBoostsViaGifts", null, 2131753467, new Object[0]), false);
                tfeVar.s = 64;
                int i3 = aje.k6;
                tfeVar.g(i3, i3);
                view = tfeVar;
                break;
            case 11:
                view = new z45(gi1Var.getContext());
                break;
            case 12:
                View fm1Var2 = new fm1(gi1Var.getContext(), null);
                fm1Var2.setPadding(fm1Var2.getPaddingLeft(), nm.M(16.0f), fm1Var2.getRight(), nm.M(8.0f));
                view = fm1Var2;
                break;
            case 13:
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = new ScrollSlidingTextTabStrip(z9bVar.getParentActivity(), wieVar);
                gi1Var.f = scrollSlidingTextTabStrip;
                int i4 = aje.oi;
                int i5 = aje.ni;
                scrollSlidingTextTabStrip.P = i4;
                scrollSlidingTextTabStrip.Q = i5;
                scrollSlidingTextTabStrip.updateColors();
                gi1Var.f.setCompactPills(true);
                u6a u6aVar = new u6a(this, z9bVar.getParentActivity());
                gi1Var.f.setDelegate(new yu9(this, b));
                u6aVar.addView(gi1Var.f, nqh.c(48.0f, -2));
                view = u6aVar;
                break;
            default:
                i1g.a();
                return null;
        }
        return ss6.i(view, view, -1, -2);
    }
}
