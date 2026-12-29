// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ko0 extends ma {
    public final ule d;
    public ch9 f;
    public qp0 h;
    public qp0 n;
    public am5 r;
    public qp0 s;
    public bxb w;
    public ArrayList e = new ArrayList();
    public final HashMap x = new HashMap();

    public ko0(ule uleVar) {
        this.d = uleVar;
        ng2 ng2Var = new ng2(this, (byte) 4);
        cn7 c0 = cn7.c0(t9f.w0);
        c0.a.b(new j20(c0, ng2Var, (byte) 11));
    }

    @Override // bh9
    public final boolean D(ci9 ci9Var) {
        int i = ci9Var.f;
        return i == 2 || i == 11 || i == 8 || i == 10 || i == 15 || i == 12 || i == 17 || i == 18;
    }

    public final int F(bxb bxbVar) {
        Integer num;
        int i;
        dxb P0 = mk7.w1(t9f.w0).P0(bxbVar.id);
        if (P0 != null && (i = P0.participants_count) > 0) {
            return i;
        }
        HashMap hashMap = this.x;
        return (hashMap.isEmpty() || (num = (Integer) hashMap.get(Long.valueOf(bxbVar.id))) == null) ? bxbVar.participants_count : num.intValue();
    }

    public final void G() {
        for (int i = 0; i < this.e.size(); i++) {
            if (((jo0) this.e.get(i)).a == 7) {
                g(i);
            }
        }
    }

    @Override // gh9
    public final int b() {
        return this.e.size();
    }

    @Override // gh9
    public final int d(int i) {
        return ((jo0) this.e.get(i)).a;
    }

    @Override // gh9
    public final void t(ci9 ci9Var, int i) {
        int i2 = ci9Var.f;
        View view = ci9Var.a;
        jo0 jo0Var = (jo0) this.e.get(i);
        if (i2 == 0) {
            am5 am5Var = (am5) view;
            this.r = am5Var;
            am5Var.setBoostViaGifsText(this.w);
            this.r.setStars(jo0Var.g);
            return;
        }
        if (i2 == 2) {
            np0 np0Var = (np0) view;
            byte b = jo0Var.l;
            int i3 = jo0Var.i;
            k2d k2dVar = (k2d) jo0Var.f;
            boolean z = jo0Var.b;
            cg0 cg0Var = np0Var.c;
            ule uleVar = np0Var.a;
            eh0 eh0Var = np0Var.d;
            bwa bwaVar = np0Var.e;
            sd0 sd0Var = np0Var.b;
            boolean z2 = np0Var.s == b;
            np0Var.s = b;
            if (b == 0) {
                eh0Var.k(fj6.M0(2131753496, null));
                np0Var.setSubtitle(fj6.M0(2131753122, null));
                ane.W(bwaVar, yle.l5, uleVar);
                sd0Var.f(16);
                sd0Var.h(-15292942, -15630089);
                np0Var.setDivider(true);
                ane.Z(np0Var, np0Var.getContext(), R.drawable.greydivider_bottom, yle.V6);
            } else if (b == 1) {
                eh0Var.k(fj6.M0(2131753548, null));
                if (i3 == 1 && k2dVar != null) {
                    np0Var.setSubtitle(np0Var.e(h50.f(bwaVar, faf.r(k2dVar), false, null, 0)));
                } else if (i3 > 0) {
                    np0Var.setSubtitle(np0Var.e(fj6.G(i3, "Recipient", new Object[0])));
                } else {
                    np0Var.setSubtitle(np0Var.e(fj6.M0(2131753240, null)));
                }
                ane.W(bwaVar, yle.h5, uleVar);
                sd0Var.f(6);
                sd0Var.h(-3905294, -6923014);
                np0Var.setDivider(false);
                ane.Z(np0Var, np0Var.getContext(), R.drawable.greydivider_top, yle.V6);
            } else if (b == 2) {
                eh0Var.k(fj6.M0(2131753287, null));
                if (i3 == 1 && k2dVar != null) {
                    np0Var.setSubtitle(np0Var.e(h50.f(bwaVar, faf.r(k2dVar), false, null, 0)));
                } else if (i3 > 0) {
                    np0Var.setSubtitle(np0Var.e(fj6.G(i3, "Recipient", new Object[0])));
                } else {
                    np0Var.setSubtitle(np0Var.e(fj6.M0(2131753122, null)));
                }
                ane.W(bwaVar, yle.h5, uleVar);
                sd0Var.f(25);
                sd0Var.h(-3905294, -6923014);
                np0Var.setDivider(true);
                ane.Z(np0Var, np0Var.getContext(), R.drawable.greydivider_bottom, yle.V6);
            } else if (b == 3) {
                eh0Var.k(pie.b(fj6.M0(2131753212, null)));
                np0Var.setSubtitle(fj6.M0(2131753122, null));
                ane.W(bwaVar, yle.l5, uleVar);
                sd0Var.f(26);
                sd0Var.h(-146917, -625593);
                np0Var.setDivider(false);
                ane.Z(np0Var, np0Var.getContext(), R.drawable.greydivider_top, yle.V6);
            }
            np0Var.f.a(z, z2);
            cg0Var.setImageDrawable(sd0Var);
            cg0Var.setRoundRadius(nm.M(20.0f));
            return;
        }
        if (i2 == 5) {
            bxa bxaVar = (bxa) view;
            List list = jo0Var.k;
            int i4 = jo0Var.i;
            bxaVar.getClass();
            String[] strArr = new String[list.size()];
            for (int i5 = 0; i5 < list.size(); i5++) {
                strArr[i5] = String.valueOf((Integer) list.get(i5));
            }
            bxaVar.a.b(i4, null, strArr);
            bxaVar.setCallBack(this.h);
            return;
        }
        if (i2 == 6) {
            ((bm5) view).setText(jo0Var.c);
            return;
        }
        if (i2 == 7) {
            eje ejeVar = (eje) view;
            ejeVar.setText(jo0Var.c);
            ejeVar.setBackground(jo0Var.g);
            return;
        }
        switch (i2) {
            case 9:
                ca2 ca2Var = (ca2) view;
                g8c g8cVar = jo0Var.d;
                if (g8cVar == null) {
                    bxb bxbVar = jo0Var.e;
                    ca2Var.f(bxbVar, jo0Var.i, jo0Var.g, F(bxbVar));
                } else if (g8cVar instanceof m8c) {
                    bxb O0 = mk7.w1(t9f.w0).O0(Long.valueOf(g8cVar.chat_id));
                    ca2Var.f(O0, jo0Var.i, jo0Var.g, F(O0));
                } else if (g8cVar instanceof i8c) {
                    bxb O02 = mk7.w1(t9f.w0).O0(Long.valueOf(g8cVar.channel_id));
                    ca2Var.f(O02, jo0Var.i, jo0Var.g, F(O02));
                }
                ca2Var.setChatDeleteListener(this.n);
                break;
            case 10:
                ((fb3) view).setDate(jo0Var.h);
                break;
            case 11:
                x88 x88Var = (x88) view;
                byte b2 = jo0Var.l;
                boolean z3 = jo0Var.b;
                boolean z4 = jo0Var.g;
                List list2 = (List) jo0Var.f;
                bxb bxbVar2 = this.w;
                eh0 eh0Var2 = x88Var.d;
                x88Var.s = b2;
                boolean V = qe2.V(bxbVar2);
                if (b2 == 0) {
                    eh0Var2.k(fj6.a0(null, null, V ? 2131753553 : 2131753554, new Object[0]));
                } else if (b2 == 1) {
                    eh0Var2.k(fj6.a0(null, null, V ? 2131753291 : 2131753292, new Object[0]));
                }
                x88Var.f.a(z3, false);
                x88Var.setDivider(z4);
                ane.W(x88Var.e, yle.h5, x88Var.a);
                if (list2.size() == 0) {
                    x88Var.setSubtitle(x88Var.e(fj6.M0(2131753477, null)));
                    break;
                } else if (list2.size() <= 3) {
                    if (list2.size() == 1) {
                        x88Var.setSubtitle(x88Var.e(fj6.a0("BoostingFromAllCountries1", null, 2131753476, ((nbd) list2.get(0)).default_name)));
                        break;
                    } else if (list2.size() == 2) {
                        x88Var.setSubtitle(x88Var.e(fj6.a0("BoostingFromAllCountries2", null, 2131753475, ((nbd) list2.get(0)).default_name, ((nbd) list2.get(1)).default_name)));
                        break;
                    } else {
                        x88Var.setSubtitle(x88Var.e(fj6.a0("BoostingFromAllCountries3", null, 2131753474, ((nbd) list2.get(0)).default_name, ((nbd) list2.get(1)).default_name, ((nbd) list2.get(2)).default_name)));
                        break;
                    }
                } else {
                    x88Var.setSubtitle(x88Var.e(fj6.G(list2.size(), "BoostingFromCountriesCount", new Object[0])));
                    break;
                }
            case 12:
                sv3 sv3Var = (sv3) view;
                TLObject tLObject = jo0Var.m;
                int i6 = jo0Var.i;
                int i7 = jo0Var.j;
                long j = jo0Var.h;
                CharSequence charSequence = jo0Var.c;
                boolean z5 = jo0Var.g;
                boolean z6 = jo0Var.b;
                sv3Var.w = tLObject;
                eh0 eh0Var3 = sv3Var.d;
                if (i6 >= 12) {
                    eh0Var3.k(fj6.G(1, "Years", new Object[0]));
                } else {
                    eh0Var3.k(fj6.G(i6, "Months", new Object[0]));
                }
                StringBuilder sb = new StringBuilder();
                sb.append(ck0.h().e(i7 > 0 ? j / i7 : j, charSequence.toString()));
                sb.append(" x ");
                sb.append(i7);
                sv3Var.setSubtitle(sb.toString());
                bwa bwaVar2 = sv3Var.s;
                ck0 h = ck0.h();
                if (i7 <= 0) {
                    j = 0;
                }
                bwaVar2.l(h.e(j, charSequence.toString()), false);
                sv3Var.setDivider(z5);
                sv3Var.f.a(z6, false);
                break;
            case 13:
                hpb hpbVar = (hpb) view;
                hpbVar.setText(jo0Var.c);
                int i8 = jo0Var.i;
                vo voVar = hpbVar.r;
                String G = i8 > 0 ? fj6.G(i8, "BoostingBoostsCountTitle", Integer.valueOf(i8)) : "";
                voVar.a();
                voVar.c(G, true, true);
                break;
            case 14:
                ((op0) view).setGiveaway((ymc) jo0Var.f);
                break;
            case 15:
                brb brbVar = (brb) view;
                CharSequence charSequence2 = jo0Var.c;
                boolean z7 = jo0Var.b;
                boolean z8 = jo0Var.g;
                brbVar.O = jo0Var.l;
                brbVar.f(charSequence2, z7, z8);
                break;
            case 16:
                f74 f74Var = (f74) view;
                f74Var.setCount(jo0Var.i);
                f74Var.setAfterTextChangedListener(this.s);
                break;
            case 17:
                z4b z4bVar = (z4b) view;
                TLObject tLObject2 = jo0Var.m;
                etc etcVar = tLObject2 != null ? (etc) tLObject2 : null;
                int i9 = jo0Var.i;
                long j2 = jo0Var.h;
                boolean z9 = jo0Var.b;
                TextView textView = z4bVar.f;
                vo voVar2 = z4bVar.e;
                boolean z10 = z4bVar.r == etcVar;
                z4bVar.a.a(z9, z10);
                z4bVar.r = etcVar;
                if (z10) {
                    voVar2.a();
                }
                vo voVar3 = z4bVar.d;
                if (etcVar == null) {
                    voVar3.c(z4bVar.h, false, true);
                    voVar2.c(z4bVar.n, z10, true);
                    textView.setText("");
                } else {
                    voVar3.c(fj6.H(' ', "GiveawayStars", (int) etcVar.stars), false, true);
                    voVar2.c(fj6.H(',', "BoostingStarOptionPerUser", (int) j2), z10, true);
                    textView.setText(ck0.h().e(etcVar.amount, etcVar.currency));
                }
                int i10 = i9 + 1;
                z4bVar.s = i10;
                if (!z10) {
                    z4bVar.w.f(true, i10);
                }
                z4bVar.invalidate();
                break;
        }
    }

    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = viewGroup.getContext();
        ule uleVar = this.d;
        switch (i) {
            case 2:
                view = new np0(context, uleVar);
                break;
            case 3:
                view = new View(context);
                break;
            case 4:
                int i2 = yle.U6;
                View tmaVar = new tma(context, yle.u0(i2, uleVar), 0);
                ane.h(i2, uleVar, tmaVar);
                view = tmaVar;
                break;
            case 5:
                view = new bxa(context, uleVar);
                break;
            case 6:
                View bm5Var = new bm5(context, yle.F6, 21, 15, 3, false, false, this.d);
                ane.h(yle.b5, uleVar, bm5Var);
                view = bm5Var;
                break;
            case 7:
                view = new eje(context, uleVar);
                break;
            case 8:
                view = new pa(context, uleVar);
                break;
            case 9:
                view = new ca2(context, uleVar);
                break;
            case 10:
                view = new fb3(context, uleVar);
                break;
            case 11:
                x88 x88Var = new x88(context, uleVar);
                x88Var.c.setVisibility(8);
                view = x88Var;
                break;
            case 12:
                view = new sv3(context, uleVar);
                break;
            case 13:
                View hpbVar = new hpb(context, uleVar);
                ane.h(yle.b5, uleVar, hpbVar);
                view = hpbVar;
                break;
            case 14:
                view = new op0(context, uleVar);
                break;
            case 15:
                brb brbVar = new brb(context, uleVar);
                brbVar.setHeight(50);
                view = brbVar;
                break;
            case 16:
                view = new f74(context, uleVar);
                break;
            case 17:
                view = new z4b(context, uleVar);
                break;
            case 18:
                u8b u8bVar = new u8b(context);
                String M0 = fj6.M0(2131747368, null);
                boolean z = u8bVar.c == -1;
                u8bVar.c = -1;
                vo voVar = u8bVar.a;
                voVar.c(M0, z, true);
                int i3 = yle.i6;
                yle.t0(i3);
                ane.U(voVar, i3, null);
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                ImageView imageView = u8bVar.b;
                ane.s(imageView, i3, null, mode);
                if (z) {
                    imageView.animate().rotation(0.0f).setDuration(340L).setInterpolator(i63.h);
                } else {
                    imageView.setRotation(0.0f);
                }
                u8bVar.d = false;
                u8bVar.setWillNotDraw(true);
                view = u8bVar;
                break;
            default:
                view = new am5(context, uleVar);
                break;
        }
        return zt6.i(view, view, -1, -2);
    }
}
