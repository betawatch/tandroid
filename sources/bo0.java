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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class bo0 extends oa {
    public final ave d;
    public a89 f;
    public gp0 h;
    public gp0 n;
    public ah5 r;
    public gp0 s;
    public jlb w;
    public ArrayList e = new ArrayList();
    public final HashMap x = new HashMap();

    public bo0(ave aveVar) {
        this.d = aveVar;
        fe2 fe2Var = new fe2(this, (byte) 4);
        hg7 c0 = hg7.c0(yhf.w0);
        c0.a.b(new d20(c0, fe2Var, (byte) 11));
    }

    @Override // z79
    public final boolean D(z89 z89Var) {
        int i = z89Var.f;
        return i == 2 || i == 11 || i == 8 || i == 10 || i == 15 || i == 12 || i == 17 || i == 18;
    }

    public final int F(jlb jlbVar) {
        Integer num;
        int i;
        nlb P0 = rd7.w1(yhf.w0).P0(jlbVar.id);
        if (P0 != null && (i = P0.participants_count) > 0) {
            return i;
        }
        HashMap hashMap = this.x;
        return (hashMap.isEmpty() || (num = (Integer) hashMap.get(Long.valueOf(jlbVar.id))) == null) ? jlbVar.participants_count : num.intValue();
    }

    public final void G() {
        for (int i = 0; i < this.e.size(); i++) {
            if (((ao0) this.e.get(i)).a == 7) {
                g(i);
            }
        }
    }

    @Override // d89
    public final int b() {
        return this.e.size();
    }

    @Override // d89
    public final int d(int i) {
        return ((ao0) this.e.get(i)).a;
    }

    @Override // d89
    public final void t(z89 z89Var, int i) {
        int i2 = z89Var.f;
        View view = z89Var.a;
        ao0 ao0Var = (ao0) this.e.get(i);
        if (i2 == 0) {
            ah5 ah5Var = (ah5) view;
            this.r = ah5Var;
            ah5Var.setBoostViaGifsText(this.w);
            this.r.setStars(ao0Var.g);
            return;
        }
        if (i2 == 2) {
            dp0 dp0Var = (dp0) view;
            byte b = ao0Var.l;
            int i3 = ao0Var.i;
            w8d w8dVar = (w8d) ao0Var.f;
            boolean z = ao0Var.b;
            vf0 vf0Var = dp0Var.c;
            ave aveVar = dp0Var.a;
            xg0 xg0Var = dp0Var.d;
            nka nkaVar = dp0Var.e;
            md0 md0Var = dp0Var.b;
            boolean z2 = dp0Var.s == b;
            dp0Var.s = b;
            if (b == 0) {
                xg0Var.k(md6.M0(2131753496, null));
                dp0Var.setSubtitle(md6.M0(2131753122, null));
                fwe.W(nkaVar, eve.l5, aveVar);
                md0Var.f(16);
                md0Var.h(-15292942, -15630089);
                dp0Var.setDivider(true);
                fwe.Z(dp0Var, dp0Var.getContext(), R.drawable.greydivider_bottom, eve.V6);
            } else if (b == 1) {
                xg0Var.k(md6.M0(2131753548, null));
                if (i3 == 1 && w8dVar != null) {
                    dp0Var.setSubtitle(dp0Var.e(b50.f(nkaVar, hif.r(w8dVar), false, null, 0)));
                } else if (i3 > 0) {
                    dp0Var.setSubtitle(dp0Var.e(md6.G(i3, "Recipient", new Object[0])));
                } else {
                    dp0Var.setSubtitle(dp0Var.e(md6.M0(2131753240, null)));
                }
                fwe.W(nkaVar, eve.h5, aveVar);
                md0Var.f(6);
                md0Var.h(-3905294, -6923014);
                dp0Var.setDivider(false);
                fwe.Z(dp0Var, dp0Var.getContext(), R.drawable.greydivider_top, eve.V6);
            } else if (b == 2) {
                xg0Var.k(md6.M0(2131753287, null));
                if (i3 == 1 && w8dVar != null) {
                    dp0Var.setSubtitle(dp0Var.e(b50.f(nkaVar, hif.r(w8dVar), false, null, 0)));
                } else if (i3 > 0) {
                    dp0Var.setSubtitle(dp0Var.e(md6.G(i3, "Recipient", new Object[0])));
                } else {
                    dp0Var.setSubtitle(dp0Var.e(md6.M0(2131753122, null)));
                }
                fwe.W(nkaVar, eve.h5, aveVar);
                md0Var.f(25);
                md0Var.h(-3905294, -6923014);
                dp0Var.setDivider(true);
                fwe.Z(dp0Var, dp0Var.getContext(), R.drawable.greydivider_bottom, eve.V6);
            } else if (b == 3) {
                xg0Var.k(wre.b(md6.M0(2131753212, null)));
                dp0Var.setSubtitle(md6.M0(2131753122, null));
                fwe.W(nkaVar, eve.l5, aveVar);
                md0Var.f(26);
                md0Var.h(-146917, -625593);
                dp0Var.setDivider(false);
                fwe.Z(dp0Var, dp0Var.getContext(), R.drawable.greydivider_top, eve.V6);
            }
            dp0Var.f.a(z, z2);
            vf0Var.setImageDrawable(md0Var);
            vf0Var.setRoundRadius(pm.M(20.0f));
            return;
        }
        if (i2 == 5) {
            nla nlaVar = (nla) view;
            List list = ao0Var.k;
            int i4 = ao0Var.i;
            nlaVar.getClass();
            String[] strArr = new String[list.size()];
            for (int i5 = 0; i5 < list.size(); i5++) {
                strArr[i5] = String.valueOf((Integer) list.get(i5));
            }
            nlaVar.a.b(i4, null, strArr);
            nlaVar.setCallBack(this.h);
            return;
        }
        if (i2 == 6) {
            ((bh5) view).setText(ao0Var.c);
            return;
        }
        if (i2 == 7) {
            lse lseVar = (lse) view;
            lseVar.setText(ao0Var.c);
            lseVar.setBackground(ao0Var.g);
            return;
        }
        switch (i2) {
            case 9:
                e82 e82Var = (e82) view;
                r2c r2cVar = ao0Var.d;
                if (r2cVar == null) {
                    jlb jlbVar = ao0Var.e;
                    e82Var.f(jlbVar, ao0Var.i, ao0Var.g, F(jlbVar));
                } else if (r2cVar instanceof x2c) {
                    jlb O0 = rd7.w1(yhf.w0).O0(Long.valueOf(r2cVar.chat_id));
                    e82Var.f(O0, ao0Var.i, ao0Var.g, F(O0));
                } else if (r2cVar instanceof t2c) {
                    jlb O02 = rd7.w1(yhf.w0).O0(Long.valueOf(r2cVar.channel_id));
                    e82Var.f(O02, ao0Var.i, ao0Var.g, F(O02));
                }
                e82Var.setChatDeleteListener(this.n);
                break;
            case 10:
                ((m83) view).setDate(ao0Var.h);
                break;
            case 11:
                x18 x18Var = (x18) view;
                byte b2 = ao0Var.l;
                boolean z3 = ao0Var.b;
                boolean z4 = ao0Var.g;
                List list2 = (List) ao0Var.f;
                jlb jlbVar2 = this.w;
                xg0 xg0Var2 = x18Var.d;
                x18Var.s = b2;
                boolean V = lc2.V(jlbVar2);
                if (b2 == 0) {
                    xg0Var2.k(md6.a0(null, null, V ? 2131753553 : 2131753554, new Object[0]));
                } else if (b2 == 1) {
                    xg0Var2.k(md6.a0(null, null, V ? 2131753291 : 2131753292, new Object[0]));
                }
                x18Var.f.a(z3, false);
                x18Var.setDivider(z4);
                fwe.W(x18Var.e, eve.h5, x18Var.a);
                if (list2.size() == 0) {
                    x18Var.setSubtitle(x18Var.e(md6.M0(2131753477, null)));
                    break;
                } else if (list2.size() <= 3) {
                    if (list2.size() == 1) {
                        x18Var.setSubtitle(x18Var.e(md6.a0("BoostingFromAllCountries1", null, 2131753476, ((ujd) list2.get(0)).default_name)));
                        break;
                    } else if (list2.size() == 2) {
                        x18Var.setSubtitle(x18Var.e(md6.a0("BoostingFromAllCountries2", null, 2131753475, ((ujd) list2.get(0)).default_name, ((ujd) list2.get(1)).default_name)));
                        break;
                    } else {
                        x18Var.setSubtitle(x18Var.e(md6.a0("BoostingFromAllCountries3", null, 2131753474, ((ujd) list2.get(0)).default_name, ((ujd) list2.get(1)).default_name, ((ujd) list2.get(2)).default_name)));
                        break;
                    }
                } else {
                    x18Var.setSubtitle(x18Var.e(md6.G(list2.size(), "BoostingFromCountriesCount", new Object[0])));
                    break;
                }
            case 12:
                ss3 ss3Var = (ss3) view;
                TLObject tLObject = ao0Var.m;
                int i6 = ao0Var.i;
                int i7 = ao0Var.j;
                long j = ao0Var.h;
                CharSequence charSequence = ao0Var.c;
                boolean z5 = ao0Var.g;
                boolean z6 = ao0Var.b;
                ss3Var.w = tLObject;
                xg0 xg0Var3 = ss3Var.d;
                if (i6 >= 12) {
                    xg0Var3.k(md6.G(1, "Years", new Object[0]));
                } else {
                    xg0Var3.k(md6.G(i6, "Months", new Object[0]));
                }
                StringBuilder sb = new StringBuilder();
                sb.append(vj0.h().e(i7 > 0 ? j / i7 : j, charSequence.toString()));
                sb.append(" x ");
                sb.append(i7);
                ss3Var.setSubtitle(sb.toString());
                nka nkaVar2 = ss3Var.s;
                vj0 h = vj0.h();
                if (i7 <= 0) {
                    j = 0;
                }
                nkaVar2.l(h.e(j, charSequence.toString()), false);
                ss3Var.setDivider(z5);
                ss3Var.f.a(z6, false);
                break;
            case 13:
                ocb ocbVar = (ocb) view;
                ocbVar.setText(ao0Var.c);
                int i8 = ao0Var.i;
                xo xoVar = ocbVar.r;
                String G = i8 > 0 ? md6.G(i8, "BoostingBoostsCountTitle", Integer.valueOf(i8)) : "";
                xoVar.a();
                xoVar.c(G, true, true);
                break;
            case 14:
                ((ep0) view).setGiveaway((dpc) ao0Var.f);
                break;
            case 15:
                ieb iebVar = (ieb) view;
                CharSequence charSequence2 = ao0Var.c;
                boolean z7 = ao0Var.b;
                boolean z8 = ao0Var.g;
                iebVar.O = ao0Var.l;
                iebVar.f(charSequence2, z7, z8);
                break;
            case 16:
                p34 p34Var = (p34) view;
                p34Var.setCount(ao0Var.i);
                p34Var.setAfterTextChangedListener(this.s);
                break;
            case 17:
                fta ftaVar = (fta) view;
                TLObject tLObject2 = ao0Var.m;
                eyc eycVar = tLObject2 != null ? (eyc) tLObject2 : null;
                int i9 = ao0Var.i;
                long j2 = ao0Var.h;
                boolean z9 = ao0Var.b;
                TextView textView = ftaVar.f;
                xo xoVar2 = ftaVar.e;
                boolean z10 = ftaVar.r == eycVar;
                ftaVar.a.a(z9, z10);
                ftaVar.r = eycVar;
                if (z10) {
                    xoVar2.a();
                }
                xo xoVar3 = ftaVar.d;
                if (eycVar == null) {
                    xoVar3.c(ftaVar.h, false, true);
                    xoVar2.c(ftaVar.n, z10, true);
                    textView.setText("");
                } else {
                    xoVar3.c(md6.H(' ', "GiveawayStars", (int) eycVar.stars), false, true);
                    xoVar2.c(md6.H(',', "BoostingStarOptionPerUser", (int) j2), z10, true);
                    textView.setText(vj0.h().e(eycVar.amount, eycVar.currency));
                }
                int i10 = i9 + 1;
                ftaVar.s = i10;
                if (!z10) {
                    ftaVar.w.f(true, i10);
                }
                ftaVar.invalidate();
                break;
        }
    }

    @Override // d89
    public final z89 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = viewGroup.getContext();
        ave aveVar = this.d;
        switch (i) {
            case 2:
                view = new dp0(context, aveVar);
                break;
            case 3:
                view = new View(context);
                break;
            case 4:
                int i2 = eve.U6;
                View ubaVar = new uba(context, eve.u0(i2, aveVar), 0);
                fwe.h(i2, aveVar, ubaVar);
                view = ubaVar;
                break;
            case 5:
                view = new nla(context, aveVar);
                break;
            case 6:
                View bh5Var = new bh5(context, eve.F6, 21, 15, 3, false, false, this.d);
                fwe.h(eve.b5, aveVar, bh5Var);
                view = bh5Var;
                break;
            case 7:
                view = new lse(context, aveVar);
                break;
            case 8:
                view = new ra(context, aveVar);
                break;
            case 9:
                view = new e82(context, aveVar);
                break;
            case 10:
                view = new m83(context, aveVar);
                break;
            case 11:
                x18 x18Var = new x18(context, aveVar);
                x18Var.c.setVisibility(8);
                view = x18Var;
                break;
            case 12:
                view = new ss3(context, aveVar);
                break;
            case 13:
                View ocbVar = new ocb(context, aveVar);
                fwe.h(eve.b5, aveVar, ocbVar);
                view = ocbVar;
                break;
            case 14:
                view = new ep0(context, aveVar);
                break;
            case 15:
                ieb iebVar = new ieb(context, aveVar);
                iebVar.setHeight(50);
                view = iebVar;
                break;
            case 16:
                view = new p34(context, aveVar);
                break;
            case 17:
                view = new fta(context, aveVar);
                break;
            case 18:
                xwa xwaVar = new xwa(context);
                String M0 = md6.M0(2131747368, null);
                boolean z = xwaVar.c == -1;
                xwaVar.c = -1;
                xo xoVar = xwaVar.a;
                xoVar.c(M0, z, true);
                int i3 = eve.i6;
                eve.t0(i3);
                fwe.U(xoVar, i3, null);
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                ImageView imageView = xwaVar.b;
                fwe.s(imageView, i3, null, mode);
                if (z) {
                    imageView.animate().rotation(0.0f).setDuration(340L).setInterpolator(q33.h);
                } else {
                    imageView.setRotation(0.0f);
                }
                xwaVar.d = false;
                xwaVar.setWillNotDraw(true);
                view = xwaVar;
                break;
            default:
                view = new ah5(context, aveVar);
                break;
        }
        return tm6.k(view, view, -1, -2);
    }
}
