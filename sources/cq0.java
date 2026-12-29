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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class cq0 extends ma {
    public final /* synthetic */ hq0 d;

    public cq0(hq0 hq0Var) {
        this.d = hq0Var;
    }

    @Override // bh9
    public final boolean D(ci9 ci9Var) {
        return ((gq0) this.d.g0.get(ci9Var.b())).b;
    }

    @Override // gh9
    public final int b() {
        return this.d.g0.size();
    }

    @Override // gh9
    public final int d(int i) {
        return ((gq0) this.d.g0.get(i)).a;
    }

    @Override // gh9
    public final void t(ci9 ci9Var, int i) {
        hq0 hq0Var;
        int i2;
        int i3 = ci9Var.f;
        if (i3 == 4 || i3 == 14 || i3 == 15) {
            return;
        }
        if (i3 == 1 || i3 == 12 || i3 == 16) {
            gm1 gm1Var = (gm1) ci9Var.a;
            gm1Var.setTitle(((gq0) this.d.g0.get(i)).c);
            gm1Var.c(false);
            if (ci9Var.f == 12) {
                gm1Var.setPadding(nm.M(3.0f), gm1Var.getPaddingTop(), gm1Var.getPaddingRight(), gm1Var.getPaddingBottom());
                return;
            }
            return;
        }
        if (i3 == 0) {
            nbb nbbVar = (nbb) ci9Var.a;
            nbbVar.a(Integer.toString(this.d.X.level), 0, null, fj6.M0(2131753114, null));
            hq0 hq0Var2 = this.d;
            fuc fucVar = hq0Var2.X.premium_audience;
            if (fucVar != null) {
                double d = fucVar.total;
                if (d != 0.0d) {
                    nbbVar.a("≈" + ((int) this.d.X.premium_audience.part), 1, String.format(Locale.US, "%.1f", Float.valueOf((((float) fucVar.part) / ((float) d)) * 100.0f)).concat("%"), fj6.M0(qe2.V(this.d.m0) ? 2131746462 : 2131746572, null));
                    nbbVar.a(String.valueOf(this.d.X.boosts), 2, null, fj6.M0(2131753117, null));
                    ujd ujdVar = this.d.X;
                    nbbVar.a(String.valueOf(Math.max(0, ujdVar.next_level_boosts - ujdVar.boosts)), 3, null, fj6.M0(2131753112, null));
                    nbbVar.setPadding(nm.M(23.0f), nbbVar.getPaddingTop(), nm.M(23.0f), nbbVar.getPaddingBottom());
                    return;
                }
            }
            nbbVar.a("~0", 1, "0%", fj6.M0(qe2.V(hq0Var2.m0) ? 2131746462 : 2131746572, null));
            nbbVar.a(String.valueOf(this.d.X.boosts), 2, null, fj6.M0(2131753117, null));
            ujd ujdVar2 = this.d.X;
            nbbVar.a(String.valueOf(Math.max(0, ujdVar2.next_level_boosts - ujdVar2.boosts)), 3, null, fj6.M0(2131753112, null));
            nbbVar.setPadding(nm.M(23.0f), nbbVar.getPaddingTop(), nm.M(23.0f), nbbVar.getPaddingBottom());
            return;
        }
        if (i3 == 5) {
            TL_stories.Boost boost = ((gq0) this.d.g0.get(i)).d;
            k2d b2 = mk7.w1(this.d.W).b2(Long.valueOf(boost.user_id));
            y45 y45Var = (y45) ci9Var.a;
            int i4 = boost.multiplier;
            long j = boost.expires;
            y45Var.e(b2, jx2.n(b2), i4 > 1 ? fj6.a0("BoostsExpireOn", null, 2131753116, fj6.r(j, false)) : fj6.a0("BoostExpireOn", null, 2131753616, fj6.r(j, false)), !((gq0) this.d.g0.get(i)).f);
            y45Var.setStatus(boost);
            y45Var.setAvatarPadding(5);
            return;
        }
        if (i3 == 6) {
            fje fjeVar = (fje) ci9Var.a;
            fjeVar.setText(((gq0) this.d.g0.get(i)).c);
            fjeVar.setTextColor(yle.q1(0.875f, -1));
            return;
        }
        if (i3 == 9) {
            br6 br6Var = (br6) ci9Var.a;
            hq0 hq0Var3 = this.d;
            if (hq0Var3.h0 == 0) {
                br6Var.b(R.drawable.arrow_more, 5, fj6.G(hq0Var3.d0, "BoostingShowMoreBoosts", new Object[0]), false);
                return;
            } else {
                br6Var.b(R.drawable.arrow_more, 5, fj6.G(hq0Var3.f0, "BoostingShowMoreGifts", new Object[0]), false);
                return;
            }
        }
        if (i3 == 3) {
            ((jc6) ci9Var.a).setLink(((gq0) this.d.g0.get(i)).c);
            return;
        }
        if (i3 == 11) {
            ymc ymcVar = ((gq0) this.d.g0.get(i)).e;
            a55 a55Var = (a55) ci9Var.a;
            if (ymcVar instanceof zmc) {
                a55Var.e(ymcVar, fj6.G(ymcVar.quantity, "BoostingTelegramPremiumCountPlural", new Object[0]), fj6.G(ymcVar.quantity, "BoostingSubscriptionsCountPlural", fj6.G(((zmc) ymcVar).months, "PrepaidGiveawayMonths", new Object[0])), !r12.f);
            } else if (ymcVar instanceof anc) {
                anc ancVar = (anc) ymcVar;
                a55Var.e(ymcVar, fj6.H(',', "BoostingStarsCountPlural", (int) ancVar.stars), fj6.G(ancVar.quantity, "AmongWinners", new Object[0]), !r12.f);
            }
            a55Var.setImage(ymcVar);
            a55Var.setAvatarPadding(5);
            return;
        }
        if (i3 == 13) {
            if (this.d.Z.getTag() == null || ((Integer) this.d.Z.getTag()).intValue() != Objects.hash(Integer.valueOf(this.d.s0), Integer.valueOf(this.d.r0))) {
                hq0 hq0Var4 = this.d;
                hq0Var4.Z.setTag(Integer.valueOf(Objects.hash(Integer.valueOf(hq0Var4.s0), Integer.valueOf(this.d.r0))));
                this.d.Z.g();
                hq0 hq0Var5 = this.d;
                hq0Var5.Z.a(0, fj6.G(hq0Var5.s0, "BoostingBoostsCount", new Object[0]), null);
                if (mk7.w1(this.d.W).r4.g2.f && (i2 = (hq0Var = this.d).r0) > 0 && i2 != hq0Var.s0) {
                    hq0Var.Z.a(1, fj6.G(i2, "BoostingGiftsCount", new Object[0]), null);
                }
                hq0 hq0Var6 = this.d;
                hq0Var6.Z.setInitialTabId(hq0Var6.h0);
                this.d.Z.c();
            }
        }
    }

    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        ViewGroup nbbVar;
        View view;
        ule uleVar;
        ule uleVar2;
        ule uleVar3 = null;
        byte b = 0;
        hq0 hq0Var = this.d;
        switch (i) {
            case 0:
                nbbVar = new nbb(hq0Var.getParentActivity(), 2);
                view = nbbVar;
                return zt6.i(view, view, -1, -2);
            case 1:
            case 16:
                gm1 gm1Var = new gm1(hq0Var.getParentActivity(), null);
                gm1Var.setPadding(gm1Var.getPaddingLeft(), nm.M(16.0f), gm1Var.getRight(), nm.M(16.0f));
                view = gm1Var;
                return zt6.i(view, view, -1, -2);
            case 2:
                view = new tma(viewGroup.getContext(), 0, 0);
                return zt6.i(view, view, -1, -2);
            case 3:
                jc6 jc6Var = new jc6(hq0Var.getParentActivity(), hq0Var, null, false, false);
                jc6Var.d.setVisibility(8);
                jc6Var.a.setGravity(17);
                jc6Var.h.setVisibility(8);
                jc6Var.w.setVisibility(8);
                jc6Var.setPadding(nm.M(11.0f), 0, nm.M(11.0f), nm.M(24.0f));
                view = jc6Var;
                return zt6.i(view, view, -1, -2);
            case 4:
            default:
                i3g.b();
                return null;
            case 5:
                view = new y45(hq0Var.getParentActivity());
                return zt6.i(view, view, -1, -2);
            case 6:
                Context context = viewGroup.getContext();
                uleVar = ((e) hq0Var).resourceProvider;
                view = new fje(20, uleVar, context);
                return zt6.i(view, view, -1, -2);
            case 7:
                view = new to4(hq0Var.getParentActivity(), 8, (byte) 0);
                return zt6.i(view, view, -1, -2);
            case 8:
                nbbVar = new a6(hq0Var.getParentActivity(), (byte) 2);
                TextView textView = new TextView(hq0Var.getParentActivity());
                sh4.u(14.0f, qe2.V(hq0Var.m0) ? 2131747770 : 2131747771, 1, textView, null);
                ane.X(textView, yle.s6, null);
                textView.setGravity(17);
                nbbVar.addView(textView, euh.d(-1, -2.0f, 0, 0.0f, 16.0f, 0.0f, 0.0f));
                view = nbbVar;
                return zt6.i(view, view, -1, -2);
            case 9:
                bq0 bq0Var = new bq0(hq0Var.getParentActivity(), uleVar3, b);
                bq0Var.a(yle.p6, yle.o6);
                view = bq0Var;
                return zt6.i(view, view, -1, -2);
            case 10:
                pie pieVar = new pie(hq0Var.getParentActivity());
                pieVar.o(R.drawable.msg_gift_premium, fj6.a0(null, null, 2131753467, new Object[0]), false);
                pieVar.s = 64;
                int i2 = yle.k6;
                pieVar.g(i2, i2);
                view = pieVar;
                return zt6.i(view, view, -1, -2);
            case 11:
                view = new a55(hq0Var.getParentActivity());
                return zt6.i(view, view, -1, -2);
            case 12:
                gm1 gm1Var2 = new gm1(hq0Var.getParentActivity(), null);
                gm1Var2.setPadding(gm1Var2.getPaddingLeft(), nm.M(16.0f), gm1Var2.getRight(), nm.M(8.0f));
                view = gm1Var2;
                return zt6.i(view, view, -1, -2);
            case 13:
                Activity parentActivity = hq0Var.getParentActivity();
                uleVar2 = ((e) hq0Var).resourceProvider;
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = new ScrollSlidingTextTabStrip(parentActivity, uleVar2);
                hq0Var.Z = scrollSlidingTextTabStrip;
                int i3 = yle.oi;
                int i4 = yle.ni;
                scrollSlidingTextTabStrip.P = i3;
                scrollSlidingTextTabStrip.Q = i4;
                scrollSlidingTextTabStrip.updateColors();
                hq0Var.Z.setCompactPills(true);
                p8a p8aVar = new p8a(this, hq0Var.getParentActivity());
                hq0Var.Z.setDelegate(new sw9((Object) this, (byte) 11));
                p8aVar.addView(hq0Var.Z, euh.c(48.0f, -2));
                view = p8aVar;
                return zt6.i(view, view, -1, -2);
            case 14:
                view = hq0Var.w0(hq0Var.getParentActivity());
                return zt6.i(view, view, -1, -2);
            case 15:
                ub ubVar = new ub((byte) 1, hq0Var.getParentActivity(), this);
                ubVar.setTag(-33024);
                view = ubVar;
                return zt6.i(view, view, -1, -2);
        }
    }
}
