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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class jp0 extends oa {
    public final z6c d;
    public un9 f;
    public qq0 h;
    public qq0 n;
    public sr5 r;
    public qq0 s;
    public TLRPC.Chat w;
    public ArrayList e = new ArrayList();
    public final HashMap x = new HashMap();

    public jp0(z6c z6cVar) {
        this.d = z6cVar;
        fj2 fj2Var = new fj2(this, (byte) 4);
        qs7 a0 = qs7.a0(yuc.w0);
        a0.a.b(new a30(a0, fj2Var, (byte) 11));
    }

    @Override // tn9
    public final boolean D(vo9 vo9Var) {
        int i = vo9Var.f;
        return i == 2 || i == 11 || i == 8 || i == 10 || i == 15 || i == 12 || i == 17 || i == 18;
    }

    public final int F(TLRPC.Chat chat) {
        Integer num;
        int i;
        TLRPC.ChatFull P0 = cq7.w1(yuc.w0).P0(chat.id);
        if (P0 != null && (i = P0.participants_count) > 0) {
            return i;
        }
        HashMap hashMap = this.x;
        return (hashMap.isEmpty() || (num = (Integer) hashMap.get(Long.valueOf(chat.id))) == null) ? chat.participants_count : num.intValue();
    }

    public final void G() {
        for (int i = 0; i < this.e.size(); i++) {
            if (((ip0) this.e.get(i)).a == 7) {
                g(i);
            }
        }
    }

    @Override // zn9
    public final int b() {
        return this.e.size();
    }

    @Override // zn9
    public final int d(int i) {
        return ((ip0) this.e.get(i)).a;
    }

    @Override // zn9
    public final void t(vo9 vo9Var, int i) {
        int i2 = vo9Var.f;
        View view = vo9Var.a;
        ip0 ip0Var = (ip0) this.e.get(i);
        if (i2 == 0) {
            sr5 sr5Var = (sr5) view;
            this.r = sr5Var;
            sr5Var.setBoostViaGifsText(this.w);
            this.r.setStars(ip0Var.g);
            return;
        }
        if (i2 == 2) {
            nq0 nq0Var = (nq0) view;
            byte b = ip0Var.l;
            int i3 = ip0Var.i;
            TLRPC.User user = (TLRPC.User) ip0Var.f;
            boolean z = ip0Var.b;
            yg0 yg0Var = nq0Var.c;
            z6c z6cVar = nq0Var.a;
            ai0 ai0Var = nq0Var.d;
            q4b q4bVar = nq0Var.e;
            le0 le0Var = nq0Var.b;
            boolean z2 = nq0Var.s == b;
            nq0Var.s = b;
            if (b == 0) {
                ai0Var.k(uo6.M0(2131753496, null));
                nq0Var.setSubtitle(uo6.M0(2131753122, null));
                f8c.W(q4bVar, d7c.l5, z6cVar);
                le0Var.f(16);
                le0Var.h(-15292942, -15630089);
                nq0Var.setDivider(true);
                f8c.Z(nq0Var, nq0Var.getContext(), R.drawable.greydivider_bottom, d7c.V6);
            } else if (b == 1) {
                ai0Var.k(uo6.M0(2131753548, null));
                if (i3 == 1 && user != null) {
                    nq0Var.setSubtitle(nq0Var.e(y50.f(q4bVar, lvc.r(user), false, null, 0)));
                } else if (i3 > 0) {
                    nq0Var.setSubtitle(nq0Var.e(uo6.G(i3, "Recipient", new Object[0])));
                } else {
                    nq0Var.setSubtitle(nq0Var.e(uo6.M0(2131753240, null)));
                }
                f8c.W(q4bVar, d7c.h5, z6cVar);
                le0Var.f(6);
                le0Var.h(-3905294, -6923014);
                nq0Var.setDivider(false);
                f8c.Z(nq0Var, nq0Var.getContext(), R.drawable.greydivider_top, d7c.V6);
            } else if (b == 2) {
                ai0Var.k(uo6.M0(2131753287, null));
                if (i3 == 1 && user != null) {
                    nq0Var.setSubtitle(nq0Var.e(y50.f(q4bVar, lvc.r(user), false, null, 0)));
                } else if (i3 > 0) {
                    nq0Var.setSubtitle(nq0Var.e(uo6.G(i3, "Recipient", new Object[0])));
                } else {
                    nq0Var.setSubtitle(nq0Var.e(uo6.M0(2131753122, null)));
                }
                f8c.W(q4bVar, d7c.h5, z6cVar);
                le0Var.f(25);
                le0Var.h(-3905294, -6923014);
                nq0Var.setDivider(true);
                f8c.Z(nq0Var, nq0Var.getContext(), R.drawable.greydivider_bottom, d7c.V6);
            } else if (b == 3) {
                ai0Var.k(w3c.b(uo6.M0(2131753212, null)));
                nq0Var.setSubtitle(uo6.M0(2131753122, null));
                f8c.W(q4bVar, d7c.l5, z6cVar);
                le0Var.f(26);
                le0Var.h(-146917, -625593);
                nq0Var.setDivider(false);
                f8c.Z(nq0Var, nq0Var.getContext(), R.drawable.greydivider_top, d7c.V6);
            }
            nq0Var.f.a(z, z2);
            yg0Var.setImageDrawable(le0Var);
            yg0Var.setRoundRadius(cn.M(20.0f));
            return;
        }
        if (i2 == 5) {
            q5b q5bVar = (q5b) view;
            List list = ip0Var.k;
            int i4 = ip0Var.i;
            q5bVar.getClass();
            String[] strArr = new String[list.size()];
            for (int i5 = 0; i5 < list.size(); i5++) {
                strArr[i5] = String.valueOf((Integer) list.get(i5));
            }
            q5bVar.a.b(i4, null, strArr);
            q5bVar.setCallBack(this.h);
            return;
        }
        if (i2 == 6) {
            ((tr5) view).setText(ip0Var.c);
            return;
        }
        if (i2 == 7) {
            l4c l4cVar = (l4c) view;
            l4cVar.setText(ip0Var.c);
            l4cVar.setBackground(ip0Var.g);
            return;
        }
        switch (i2) {
            case 9:
                jc2 jc2Var = (jc2) view;
                TLRPC.InputPeer inputPeer = ip0Var.d;
                if (inputPeer == null) {
                    TLRPC.Chat chat = ip0Var.e;
                    jc2Var.f(chat, ip0Var.i, ip0Var.g, F(chat));
                } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                    TLRPC.Chat O0 = cq7.w1(yuc.w0).O0(Long.valueOf(inputPeer.chat_id));
                    jc2Var.f(O0, ip0Var.i, ip0Var.g, F(O0));
                } else if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                    TLRPC.Chat O02 = cq7.w1(yuc.w0).O0(Long.valueOf(inputPeer.channel_id));
                    jc2Var.f(O02, ip0Var.i, ip0Var.g, F(O02));
                }
                jc2Var.setChatDeleteListener(this.n);
                break;
            case 10:
                ((he3) view).setDate(ip0Var.h);
                break;
            case 11:
                ee8 ee8Var = (ee8) view;
                byte b2 = ip0Var.l;
                boolean z3 = ip0Var.b;
                boolean z4 = ip0Var.g;
                List list2 = (List) ip0Var.f;
                TLRPC.Chat chat2 = this.w;
                ai0 ai0Var2 = ee8Var.d;
                ee8Var.s = b2;
                boolean V = fh2.V(chat2);
                if (b2 == 0) {
                    ai0Var2.k(uo6.a0(null, null, V ? 2131753553 : 2131753554, new Object[0]));
                } else if (b2 == 1) {
                    ai0Var2.k(uo6.a0(null, null, V ? 2131753291 : 2131753292, new Object[0]));
                }
                ee8Var.f.a(z3, false);
                ee8Var.setDivider(z4);
                f8c.W(ee8Var.e, d7c.h5, ee8Var.a);
                if (list2.size() == 0) {
                    ee8Var.setSubtitle(ee8Var.e(uo6.M0(2131753477, null)));
                    break;
                } else if (list2.size() <= 3) {
                    if (list2.size() == 1) {
                        ee8Var.setSubtitle(ee8Var.e(uo6.a0("BoostingFromAllCountries1", null, 2131753476, ((TLRPC.TL_help_country) list2.get(0)).default_name)));
                        break;
                    } else if (list2.size() == 2) {
                        ee8Var.setSubtitle(ee8Var.e(uo6.a0("BoostingFromAllCountries2", null, 2131753475, ((TLRPC.TL_help_country) list2.get(0)).default_name, ((TLRPC.TL_help_country) list2.get(1)).default_name)));
                        break;
                    } else {
                        ee8Var.setSubtitle(ee8Var.e(uo6.a0("BoostingFromAllCountries3", null, 2131753474, ((TLRPC.TL_help_country) list2.get(0)).default_name, ((TLRPC.TL_help_country) list2.get(1)).default_name, ((TLRPC.TL_help_country) list2.get(2)).default_name)));
                        break;
                    }
                } else {
                    ee8Var.setSubtitle(ee8Var.e(uo6.G(list2.size(), "BoostingFromCountriesCount", new Object[0])));
                    break;
                }
            case 12:
                wy3 wy3Var = (wy3) view;
                TLObject tLObject = ip0Var.m;
                int i6 = ip0Var.i;
                int i7 = ip0Var.j;
                long j = ip0Var.h;
                CharSequence charSequence = ip0Var.c;
                boolean z5 = ip0Var.g;
                boolean z6 = ip0Var.b;
                wy3Var.w = tLObject;
                ai0 ai0Var3 = wy3Var.d;
                if (i6 >= 12) {
                    ai0Var3.k(uo6.G(1, "Years", new Object[0]));
                } else {
                    ai0Var3.k(uo6.G(i6, "Months", new Object[0]));
                }
                StringBuilder sb = new StringBuilder();
                sb.append(yk0.h().e(i7 > 0 ? j / i7 : j, charSequence.toString()));
                sb.append(" x ");
                sb.append(i7);
                wy3Var.setSubtitle(sb.toString());
                q4b q4bVar2 = wy3Var.s;
                yk0 h = yk0.h();
                if (i7 <= 0) {
                    j = 0;
                }
                q4bVar2.l(h.e(j, charSequence.toString()), false);
                wy3Var.setDivider(z5);
                wy3Var.f.a(z6, false);
                break;
            case 13:
                wxb wxbVar = (wxb) view;
                wxbVar.setText(ip0Var.c);
                int i8 = ip0Var.i;
                kp kpVar = wxbVar.r;
                String G = i8 > 0 ? uo6.G(i8, "BoostingBoostsCountTitle", Integer.valueOf(i8)) : "";
                kpVar.a();
                kpVar.c(G, true, true);
                break;
            case 14:
                ((oq0) view).setGiveaway((TL_stories.PrepaidGiveaway) ip0Var.f);
                break;
            case 15:
                rzb rzbVar = (rzb) view;
                CharSequence charSequence2 = ip0Var.c;
                boolean z7 = ip0Var.b;
                boolean z8 = ip0Var.g;
                rzbVar.O = ip0Var.l;
                rzbVar.f(charSequence2, z7, z8);
                break;
            case 16:
                ya4 ya4Var = (ya4) view;
                ya4Var.setCount(ip0Var.i);
                ya4Var.setAfterTextChangedListener(this.s);
                break;
            case 17:
                rdb rdbVar = (rdb) view;
                TLObject tLObject2 = ip0Var.m;
                TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption = tLObject2 != null ? (TL_stars.TL_starsGiveawayOption) tLObject2 : null;
                int i9 = ip0Var.i;
                long j2 = ip0Var.h;
                boolean z9 = ip0Var.b;
                TextView textView = rdbVar.f;
                kp kpVar2 = rdbVar.e;
                boolean z10 = rdbVar.r == tL_starsGiveawayOption;
                rdbVar.a.a(z9, z10);
                rdbVar.r = tL_starsGiveawayOption;
                if (z10) {
                    kpVar2.a();
                }
                kp kpVar3 = rdbVar.d;
                if (tL_starsGiveawayOption == null) {
                    kpVar3.c(rdbVar.h, false, true);
                    kpVar2.c(rdbVar.n, z10, true);
                    textView.setText("");
                } else {
                    kpVar3.c(uo6.H(' ', "GiveawayStars", (int) tL_starsGiveawayOption.stars), false, true);
                    kpVar2.c(uo6.H(',', "BoostingStarOptionPerUser", (int) j2), z10, true);
                    textView.setText(yk0.h().e(tL_starsGiveawayOption.amount, tL_starsGiveawayOption.currency));
                }
                int i10 = i9 + 1;
                rdbVar.s = i10;
                if (!z10) {
                    rdbVar.w.f(true, i10);
                }
                rdbVar.invalidate();
                break;
        }
    }

    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = viewGroup.getContext();
        z6c z6cVar = this.d;
        switch (i) {
            case 2:
                view = new nq0(context, z6cVar);
                break;
            case 3:
                view = new View(context);
                break;
            case 4:
                int i2 = d7c.U6;
                View quaVar = new qua(context, d7c.u0(i2, z6cVar), 0);
                f8c.h(i2, z6cVar, quaVar);
                view = quaVar;
                break;
            case 5:
                view = new q5b(context, z6cVar);
                break;
            case 6:
                View tr5Var = new tr5(context, d7c.F6, 21, 15, 3, false, false, this.d);
                f8c.h(d7c.b5, z6cVar, tr5Var);
                view = tr5Var;
                break;
            case 7:
                view = new l4c(context, z6cVar);
                break;
            case 8:
                view = new ra(context, z6cVar);
                break;
            case 9:
                view = new jc2(context, z6cVar);
                break;
            case 10:
                view = new he3(context, z6cVar);
                break;
            case 11:
                ee8 ee8Var = new ee8(context, z6cVar);
                ee8Var.c.setVisibility(8);
                view = ee8Var;
                break;
            case 12:
                view = new wy3(context, z6cVar);
                break;
            case 13:
                View wxbVar = new wxb(context, z6cVar);
                f8c.h(d7c.b5, z6cVar, wxbVar);
                view = wxbVar;
                break;
            case 14:
                view = new oq0(context, z6cVar);
                break;
            case 15:
                rzb rzbVar = new rzb(context, z6cVar);
                rzbVar.setHeight(50);
                view = rzbVar;
                break;
            case 16:
                view = new ya4(context, z6cVar);
                break;
            case 17:
                view = new rdb(context, z6cVar);
                break;
            case 18:
                mhb mhbVar = new mhb(context);
                String M0 = uo6.M0(2131747401, null);
                boolean z = mhbVar.c == -1;
                mhbVar.c = -1;
                kp kpVar = mhbVar.a;
                kpVar.c(M0, z, true);
                int i3 = d7c.i6;
                d7c.t0(i3);
                f8c.U(kpVar, i3, null);
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                ImageView imageView = mhbVar.b;
                f8c.s(imageView, i3, null, mode);
                if (z) {
                    imageView.animate().rotation(0.0f).setDuration(340L).setInterpolator(k93.h);
                } else {
                    imageView.setRotation(0.0f);
                }
                mhbVar.d = false;
                mhbVar.setWillNotDraw(true);
                view = mhbVar;
                break;
            default:
                view = new sr5(context, z6cVar);
                break;
        }
        return jz6.h(view, view, -1, -2);
    }
}
