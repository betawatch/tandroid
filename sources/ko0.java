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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ko0 extends ma {
    public final wie d;
    public kf9 f;
    public qp0 h;
    public qp0 n;
    public yl5 r;
    public qp0 s;
    public tub w;
    public ArrayList e = new ArrayList();
    public final HashMap x = new HashMap();

    public ko0(wie wieVar) {
        this.d = wieVar;
        mg2 mg2Var = new mg2(this, (byte) 4);
        xl7 b0 = xl7.b0(b6f.w0);
        b0.a.b(new j20(b0, mg2Var, (byte) 11));
    }

    @Override // jf9
    public final boolean D(kg9 kg9Var) {
        int i = kg9Var.f;
        return i == 2 || i == 11 || i == 8 || i == 10 || i == 15 || i == 12 || i == 17 || i == 18;
    }

    public final int F(tub tubVar) {
        Integer num;
        int i;
        vub P0 = gj7.w1(b6f.w0).P0(tubVar.id);
        if (P0 != null && (i = P0.participants_count) > 0) {
            return i;
        }
        HashMap hashMap = this.x;
        return (hashMap.isEmpty() || (num = (Integer) hashMap.get(Long.valueOf(tubVar.id))) == null) ? tubVar.participants_count : num.intValue();
    }

    public final void G() {
        for (int i = 0; i < this.e.size(); i++) {
            if (((jo0) this.e.get(i)).a == 7) {
                g(i);
            }
        }
    }

    @Override // of9
    public final int b() {
        return this.e.size();
    }

    @Override // of9
    public final int d(int i) {
        return ((jo0) this.e.get(i)).a;
    }

    @Override // of9
    public final void t(kg9 kg9Var, int i) {
        int i2 = kg9Var.f;
        View view = kg9Var.a;
        jo0 jo0Var = (jo0) this.e.get(i);
        if (i2 == 0) {
            yl5 yl5Var = (yl5) view;
            this.r = yl5Var;
            yl5Var.setBoostViaGifsText(this.w);
            this.r.setStars(jo0Var.g);
            return;
        }
        if (i2 == 2) {
            np0 np0Var = (np0) view;
            byte b = jo0Var.l;
            int i3 = jo0Var.i;
            qzc qzcVar = (qzc) jo0Var.f;
            boolean z = jo0Var.b;
            cg0 cg0Var = np0Var.c;
            wie wieVar = np0Var.a;
            eh0 eh0Var = np0Var.d;
            hua huaVar = np0Var.e;
            sd0 sd0Var = np0Var.b;
            boolean z2 = np0Var.s == b;
            np0Var.s = b;
            if (b == 0) {
                eh0Var.k(ki6.M0(2131753496, null));
                np0Var.setSubtitle(ki6.M0(2131753122, null));
                cke.W(huaVar, aje.l5, wieVar);
                sd0Var.f(16);
                sd0Var.h(-15292942, -15630089);
                np0Var.setDivider(true);
                cke.Z(np0Var, np0Var.getContext(), R.drawable.greydivider_bottom, aje.V6);
            } else if (b == 1) {
                eh0Var.k(ki6.M0(2131753548, null));
                if (i3 == 1 && qzcVar != null) {
                    np0Var.setSubtitle(np0Var.e(h50.f(huaVar, n6f.r(qzcVar), false, null, 0)));
                } else if (i3 > 0) {
                    np0Var.setSubtitle(np0Var.e(ki6.G(i3, "Recipient", new Object[0])));
                } else {
                    np0Var.setSubtitle(np0Var.e(ki6.M0(2131753240, null)));
                }
                cke.W(huaVar, aje.h5, wieVar);
                sd0Var.f(6);
                sd0Var.h(-3905294, -6923014);
                np0Var.setDivider(false);
                cke.Z(np0Var, np0Var.getContext(), R.drawable.greydivider_top, aje.V6);
            } else if (b == 2) {
                eh0Var.k(ki6.M0(2131753287, null));
                if (i3 == 1 && qzcVar != null) {
                    np0Var.setSubtitle(np0Var.e(h50.f(huaVar, n6f.r(qzcVar), false, null, 0)));
                } else if (i3 > 0) {
                    np0Var.setSubtitle(np0Var.e(ki6.G(i3, "Recipient", new Object[0])));
                } else {
                    np0Var.setSubtitle(np0Var.e(ki6.M0(2131753122, null)));
                }
                cke.W(huaVar, aje.h5, wieVar);
                sd0Var.f(25);
                sd0Var.h(-3905294, -6923014);
                np0Var.setDivider(true);
                cke.Z(np0Var, np0Var.getContext(), R.drawable.greydivider_bottom, aje.V6);
            } else if (b == 3) {
                eh0Var.k(tfe.b(ki6.M0(2131753212, null)));
                np0Var.setSubtitle(ki6.M0(2131753122, null));
                cke.W(huaVar, aje.l5, wieVar);
                sd0Var.f(26);
                sd0Var.h(-146917, -625593);
                np0Var.setDivider(false);
                cke.Z(np0Var, np0Var.getContext(), R.drawable.greydivider_top, aje.V6);
            }
            np0Var.f.a(z, z2);
            cg0Var.setImageDrawable(sd0Var);
            cg0Var.setRoundRadius(nm.M(20.0f));
            return;
        }
        if (i2 == 5) {
            gva gvaVar = (gva) view;
            List list = jo0Var.k;
            int i4 = jo0Var.i;
            gvaVar.getClass();
            String[] strArr = new String[list.size()];
            for (int i5 = 0; i5 < list.size(); i5++) {
                strArr[i5] = String.valueOf((Integer) list.get(i5));
            }
            gvaVar.a.b(i4, null, strArr);
            gvaVar.setCallBack(this.h);
            return;
        }
        if (i2 == 6) {
            ((zl5) view).setText(jo0Var.c);
            return;
        }
        if (i2 == 7) {
            ige igeVar = (ige) view;
            igeVar.setText(jo0Var.c);
            igeVar.setBackground(jo0Var.g);
            return;
        }
        switch (i2) {
            case 9:
                ba2 ba2Var = (ba2) view;
                p5c p5cVar = jo0Var.d;
                if (p5cVar == null) {
                    tub tubVar = jo0Var.e;
                    ba2Var.f(tubVar, jo0Var.i, jo0Var.g, F(tubVar));
                } else if (p5cVar instanceof v5c) {
                    tub O0 = gj7.w1(b6f.w0).O0(Long.valueOf(p5cVar.chat_id));
                    ba2Var.f(O0, jo0Var.i, jo0Var.g, F(O0));
                } else if (p5cVar instanceof r5c) {
                    tub O02 = gj7.w1(b6f.w0).O0(Long.valueOf(p5cVar.channel_id));
                    ba2Var.f(O02, jo0Var.i, jo0Var.g, F(O02));
                }
                ba2Var.setChatDeleteListener(this.n);
                break;
            case 10:
                ((eb3) view).setDate(jo0Var.h);
                break;
            case 11:
                f78 f78Var = (f78) view;
                byte b2 = jo0Var.l;
                boolean z3 = jo0Var.b;
                boolean z4 = jo0Var.g;
                List list2 = (List) jo0Var.f;
                tub tubVar2 = this.w;
                eh0 eh0Var2 = f78Var.d;
                f78Var.s = b2;
                boolean V = pe2.V(tubVar2);
                if (b2 == 0) {
                    eh0Var2.k(ki6.a0(null, null, V ? 2131753553 : 2131753554, new Object[0]));
                } else if (b2 == 1) {
                    eh0Var2.k(ki6.a0(null, null, V ? 2131753291 : 2131753292, new Object[0]));
                }
                f78Var.f.a(z3, false);
                f78Var.setDivider(z4);
                cke.W(f78Var.e, aje.h5, f78Var.a);
                if (list2.size() == 0) {
                    f78Var.setSubtitle(f78Var.e(ki6.M0(2131753477, null)));
                    break;
                } else if (list2.size() <= 3) {
                    if (list2.size() == 1) {
                        f78Var.setSubtitle(f78Var.e(ki6.a0("BoostingFromAllCountries1", null, 2131753476, ((t8d) list2.get(0)).default_name)));
                        break;
                    } else if (list2.size() == 2) {
                        f78Var.setSubtitle(f78Var.e(ki6.a0("BoostingFromAllCountries2", null, 2131753475, ((t8d) list2.get(0)).default_name, ((t8d) list2.get(1)).default_name)));
                        break;
                    } else {
                        f78Var.setSubtitle(f78Var.e(ki6.a0("BoostingFromAllCountries3", null, 2131753474, ((t8d) list2.get(0)).default_name, ((t8d) list2.get(1)).default_name, ((t8d) list2.get(2)).default_name)));
                        break;
                    }
                } else {
                    f78Var.setSubtitle(f78Var.e(ki6.G(list2.size(), "BoostingFromCountriesCount", new Object[0])));
                    break;
                }
            case 12:
                rv3 rv3Var = (rv3) view;
                TLObject tLObject = jo0Var.m;
                int i6 = jo0Var.i;
                int i7 = jo0Var.j;
                long j = jo0Var.h;
                CharSequence charSequence = jo0Var.c;
                boolean z5 = jo0Var.g;
                boolean z6 = jo0Var.b;
                rv3Var.w = tLObject;
                eh0 eh0Var3 = rv3Var.d;
                if (i6 >= 12) {
                    eh0Var3.k(ki6.G(1, "Years", new Object[0]));
                } else {
                    eh0Var3.k(ki6.G(i6, "Months", new Object[0]));
                }
                StringBuilder sb = new StringBuilder();
                sb.append(ck0.h().e(i7 > 0 ? j / i7 : j, charSequence.toString()));
                sb.append(" x ");
                sb.append(i7);
                rv3Var.setSubtitle(sb.toString());
                hua huaVar2 = rv3Var.s;
                ck0 h = ck0.h();
                if (i7 <= 0) {
                    j = 0;
                }
                huaVar2.l(h.e(j, charSequence.toString()), false);
                rv3Var.setDivider(z5);
                rv3Var.f.a(z6, false);
                break;
            case 13:
                zmb zmbVar = (zmb) view;
                zmbVar.setText(jo0Var.c);
                int i8 = jo0Var.i;
                vo voVar = zmbVar.r;
                String G = i8 > 0 ? ki6.G(i8, "BoostingBoostsCountTitle", Integer.valueOf(i8)) : "";
                voVar.a();
                voVar.c(G, true, true);
                break;
            case 14:
                ((op0) view).setGiveaway((gkc) jo0Var.f);
                break;
            case 15:
                tob tobVar = (tob) view;
                CharSequence charSequence2 = jo0Var.c;
                boolean z7 = jo0Var.b;
                boolean z8 = jo0Var.g;
                tobVar.O = jo0Var.l;
                tobVar.f(charSequence2, z7, z8);
                break;
            case 16:
                e74 e74Var = (e74) view;
                e74Var.setCount(jo0Var.i);
                e74Var.setAfterTextChangedListener(this.s);
                break;
            case 17:
                g3b g3bVar = (g3b) view;
                TLObject tLObject2 = jo0Var.m;
                mqc mqcVar = tLObject2 != null ? (mqc) tLObject2 : null;
                int i9 = jo0Var.i;
                long j2 = jo0Var.h;
                boolean z9 = jo0Var.b;
                TextView textView = g3bVar.f;
                vo voVar2 = g3bVar.e;
                boolean z10 = g3bVar.r == mqcVar;
                g3bVar.a.a(z9, z10);
                g3bVar.r = mqcVar;
                if (z10) {
                    voVar2.a();
                }
                vo voVar3 = g3bVar.d;
                if (mqcVar == null) {
                    voVar3.c(g3bVar.h, false, true);
                    voVar2.c(g3bVar.n, z10, true);
                    textView.setText("");
                } else {
                    voVar3.c(ki6.H(' ', "GiveawayStars", (int) mqcVar.stars), false, true);
                    voVar2.c(ki6.H(',', "BoostingStarOptionPerUser", (int) j2), z10, true);
                    textView.setText(ck0.h().e(mqcVar.amount, mqcVar.currency));
                }
                int i10 = i9 + 1;
                g3bVar.s = i10;
                if (!z10) {
                    g3bVar.w.f(true, i10);
                }
                g3bVar.invalidate();
                break;
        }
    }

    @Override // of9
    public final kg9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = viewGroup.getContext();
        wie wieVar = this.d;
        switch (i) {
            case 2:
                view = new np0(context, wieVar);
                break;
            case 3:
                view = new View(context);
                break;
            case 4:
                int i2 = aje.U6;
                View ykaVar = new yka(context, aje.u0(i2, wieVar), 0);
                cke.h(i2, wieVar, ykaVar);
                view = ykaVar;
                break;
            case 5:
                view = new gva(context, wieVar);
                break;
            case 6:
                View zl5Var = new zl5(context, aje.F6, 21, 15, 3, false, false, this.d);
                cke.h(aje.b5, wieVar, zl5Var);
                view = zl5Var;
                break;
            case 7:
                view = new ige(context, wieVar);
                break;
            case 8:
                view = new pa(context, wieVar);
                break;
            case 9:
                view = new ba2(context, wieVar);
                break;
            case 10:
                view = new eb3(context, wieVar);
                break;
            case 11:
                f78 f78Var = new f78(context, wieVar);
                f78Var.c.setVisibility(8);
                view = f78Var;
                break;
            case 12:
                view = new rv3(context, wieVar);
                break;
            case 13:
                View zmbVar = new zmb(context, wieVar);
                cke.h(aje.b5, wieVar, zmbVar);
                view = zmbVar;
                break;
            case 14:
                view = new op0(context, wieVar);
                break;
            case 15:
                tob tobVar = new tob(context, wieVar);
                tobVar.setHeight(50);
                view = tobVar;
                break;
            case 16:
                view = new e74(context, wieVar);
                break;
            case 17:
                view = new g3b(context, wieVar);
                break;
            case 18:
                b7b b7bVar = new b7b(context);
                String M0 = ki6.M0(2131747401, null);
                boolean z = b7bVar.c == -1;
                b7bVar.c = -1;
                vo voVar = b7bVar.a;
                voVar.c(M0, z, true);
                int i3 = aje.i6;
                aje.t0(i3);
                cke.U(voVar, i3, null);
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                ImageView imageView = b7bVar.b;
                cke.s(imageView, i3, null, mode);
                if (z) {
                    imageView.animate().rotation(0.0f).setDuration(340L).setInterpolator(h63.h);
                } else {
                    imageView.setRotation(0.0f);
                }
                b7bVar.d = false;
                b7bVar.setWillNotDraw(true);
                view = b7bVar;
                break;
            default:
                view = new yl5(context, wieVar);
                break;
        }
        return ss6.i(view, view, -1, -2);
    }
}
