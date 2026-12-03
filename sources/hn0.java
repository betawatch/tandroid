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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class hn0 extends la {
    public final rtb d;
    public lc9 f;
    public po0 h;
    public po0 n;
    public ej5 r;
    public po0 s;
    public TLRPC.Chat w;
    public ArrayList e = new ArrayList();
    public final HashMap x = new HashMap();

    public hn0(rtb rtbVar) {
        this.d = rtbVar;
        jg2 jg2Var = new jg2(this, (byte) 5);
        oj7 a0 = oj7.a0(xgc.t0);
        a0.a.c(new w30(a0, jg2Var, (byte) 8));
    }

    @Override // kc9
    public final boolean D(od9 od9Var) {
        int i = od9Var.f;
        return i == 2 || i == 11 || i == 8 || i == 10 || i == 15 || i == 12 || i == 17 || i == 18;
    }

    public final int F(TLRPC.Chat chat) {
        Integer num;
        int i;
        TLRPC.ChatFull N0 = yg7.s1(xgc.t0).N0(chat.id);
        if (N0 != null && (i = N0.participants_count) > 0) {
            return i;
        }
        HashMap hashMap = this.x;
        return (hashMap.isEmpty() || (num = (Integer) hashMap.get(Long.valueOf(chat.id))) == null) ? chat.participants_count : num.intValue();
    }

    public final void G() {
        for (int i = 0; i < this.e.size(); i++) {
            if (((gn0) this.e.get(i)).a == 7) {
                g(i);
            }
        }
    }

    @Override // rc9
    public final int b() {
        return this.e.size();
    }

    @Override // rc9
    public final int d(int i) {
        return ((gn0) this.e.get(i)).a;
    }

    @Override // rc9
    public final void t(od9 od9Var, int i) {
        int i2 = od9Var.f;
        View view = od9Var.a;
        gn0 gn0Var = (gn0) this.e.get(i);
        if (i2 == 0) {
            ej5 ej5Var = (ej5) view;
            this.r = ej5Var;
            ej5Var.setBoostViaGifsText(this.w);
            this.r.setStars(gn0Var.g);
            return;
        }
        if (i2 == 2) {
            mo0 mo0Var = (mo0) view;
            byte b = gn0Var.l;
            int i3 = gn0Var.i;
            TLRPC.User user = (TLRPC.User) gn0Var.f;
            boolean z = gn0Var.b;
            af0 af0Var = mo0Var.c;
            rtb rtbVar = mo0Var.a;
            cg0 cg0Var = mo0Var.d;
            tra traVar = mo0Var.e;
            oc0 oc0Var = mo0Var.b;
            boolean z2 = mo0Var.s == b;
            mo0Var.s = b;
            if (b == 0) {
                cg0Var.k(of6.M0(2131753526, null));
                mo0Var.setSubtitle(of6.M0(2131753152, null));
                uub.W(traVar, wtb.r5, rtbVar);
                oc0Var.f(16);
                oc0Var.h(-15292942, -15630089);
                mo0Var.setDivider(true);
                uub.Z(mo0Var, mo0Var.getContext(), R.drawable.greydivider_bottom, wtb.b7);
            } else if (b == 1) {
                cg0Var.k(of6.M0(2131753578, null));
                if (i3 == 1 && user != null) {
                    mo0Var.setSubtitle(mo0Var.e(z00.f(traVar, lhc.r(user), false, null, 0)));
                } else if (i3 > 0) {
                    mo0Var.setSubtitle(mo0Var.e(of6.G(i3, "Recipient", new Object[0])));
                } else {
                    mo0Var.setSubtitle(mo0Var.e(of6.M0(2131753270, null)));
                }
                uub.W(traVar, wtb.n5, rtbVar);
                oc0Var.f(6);
                oc0Var.h(-3905294, -6923014);
                mo0Var.setDivider(false);
                uub.Z(mo0Var, mo0Var.getContext(), R.drawable.greydivider_top, wtb.b7);
            } else if (b == 2) {
                cg0Var.k(of6.M0(2131753317, null));
                if (i3 == 1 && user != null) {
                    mo0Var.setSubtitle(mo0Var.e(z00.f(traVar, lhc.r(user), false, null, 0)));
                } else if (i3 > 0) {
                    mo0Var.setSubtitle(mo0Var.e(of6.G(i3, "Recipient", new Object[0])));
                } else {
                    mo0Var.setSubtitle(mo0Var.e(of6.M0(2131753152, null)));
                }
                uub.W(traVar, wtb.n5, rtbVar);
                oc0Var.f(25);
                oc0Var.h(-3905294, -6923014);
                mo0Var.setDivider(true);
                uub.Z(mo0Var, mo0Var.getContext(), R.drawable.greydivider_bottom, wtb.b7);
            } else if (b == 3) {
                cg0Var.k(pqb.b(of6.M0(2131753242, null)));
                mo0Var.setSubtitle(of6.M0(2131753152, null));
                uub.W(traVar, wtb.r5, rtbVar);
                oc0Var.f(26);
                oc0Var.h(-146917, -625593);
                mo0Var.setDivider(false);
                uub.Z(mo0Var, mo0Var.getContext(), R.drawable.greydivider_top, wtb.b7);
            }
            mo0Var.f.a(z, z2);
            af0Var.setImageDrawable(oc0Var);
            af0Var.setRoundRadius(ol.M(20.0f));
            return;
        }
        if (i2 == 5) {
            vsa vsaVar = (vsa) view;
            List list = gn0Var.k;
            int i4 = gn0Var.i;
            vsaVar.getClass();
            String[] strArr = new String[list.size()];
            for (int i5 = 0; i5 < list.size(); i5++) {
                strArr[i5] = String.valueOf((Integer) list.get(i5));
            }
            vsaVar.a.b(i4, null, strArr);
            vsaVar.setCallBack(this.h);
            return;
        }
        if (i2 == 6) {
            ((fj5) view).setText(gn0Var.c);
            return;
        }
        if (i2 == 7) {
            erb erbVar = (erb) view;
            erbVar.setText(gn0Var.c);
            erbVar.setBackground(gn0Var.g);
            return;
        }
        switch (i2) {
            case 9:
                x92 x92Var = (x92) view;
                TLRPC.InputPeer inputPeer = gn0Var.d;
                if (inputPeer == null) {
                    TLRPC.Chat chat = gn0Var.e;
                    x92Var.f(chat, gn0Var.i, gn0Var.g, F(chat));
                } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                    TLRPC.Chat M0 = yg7.s1(xgc.t0).M0(Long.valueOf(inputPeer.chat_id));
                    x92Var.f(M0, gn0Var.i, gn0Var.g, F(M0));
                } else if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                    TLRPC.Chat M02 = yg7.s1(xgc.t0).M0(Long.valueOf(inputPeer.channel_id));
                    x92Var.f(M02, gn0Var.i, gn0Var.g, F(M02));
                }
                x92Var.setChatDeleteListener(this.n);
                break;
            case 10:
                ((db3) view).setDate(gn0Var.h);
                break;
            case 11:
                i38 i38Var = (i38) view;
                byte b2 = gn0Var.l;
                boolean z3 = gn0Var.b;
                boolean z4 = gn0Var.g;
                List list2 = (List) gn0Var.f;
                TLRPC.Chat chat2 = this.w;
                cg0 cg0Var2 = i38Var.d;
                i38Var.s = b2;
                boolean V = ne2.V(chat2);
                if (b2 == 0) {
                    cg0Var2.k(of6.a0(null, null, V ? 2131753583 : 2131753584, new Object[0]));
                } else if (b2 == 1) {
                    cg0Var2.k(of6.a0(null, null, V ? 2131753321 : 2131753322, new Object[0]));
                }
                i38Var.f.a(z3, false);
                i38Var.setDivider(z4);
                uub.W(i38Var.e, wtb.n5, i38Var.a);
                if (list2.size() == 0) {
                    i38Var.setSubtitle(i38Var.e(of6.M0(2131753507, null)));
                    break;
                } else if (list2.size() <= 3) {
                    if (list2.size() == 1) {
                        i38Var.setSubtitle(i38Var.e(of6.a0("BoostingFromAllCountries1", null, 2131753506, ((TLRPC.TL_help_country) list2.get(0)).default_name)));
                        break;
                    } else if (list2.size() == 2) {
                        i38Var.setSubtitle(i38Var.e(of6.a0("BoostingFromAllCountries2", null, 2131753505, ((TLRPC.TL_help_country) list2.get(0)).default_name, ((TLRPC.TL_help_country) list2.get(1)).default_name)));
                        break;
                    } else {
                        i38Var.setSubtitle(i38Var.e(of6.a0("BoostingFromAllCountries3", null, 2131753504, ((TLRPC.TL_help_country) list2.get(0)).default_name, ((TLRPC.TL_help_country) list2.get(1)).default_name, ((TLRPC.TL_help_country) list2.get(2)).default_name)));
                        break;
                    }
                } else {
                    i38Var.setSubtitle(i38Var.e(of6.G(list2.size(), "BoostingFromCountriesCount", new Object[0])));
                    break;
                }
            case 12:
                eu3 eu3Var = (eu3) view;
                TLObject tLObject = gn0Var.m;
                int i6 = gn0Var.i;
                int i7 = gn0Var.j;
                long j = gn0Var.h;
                CharSequence charSequence = gn0Var.c;
                boolean z5 = gn0Var.g;
                boolean z6 = gn0Var.b;
                eu3Var.w = tLObject;
                cg0 cg0Var3 = eu3Var.d;
                if (i6 >= 12) {
                    cg0Var3.k(of6.G(1, "Years", new Object[0]));
                } else {
                    cg0Var3.k(of6.G(i6, "Months", new Object[0]));
                }
                StringBuilder sb = new StringBuilder();
                sb.append(aj0.h().e(i7 > 0 ? j / i7 : j, charSequence.toString()));
                sb.append(" x ");
                sb.append(i7);
                eu3Var.setSubtitle(sb.toString());
                tra traVar2 = eu3Var.s;
                aj0 h = aj0.h();
                if (i7 <= 0) {
                    j = 0;
                }
                traVar2.l(h.e(j, charSequence.toString()), false);
                eu3Var.setDivider(z5);
                eu3Var.f.a(z6, false);
                break;
            case 13:
                pkb pkbVar = (pkb) view;
                pkbVar.setText(gn0Var.c);
                int i8 = gn0Var.i;
                un unVar = pkbVar.r;
                String G = i8 > 0 ? of6.G(i8, "BoostingBoostsCountTitle", Integer.valueOf(i8)) : "";
                unVar.a();
                unVar.c(G, true, true);
                break;
            case 14:
                ((no0) view).setGiveaway((TL_stories.PrepaidGiveaway) gn0Var.f);
                break;
            case 15:
                jmb jmbVar = (jmb) view;
                CharSequence charSequence2 = gn0Var.c;
                boolean z7 = gn0Var.b;
                boolean z8 = gn0Var.g;
                jmbVar.L = gn0Var.l;
                jmbVar.f(charSequence2, z7, z8);
                break;
            case 16:
                a64 a64Var = (a64) view;
                a64Var.setCount(gn0Var.i);
                a64Var.setAfterTextChangedListener(this.s);
                break;
            case 17:
                t0b t0bVar = (t0b) view;
                TLObject tLObject2 = gn0Var.m;
                TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption = tLObject2 != null ? (TL_stars.TL_starsGiveawayOption) tLObject2 : null;
                int i9 = gn0Var.i;
                long j2 = gn0Var.h;
                boolean z9 = gn0Var.b;
                TextView textView = t0bVar.f;
                un unVar2 = t0bVar.e;
                boolean z10 = t0bVar.r == tL_starsGiveawayOption;
                t0bVar.a.a(z9, z10);
                t0bVar.r = tL_starsGiveawayOption;
                if (z10) {
                    unVar2.a();
                }
                un unVar3 = t0bVar.d;
                if (tL_starsGiveawayOption == null) {
                    unVar3.c(t0bVar.h, false, true);
                    unVar2.c(t0bVar.n, z10, true);
                    textView.setText("");
                } else {
                    unVar3.c(of6.H(' ', "GiveawayStars", (int) tL_starsGiveawayOption.stars), false, true);
                    unVar2.c(of6.H(',', "BoostingStarOptionPerUser", (int) j2), z10, true);
                    textView.setText(aj0.h().e(tL_starsGiveawayOption.amount, tL_starsGiveawayOption.currency));
                }
                int i10 = i9 + 1;
                t0bVar.s = i10;
                if (!z10) {
                    t0bVar.w.e(true, i10);
                }
                t0bVar.invalidate();
                break;
        }
    }

    @Override // rc9
    public final od9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = viewGroup.getContext();
        rtb rtbVar = this.d;
        switch (i) {
            case 2:
                view = new mo0(context, rtbVar);
                break;
            case 3:
                view = new View(context);
                break;
            case 4:
                int i2 = wtb.a7;
                View eiaVar = new eia(context, wtb.v0(i2, rtbVar), 0);
                uub.h(i2, rtbVar, eiaVar);
                view = eiaVar;
                break;
            case 5:
                view = new vsa(context, rtbVar);
                break;
            case 6:
                View fj5Var = new fj5(context, wtb.L6, 21, 15, 3, false, false, this.d);
                uub.h(wtb.h5, rtbVar, fj5Var);
                view = fj5Var;
                break;
            case 7:
                view = new erb(context, rtbVar);
                break;
            case 8:
                view = new oa(context, rtbVar);
                break;
            case 9:
                view = new x92(context, rtbVar);
                break;
            case 10:
                view = new db3(context, rtbVar);
                break;
            case 11:
                i38 i38Var = new i38(context, rtbVar);
                i38Var.c.setVisibility(8);
                view = i38Var;
                break;
            case 12:
                view = new eu3(context, rtbVar);
                break;
            case 13:
                View pkbVar = new pkb(context, rtbVar);
                uub.h(wtb.h5, rtbVar, pkbVar);
                view = pkbVar;
                break;
            case 14:
                view = new no0(context, rtbVar);
                break;
            case 15:
                jmb jmbVar = new jmb(context, rtbVar);
                jmbVar.setHeight(50);
                view = jmbVar;
                break;
            case 16:
                view = new a64(context, rtbVar);
                break;
            case 17:
                view = new t0b(context, rtbVar);
                break;
            case 18:
                o4b o4bVar = new o4b(context);
                String M0 = of6.M0(2131747550, null);
                boolean z = o4bVar.c == -1;
                o4bVar.c = -1;
                un unVar = o4bVar.a;
                unVar.c(M0, z, true);
                int i3 = wtb.o6;
                wtb.u0(i3);
                uub.U(unVar, i3, null);
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                ImageView imageView = o4bVar.b;
                uub.s(imageView, i3, null, mode);
                if (z) {
                    imageView.animate().rotation(0.0f).setDuration(340L).setInterpolator(j63.h);
                } else {
                    imageView.setRotation(0.0f);
                }
                o4bVar.d = false;
                o4bVar.setWillNotDraw(true);
                view = o4bVar;
                break;
            default:
                view = new ej5(context, rtbVar);
                break;
        }
        return my6.h(view, view, -1, -2);
    }
}
