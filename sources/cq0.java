// default package

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import j$.util.Objects;
import java.util.Locale;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class cq0 extends ma {
    public final /* synthetic */ hq0 d;

    public cq0(hq0 hq0Var) {
        this.d = hq0Var;
    }

    @Override // jf9
    public final boolean D(kg9 kg9Var) {
        return ((gq0) this.d.g0.get(kg9Var.b())).b;
    }

    @Override // of9
    public final int b() {
        return this.d.g0.size();
    }

    @Override // of9
    public final int d(int i) {
        return ((gq0) this.d.g0.get(i)).a;
    }

    @Override // of9
    public final void t(kg9 kg9Var, int i) {
        hq0 hq0Var;
        int i2;
        int i3 = kg9Var.f;
        if (i3 == 4 || i3 == 14 || i3 == 15) {
            return;
        }
        if (i3 == 1 || i3 == 12 || i3 == 16) {
            fm1 fm1Var = (fm1) kg9Var.a;
            fm1Var.setTitle(((gq0) this.d.g0.get(i)).c);
            fm1Var.c(false);
            if (kg9Var.f == 12) {
                fm1Var.setPadding(nm.M(3.0f), fm1Var.getPaddingTop(), fm1Var.getPaddingRight(), fm1Var.getPaddingBottom());
                return;
            }
            return;
        }
        if (i3 == 0) {
            u9b u9bVar = (u9b) kg9Var.a;
            u9bVar.a(Integer.toString(this.d.X.level), 0, null, ki6.M0(2131753114, null));
            hq0 hq0Var2 = this.d;
            nrc nrcVar = hq0Var2.X.premium_audience;
            if (nrcVar != null) {
                double d = nrcVar.total;
                if (d != 0.0d) {
                    u9bVar.a("≈" + ((int) this.d.X.premium_audience.part), 1, String.format(Locale.US, "%.1f", Float.valueOf((((float) nrcVar.part) / ((float) d)) * 100.0f)).concat("%"), ki6.M0(pe2.V(this.d.m0) ? 2131746495 : 2131746605, null));
                    u9bVar.a(String.valueOf(this.d.X.boosts), 2, null, ki6.M0(2131753117, null));
                    ahd ahdVar = this.d.X;
                    u9bVar.a(String.valueOf(Math.max(0, ahdVar.next_level_boosts - ahdVar.boosts)), 3, null, ki6.M0(2131753112, null));
                    u9bVar.setPadding(nm.M(23.0f), u9bVar.getPaddingTop(), nm.M(23.0f), u9bVar.getPaddingBottom());
                    return;
                }
            }
            u9bVar.a("~0", 1, "0%", ki6.M0(pe2.V(hq0Var2.m0) ? 2131746495 : 2131746605, null));
            u9bVar.a(String.valueOf(this.d.X.boosts), 2, null, ki6.M0(2131753117, null));
            ahd ahdVar2 = this.d.X;
            u9bVar.a(String.valueOf(Math.max(0, ahdVar2.next_level_boosts - ahdVar2.boosts)), 3, null, ki6.M0(2131753112, null));
            u9bVar.setPadding(nm.M(23.0f), u9bVar.getPaddingTop(), nm.M(23.0f), u9bVar.getPaddingBottom());
            return;
        }
        if (i3 == 5) {
            TL_stories.Boost boost = ((gq0) this.d.g0.get(i)).d;
            qzc b2 = gj7.w1(this.d.W).b2(Long.valueOf(boost.user_id));
            x45 x45Var = (x45) kg9Var.a;
            int i4 = boost.multiplier;
            long j = boost.expires;
            x45Var.e(b2, hx2.n(b2), i4 > 1 ? ki6.a0("BoostsExpireOn", null, 2131753116, ki6.r(j, false)) : ki6.a0("BoostExpireOn", null, 2131753616, ki6.r(j, false)), !((gq0) this.d.g0.get(i)).f);
            x45Var.setStatus(boost);
            x45Var.setAvatarPadding(5);
            return;
        }
        if (i3 == 6) {
            jge jgeVar = (jge) kg9Var.a;
            jgeVar.setText(((gq0) this.d.g0.get(i)).c);
            jgeVar.setTextColor(aje.q1(0.875f, -1));
            return;
        }
        if (i3 == 9) {
            gq6 gq6Var = (gq6) kg9Var.a;
            hq0 hq0Var3 = this.d;
            if (hq0Var3.h0 == 0) {
                gq6Var.b(R.drawable.arrow_more, 5, ki6.G(hq0Var3.d0, "BoostingShowMoreBoosts", new Object[0]), false);
                return;
            } else {
                gq6Var.b(R.drawable.arrow_more, 5, ki6.G(hq0Var3.f0, "BoostingShowMoreGifts", new Object[0]), false);
                return;
            }
        }
        if (i3 == 3) {
            ((fc6) kg9Var.a).setLink(((gq0) this.d.g0.get(i)).c);
            return;
        }
        if (i3 == 11) {
            gkc gkcVar = ((gq0) this.d.g0.get(i)).e;
            z45 z45Var = (z45) kg9Var.a;
            if (gkcVar instanceof hkc) {
                z45Var.e(gkcVar, ki6.G(gkcVar.quantity, "BoostingTelegramPremiumCountPlural", new Object[0]), ki6.G(gkcVar.quantity, "BoostingSubscriptionsCountPlural", ki6.G(((hkc) gkcVar).months, "PrepaidGiveawayMonths", new Object[0])), !r12.f);
            } else if (gkcVar instanceof ikc) {
                ikc ikcVar = (ikc) gkcVar;
                z45Var.e(gkcVar, ki6.H(',', "BoostingStarsCountPlural", (int) ikcVar.stars), ki6.G(ikcVar.quantity, "AmongWinners", new Object[0]), !r12.f);
            }
            z45Var.setImage(gkcVar);
            z45Var.setAvatarPadding(5);
            return;
        }
        if (i3 == 13) {
            if (this.d.Z.getTag() == null || ((Integer) this.d.Z.getTag()).intValue() != Objects.hash(Integer.valueOf(this.d.s0), Integer.valueOf(this.d.r0))) {
                hq0 hq0Var4 = this.d;
                hq0Var4.Z.setTag(Integer.valueOf(Objects.hash(Integer.valueOf(hq0Var4.s0), Integer.valueOf(this.d.r0))));
                this.d.Z.g();
                hq0 hq0Var5 = this.d;
                hq0Var5.Z.a(0, ki6.G(hq0Var5.s0, "BoostingBoostsCount", new Object[0]), null);
                if (gj7.w1(this.d.W).r4.e2.f && (i2 = (hq0Var = this.d).r0) > 0 && i2 != hq0Var.s0) {
                    hq0Var.Z.a(1, ki6.G(i2, "BoostingGiftsCount", new Object[0]), null);
                }
                hq0 hq0Var6 = this.d;
                hq0Var6.Z.setInitialTabId(hq0Var6.h0);
                this.d.Z.c();
            }
        }
    }

    @Override // of9
    public final kg9 x(ViewGroup viewGroup, int i) {
        ViewGroup u9bVar;
        View view;
        wie wieVar;
        wie wieVar2;
        wie wieVar3 = null;
        byte b = 0;
        hq0 hq0Var = this.d;
        switch (i) {
            case 0:
                u9bVar = new u9b(hq0Var.getParentActivity(), 2);
                view = u9bVar;
                return ss6.i(view, view, -1, -2);
            case 1:
            case 16:
                fm1 fm1Var = new fm1(hq0Var.getParentActivity(), null);
                fm1Var.setPadding(fm1Var.getPaddingLeft(), nm.M(16.0f), fm1Var.getRight(), nm.M(16.0f));
                view = fm1Var;
                return ss6.i(view, view, -1, -2);
            case 2:
                view = new yka(viewGroup.getContext(), 0, 0);
                return ss6.i(view, view, -1, -2);
            case 3:
                fc6 fc6Var = new fc6(hq0Var.getParentActivity(), hq0Var, null, false, false);
                fc6Var.d.setVisibility(8);
                fc6Var.a.setGravity(17);
                fc6Var.h.setVisibility(8);
                fc6Var.w.setVisibility(8);
                fc6Var.setPadding(nm.M(11.0f), 0, nm.M(11.0f), nm.M(24.0f));
                view = fc6Var;
                return ss6.i(view, view, -1, -2);
            case 4:
            default:
                i1g.a();
                return null;
            case 5:
                view = new x45(hq0Var.getParentActivity());
                return ss6.i(view, view, -1, -2);
            case 6:
                Context context = viewGroup.getContext();
                wieVar = ((e) hq0Var).resourceProvider;
                view = new jge(20, wieVar, context);
                return ss6.i(view, view, -1, -2);
            case 7:
                view = new so4(hq0Var.getParentActivity(), 8, (byte) 0);
                return ss6.i(view, view, -1, -2);
            case 8:
                u9bVar = new a6(hq0Var.getParentActivity(), (byte) 2);
                TextView textView = new TextView(hq0Var.getParentActivity());
                rh4.u(14.0f, pe2.V(hq0Var.m0) ? 2131747803 : 2131747804, 1, textView, null);
                cke.X(textView, aje.s6, null);
                textView.setGravity(17);
                u9bVar.addView(textView, nqh.d(-1, -2.0f, 0, 0.0f, 16.0f, 0.0f, 0.0f));
                view = u9bVar;
                return ss6.i(view, view, -1, -2);
            case 9:
                bq0 bq0Var = new bq0(hq0Var.getParentActivity(), wieVar3, b);
                bq0Var.a(aje.p6, aje.o6);
                view = bq0Var;
                return ss6.i(view, view, -1, -2);
            case 10:
                tfe tfeVar = new tfe(hq0Var.getParentActivity());
                tfeVar.o(R.drawable.msg_gift_premium, ki6.a0(null, null, 2131753467, new Object[0]), false);
                tfeVar.s = 64;
                int i2 = aje.k6;
                tfeVar.g(i2, i2);
                view = tfeVar;
                return ss6.i(view, view, -1, -2);
            case 11:
                view = new z45(hq0Var.getParentActivity());
                return ss6.i(view, view, -1, -2);
            case 12:
                fm1 fm1Var2 = new fm1(hq0Var.getParentActivity(), null);
                fm1Var2.setPadding(fm1Var2.getPaddingLeft(), nm.M(16.0f), fm1Var2.getRight(), nm.M(8.0f));
                view = fm1Var2;
                return ss6.i(view, view, -1, -2);
            case 13:
                Activity parentActivity = hq0Var.getParentActivity();
                wieVar2 = ((e) hq0Var).resourceProvider;
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = new ScrollSlidingTextTabStrip(parentActivity, wieVar2);
                hq0Var.Z = scrollSlidingTextTabStrip;
                int i3 = aje.oi;
                int i4 = aje.ni;
                scrollSlidingTextTabStrip.P = i3;
                scrollSlidingTextTabStrip.Q = i4;
                scrollSlidingTextTabStrip.updateColors();
                hq0Var.Z.setCompactPills(true);
                u6a u6aVar = new u6a(this, hq0Var.getParentActivity());
                hq0Var.Z.setDelegate(new yu9((Object) this, (byte) 11));
                u6aVar.addView(hq0Var.Z, nqh.c(48.0f, -2));
                view = u6aVar;
                return ss6.i(view, view, -1, -2);
            case 14:
                view = hq0Var.w0(hq0Var.getParentActivity());
                return ss6.i(view, view, -1, -2);
            case 15:
                ub ubVar = new ub((byte) 1, hq0Var.getParentActivity(), this);
                ubVar.setTag(-33024);
                view = ubVar;
                return ss6.i(view, view, -1, -2);
        }
    }
}
