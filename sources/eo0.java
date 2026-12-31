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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class eo0 extends oa {
    public final wue d;
    public rb9 f;
    public jp0 h;
    public jp0 n;
    public wi5 r;
    public jp0 s;
    public iqb w;
    public ArrayList e = new ArrayList();
    public final HashMap x = new HashMap();

    public eo0(wue wueVar) {
        this.d = wueVar;
        af2 af2Var = new af2(this, (byte) 4);
        wi7 c0 = wi7.c0(zhf.w0);
        c0.a.b(new e20(c0, af2Var, (byte) 11));
    }

    @Override // qb9
    public final boolean D(rc9 rc9Var) {
        int i = rc9Var.f;
        return i == 2 || i == 11 || i == 8 || i == 10 || i == 15 || i == 12 || i == 17 || i == 18;
    }

    public final int F(iqb iqbVar) {
        Integer num;
        int i;
        lqb P0 = gg7.w1(zhf.w0).P0(iqbVar.id);
        if (P0 != null && (i = P0.participants_count) > 0) {
            return i;
        }
        HashMap hashMap = this.x;
        return (hashMap.isEmpty() || (num = (Integer) hashMap.get(Long.valueOf(iqbVar.id))) == null) ? iqbVar.participants_count : num.intValue();
    }

    public final void G() {
        for (int i = 0; i < this.e.size(); i++) {
            if (((do0) this.e.get(i)).a == 7) {
                g(i);
            }
        }
    }

    @Override // vb9
    public final int b() {
        return this.e.size();
    }

    @Override // vb9
    public final int d(int i) {
        return ((do0) this.e.get(i)).a;
    }

    @Override // vb9
    public final void t(rc9 rc9Var, int i) {
        int i2 = rc9Var.f;
        View view = rc9Var.a;
        do0 do0Var = (do0) this.e.get(i);
        if (i2 == 0) {
            wi5 wi5Var = (wi5) view;
            this.r = wi5Var;
            wi5Var.setBoostViaGifsText(this.w);
            this.r.setStars(do0Var.g);
            return;
        }
        if (i2 == 2) {
            gp0 gp0Var = (gp0) view;
            byte b = do0Var.l;
            int i3 = do0Var.i;
            s8d s8dVar = (s8d) do0Var.f;
            boolean z = do0Var.b;
            wf0 wf0Var = gp0Var.c;
            wue wueVar = gp0Var.a;
            yg0 yg0Var = gp0Var.d;
            kpa kpaVar = gp0Var.e;
            nd0 nd0Var = gp0Var.b;
            boolean z2 = gp0Var.s == b;
            gp0Var.s = b;
            if (b == 0) {
                yg0Var.k(rf6.M0(2131753496, null));
                gp0Var.setSubtitle(rf6.M0(2131753122, null));
                bwe.W(kpaVar, ave.l5, wueVar);
                nd0Var.f(16);
                nd0Var.h(-15292942, -15630089);
                gp0Var.setDivider(true);
                bwe.Z(gp0Var, gp0Var.getContext(), R.drawable.greydivider_bottom, ave.V6);
            } else if (b == 1) {
                yg0Var.k(rf6.M0(2131753548, null));
                if (i3 == 1 && s8dVar != null) {
                    gp0Var.setSubtitle(gp0Var.e(c50.f(kpaVar, iif.r(s8dVar), false, null, 0)));
                } else if (i3 > 0) {
                    gp0Var.setSubtitle(gp0Var.e(rf6.G(i3, "Recipient", new Object[0])));
                } else {
                    gp0Var.setSubtitle(gp0Var.e(rf6.M0(2131753240, null)));
                }
                bwe.W(kpaVar, ave.h5, wueVar);
                nd0Var.f(6);
                nd0Var.h(-3905294, -6923014);
                gp0Var.setDivider(false);
                bwe.Z(gp0Var, gp0Var.getContext(), R.drawable.greydivider_top, ave.V6);
            } else if (b == 2) {
                yg0Var.k(rf6.M0(2131753287, null));
                if (i3 == 1 && s8dVar != null) {
                    gp0Var.setSubtitle(gp0Var.e(c50.f(kpaVar, iif.r(s8dVar), false, null, 0)));
                } else if (i3 > 0) {
                    gp0Var.setSubtitle(gp0Var.e(rf6.G(i3, "Recipient", new Object[0])));
                } else {
                    gp0Var.setSubtitle(gp0Var.e(rf6.M0(2131753122, null)));
                }
                bwe.W(kpaVar, ave.h5, wueVar);
                nd0Var.f(25);
                nd0Var.h(-3905294, -6923014);
                gp0Var.setDivider(true);
                bwe.Z(gp0Var, gp0Var.getContext(), R.drawable.greydivider_bottom, ave.V6);
            } else if (b == 3) {
                yg0Var.k(rre.b(rf6.M0(2131753212, null)));
                gp0Var.setSubtitle(rf6.M0(2131753122, null));
                bwe.W(kpaVar, ave.l5, wueVar);
                nd0Var.f(26);
                nd0Var.h(-146917, -625593);
                gp0Var.setDivider(false);
                bwe.Z(gp0Var, gp0Var.getContext(), R.drawable.greydivider_top, ave.V6);
            }
            gp0Var.f.a(z, z2);
            wf0Var.setImageDrawable(nd0Var);
            wf0Var.setRoundRadius(pm.M(20.0f));
            return;
        }
        if (i2 == 5) {
            jqa jqaVar = (jqa) view;
            List list = do0Var.k;
            int i4 = do0Var.i;
            jqaVar.getClass();
            String[] strArr = new String[list.size()];
            for (int i5 = 0; i5 < list.size(); i5++) {
                strArr[i5] = String.valueOf((Integer) list.get(i5));
            }
            jqaVar.a.b(i4, null, strArr);
            jqaVar.setCallBack(this.h);
            return;
        }
        if (i2 == 6) {
            ((xi5) view).setText(do0Var.c);
            return;
        }
        if (i2 == 7) {
            gse gseVar = (gse) view;
            gseVar.setText(do0Var.c);
            gseVar.setBackground(do0Var.g);
            return;
        }
        switch (i2) {
            case 9:
                v82 v82Var = (v82) view;
                h4c h4cVar = do0Var.d;
                if (h4cVar == null) {
                    iqb iqbVar = do0Var.e;
                    v82Var.f(iqbVar, do0Var.i, do0Var.g, F(iqbVar));
                } else if (h4cVar instanceof n4c) {
                    iqb O0 = gg7.w1(zhf.w0).O0(Long.valueOf(h4cVar.chat_id));
                    v82Var.f(O0, do0Var.i, do0Var.g, F(O0));
                } else if (h4cVar instanceof j4c) {
                    iqb O02 = gg7.w1(zhf.w0).O0(Long.valueOf(h4cVar.channel_id));
                    v82Var.f(O02, do0Var.i, do0Var.g, F(O02));
                }
                v82Var.setChatDeleteListener(this.n);
                break;
            case 10:
                ((r93) view).setDate(do0Var.h);
                break;
            case 11:
                n48 n48Var = (n48) view;
                byte b2 = do0Var.l;
                boolean z3 = do0Var.b;
                boolean z4 = do0Var.g;
                List list2 = (List) do0Var.f;
                iqb iqbVar2 = this.w;
                yg0 yg0Var2 = n48Var.d;
                n48Var.s = b2;
                boolean V = gd2.V(iqbVar2);
                if (b2 == 0) {
                    yg0Var2.k(rf6.a0(null, null, V ? 2131753553 : 2131753554, new Object[0]));
                } else if (b2 == 1) {
                    yg0Var2.k(rf6.a0(null, null, V ? 2131753291 : 2131753292, new Object[0]));
                }
                n48Var.f.a(z3, false);
                n48Var.setDivider(z4);
                bwe.W(n48Var.e, ave.h5, n48Var.a);
                if (list2.size() == 0) {
                    n48Var.setSubtitle(n48Var.e(rf6.M0(2131753477, null)));
                    break;
                } else if (list2.size() <= 3) {
                    if (list2.size() == 1) {
                        n48Var.setSubtitle(n48Var.e(rf6.a0("BoostingFromAllCountries1", null, 2131753476, ((qjd) list2.get(0)).default_name)));
                        break;
                    } else if (list2.size() == 2) {
                        n48Var.setSubtitle(n48Var.e(rf6.a0("BoostingFromAllCountries2", null, 2131753475, ((qjd) list2.get(0)).default_name, ((qjd) list2.get(1)).default_name)));
                        break;
                    } else {
                        n48Var.setSubtitle(n48Var.e(rf6.a0("BoostingFromAllCountries3", null, 2131753474, ((qjd) list2.get(0)).default_name, ((qjd) list2.get(1)).default_name, ((qjd) list2.get(2)).default_name)));
                        break;
                    }
                } else {
                    n48Var.setSubtitle(n48Var.e(rf6.G(list2.size(), "BoostingFromCountriesCount", new Object[0])));
                    break;
                }
            case 12:
                cu3 cu3Var = (cu3) view;
                TLObject tLObject = do0Var.m;
                int i6 = do0Var.i;
                int i7 = do0Var.j;
                long j = do0Var.h;
                CharSequence charSequence = do0Var.c;
                boolean z5 = do0Var.g;
                boolean z6 = do0Var.b;
                cu3Var.w = tLObject;
                yg0 yg0Var3 = cu3Var.d;
                if (i6 >= 12) {
                    yg0Var3.k(rf6.G(1, "Years", new Object[0]));
                } else {
                    yg0Var3.k(rf6.G(i6, "Months", new Object[0]));
                }
                StringBuilder sb = new StringBuilder();
                sb.append(wj0.h().e(i7 > 0 ? j / i7 : j, charSequence.toString()));
                sb.append(" x ");
                sb.append(i7);
                cu3Var.setSubtitle(sb.toString());
                kpa kpaVar2 = cu3Var.s;
                wj0 h = wj0.h();
                if (i7 <= 0) {
                    j = 0;
                }
                kpaVar2.l(h.e(j, charSequence.toString()), false);
                cu3Var.setDivider(z5);
                cu3Var.f.a(z6, false);
                break;
            case 13:
                whb whbVar = (whb) view;
                whbVar.setText(do0Var.c);
                int i8 = do0Var.i;
                xo xoVar = whbVar.r;
                String G = i8 > 0 ? rf6.G(i8, "BoostingBoostsCountTitle", Integer.valueOf(i8)) : "";
                xoVar.a();
                xoVar.c(G, true, true);
                break;
            case 14:
                ((hp0) view).setGiveaway((upc) do0Var.f);
                break;
            case 15:
                qjb qjbVar = (qjb) view;
                CharSequence charSequence2 = do0Var.c;
                boolean z7 = do0Var.b;
                boolean z8 = do0Var.g;
                qjbVar.O = do0Var.l;
                qjbVar.f(charSequence2, z7, z8);
                break;
            case 16:
                h54 h54Var = (h54) view;
                h54Var.setCount(do0Var.i);
                h54Var.setAfterTextChangedListener(this.s);
                break;
            case 17:
                dya dyaVar = (dya) view;
                TLObject tLObject2 = do0Var.m;
                byc bycVar = tLObject2 != null ? (byc) tLObject2 : null;
                int i9 = do0Var.i;
                long j2 = do0Var.h;
                boolean z9 = do0Var.b;
                TextView textView = dyaVar.f;
                xo xoVar2 = dyaVar.e;
                boolean z10 = dyaVar.r == bycVar;
                dyaVar.a.a(z9, z10);
                dyaVar.r = bycVar;
                if (z10) {
                    xoVar2.a();
                }
                xo xoVar3 = dyaVar.d;
                if (bycVar == null) {
                    xoVar3.c(dyaVar.h, false, true);
                    xoVar2.c(dyaVar.n, z10, true);
                    textView.setText("");
                } else {
                    xoVar3.c(rf6.H(' ', "GiveawayStars", (int) bycVar.stars), false, true);
                    xoVar2.c(rf6.H(',', "BoostingStarOptionPerUser", (int) j2), z10, true);
                    textView.setText(wj0.h().e(bycVar.amount, bycVar.currency));
                }
                int i10 = i9 + 1;
                dyaVar.s = i10;
                if (!z10) {
                    dyaVar.w.f(true, i10);
                }
                dyaVar.invalidate();
                break;
        }
    }

    @Override // vb9
    public final rc9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = viewGroup.getContext();
        wue wueVar = this.d;
        switch (i) {
            case 2:
                view = new gp0(context, wueVar);
                break;
            case 3:
                view = new View(context);
                break;
            case 4:
                int i2 = ave.U6;
                View igaVar = new iga(context, ave.u0(i2, wueVar), 0);
                bwe.h(i2, wueVar, igaVar);
                view = igaVar;
                break;
            case 5:
                view = new jqa(context, wueVar);
                break;
            case 6:
                View xi5Var = new xi5(context, ave.F6, 21, 15, 3, false, false, this.d);
                bwe.h(ave.b5, wueVar, xi5Var);
                view = xi5Var;
                break;
            case 7:
                view = new gse(context, wueVar);
                break;
            case 8:
                view = new ra(context, wueVar);
                break;
            case 9:
                view = new v82(context, wueVar);
                break;
            case 10:
                view = new r93(context, wueVar);
                break;
            case 11:
                n48 n48Var = new n48(context, wueVar);
                n48Var.c.setVisibility(8);
                view = n48Var;
                break;
            case 12:
                view = new cu3(context, wueVar);
                break;
            case 13:
                View whbVar = new whb(context, wueVar);
                bwe.h(ave.b5, wueVar, whbVar);
                view = whbVar;
                break;
            case 14:
                view = new hp0(context, wueVar);
                break;
            case 15:
                qjb qjbVar = new qjb(context, wueVar);
                qjbVar.setHeight(50);
                view = qjbVar;
                break;
            case 16:
                view = new h54(context, wueVar);
                break;
            case 17:
                view = new dya(context, wueVar);
                break;
            case 18:
                w1b w1bVar = new w1b(context);
                String M0 = rf6.M0(2131747368, null);
                boolean z = w1bVar.c == -1;
                w1bVar.c = -1;
                xo xoVar = w1bVar.a;
                xoVar.c(M0, z, true);
                int i3 = ave.i6;
                ave.t0(i3);
                bwe.U(xoVar, i3, null);
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                ImageView imageView = w1bVar.b;
                bwe.s(imageView, i3, null, mode);
                if (z) {
                    imageView.animate().rotation(0.0f).setDuration(340L).setInterpolator(t43.h);
                } else {
                    imageView.setRotation(0.0f);
                }
                w1bVar.d = false;
                w1bVar.setWillNotDraw(true);
                view = w1bVar;
                break;
            default:
                view = new wi5(context, wueVar);
                break;
        }
        return zo6.j(view, view, -1, -2);
    }
}
