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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class km0 extends ka {
    public final kqb d;
    public l99 f;
    public sn0 h;
    public sn0 n;
    public jg5 r;
    public sn0 s;
    public TLRPC.Chat w;
    public ArrayList e = new ArrayList();
    public final HashMap x = new HashMap();

    public km0(kqb kqbVar) {
        this.d = kqbVar;
        cf2 cf2Var = new cf2(this, (byte) 5);
        rg7 a0 = rg7.a0(pdc.t0);
        a0.a.c(new z20(a0, cf2Var, (byte) 8));
    }

    @Override // k99
    public final boolean D(na9 na9Var) {
        int i = na9Var.f;
        return i == 2 || i == 11 || i == 8 || i == 10 || i == 15 || i == 12 || i == 17 || i == 18;
    }

    public final int F(TLRPC.Chat chat) {
        Integer num;
        int i;
        TLRPC.ChatFull N0 = ce7.s1(pdc.t0).N0(chat.id);
        if (N0 != null && (i = N0.participants_count) > 0) {
            return i;
        }
        HashMap hashMap = this.x;
        return (hashMap.isEmpty() || (num = (Integer) hashMap.get(Long.valueOf(chat.id))) == null) ? chat.participants_count : num.intValue();
    }

    public final void G() {
        for (int i = 0; i < this.e.size(); i++) {
            if (((jm0) this.e.get(i)).a == 7) {
                g(i);
            }
        }
    }

    @Override // r99
    public final int b() {
        return this.e.size();
    }

    @Override // r99
    public final int d(int i) {
        return ((jm0) this.e.get(i)).a;
    }

    @Override // r99
    public final void t(na9 na9Var, int i) {
        int i2 = na9Var.f;
        View view = na9Var.a;
        jm0 jm0Var = (jm0) this.e.get(i);
        if (i2 == 0) {
            jg5 jg5Var = (jg5) view;
            this.r = jg5Var;
            jg5Var.setBoostViaGifsText(this.w);
            this.r.setStars(jm0Var.g);
            return;
        }
        if (i2 == 2) {
            pn0 pn0Var = (pn0) view;
            byte b = jm0Var.l;
            int i3 = jm0Var.i;
            TLRPC.User user = (TLRPC.User) jm0Var.f;
            boolean z = jm0Var.b;
            de0 de0Var = pn0Var.c;
            kqb kqbVar = pn0Var.a;
            ff0 ff0Var = pn0Var.d;
            qoa qoaVar = pn0Var.e;
            rb0 rb0Var = pn0Var.b;
            boolean z2 = pn0Var.s == b;
            pn0Var.s = b;
            if (b == 0) {
                ff0Var.k(sc6.M0(2131753526, null));
                pn0Var.setSubtitle(sc6.M0(2131753152, null));
                nrb.W(qoaVar, pqb.r5, kqbVar);
                rb0Var.f(16);
                rb0Var.h(-15292942, -15630089);
                pn0Var.setDivider(true);
                nrb.Z(pn0Var, pn0Var.getContext(), R.drawable.greydivider_bottom, pqb.b7);
            } else if (b == 1) {
                ff0Var.k(sc6.M0(2131753578, null));
                if (i3 == 1 && user != null) {
                    pn0Var.setSubtitle(pn0Var.e(b00.f(qoaVar, cec.r(user), false, null, 0)));
                } else if (i3 > 0) {
                    pn0Var.setSubtitle(pn0Var.e(sc6.G(i3, "Recipient", new Object[0])));
                } else {
                    pn0Var.setSubtitle(pn0Var.e(sc6.M0(2131753270, null)));
                }
                nrb.W(qoaVar, pqb.n5, kqbVar);
                rb0Var.f(6);
                rb0Var.h(-3905294, -6923014);
                pn0Var.setDivider(false);
                nrb.Z(pn0Var, pn0Var.getContext(), R.drawable.greydivider_top, pqb.b7);
            } else if (b == 2) {
                ff0Var.k(sc6.M0(2131753317, null));
                if (i3 == 1 && user != null) {
                    pn0Var.setSubtitle(pn0Var.e(b00.f(qoaVar, cec.r(user), false, null, 0)));
                } else if (i3 > 0) {
                    pn0Var.setSubtitle(pn0Var.e(sc6.G(i3, "Recipient", new Object[0])));
                } else {
                    pn0Var.setSubtitle(pn0Var.e(sc6.M0(2131753152, null)));
                }
                nrb.W(qoaVar, pqb.n5, kqbVar);
                rb0Var.f(25);
                rb0Var.h(-3905294, -6923014);
                pn0Var.setDivider(true);
                nrb.Z(pn0Var, pn0Var.getContext(), R.drawable.greydivider_bottom, pqb.b7);
            } else if (b == 3) {
                ff0Var.k(hnb.b(sc6.M0(2131753242, null)));
                pn0Var.setSubtitle(sc6.M0(2131753152, null));
                nrb.W(qoaVar, pqb.r5, kqbVar);
                rb0Var.f(26);
                rb0Var.h(-146917, -625593);
                pn0Var.setDivider(false);
                nrb.Z(pn0Var, pn0Var.getContext(), R.drawable.greydivider_top, pqb.b7);
            }
            pn0Var.f.a(z, z2);
            de0Var.setImageDrawable(rb0Var);
            de0Var.setRoundRadius(gl.M(20.0f));
            return;
        }
        if (i2 == 5) {
            qpa qpaVar = (qpa) view;
            List list = jm0Var.k;
            int i4 = jm0Var.i;
            qpaVar.getClass();
            String[] strArr = new String[list.size()];
            for (int i5 = 0; i5 < list.size(); i5++) {
                strArr[i5] = String.valueOf((Integer) list.get(i5));
            }
            qpaVar.a.b(i4, null, strArr);
            qpaVar.setCallBack(this.h);
            return;
        }
        if (i2 == 6) {
            ((kg5) view).setText(jm0Var.c);
            return;
        }
        if (i2 == 7) {
            wnb wnbVar = (wnb) view;
            wnbVar.setText(jm0Var.c);
            wnbVar.setBackground(jm0Var.g);
            return;
        }
        switch (i2) {
            case 9:
                p82 p82Var = (p82) view;
                TLRPC.InputPeer inputPeer = jm0Var.d;
                if (inputPeer == null) {
                    TLRPC.Chat chat = jm0Var.e;
                    p82Var.f(chat, jm0Var.i, jm0Var.g, F(chat));
                } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                    TLRPC.Chat M0 = ce7.s1(pdc.t0).M0(Long.valueOf(inputPeer.chat_id));
                    p82Var.f(M0, jm0Var.i, jm0Var.g, F(M0));
                } else if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                    TLRPC.Chat M02 = ce7.s1(pdc.t0).M0(Long.valueOf(inputPeer.channel_id));
                    p82Var.f(M02, jm0Var.i, jm0Var.g, F(M02));
                }
                p82Var.setChatDeleteListener(this.n);
                break;
            case 10:
                ((n93) view).setDate(jm0Var.h);
                break;
            case 11:
                h08 h08Var = (h08) view;
                byte b2 = jm0Var.l;
                boolean z3 = jm0Var.b;
                boolean z4 = jm0Var.g;
                List list2 = (List) jm0Var.f;
                TLRPC.Chat chat2 = this.w;
                ff0 ff0Var2 = h08Var.d;
                h08Var.s = b2;
                boolean V = fd2.V(chat2);
                if (b2 == 0) {
                    ff0Var2.k(sc6.a0(null, null, V ? 2131753583 : 2131753584, new Object[0]));
                } else if (b2 == 1) {
                    ff0Var2.k(sc6.a0(null, null, V ? 2131753321 : 2131753322, new Object[0]));
                }
                h08Var.f.a(z3, false);
                h08Var.setDivider(z4);
                nrb.W(h08Var.e, pqb.n5, h08Var.a);
                if (list2.size() == 0) {
                    h08Var.setSubtitle(h08Var.e(sc6.M0(2131753507, null)));
                    break;
                } else if (list2.size() <= 3) {
                    if (list2.size() == 1) {
                        h08Var.setSubtitle(h08Var.e(sc6.a0("BoostingFromAllCountries1", null, 2131753506, ((TLRPC.TL_help_country) list2.get(0)).default_name)));
                        break;
                    } else if (list2.size() == 2) {
                        h08Var.setSubtitle(h08Var.e(sc6.a0("BoostingFromAllCountries2", null, 2131753505, ((TLRPC.TL_help_country) list2.get(0)).default_name, ((TLRPC.TL_help_country) list2.get(1)).default_name)));
                        break;
                    } else {
                        h08Var.setSubtitle(h08Var.e(sc6.a0("BoostingFromAllCountries3", null, 2131753504, ((TLRPC.TL_help_country) list2.get(0)).default_name, ((TLRPC.TL_help_country) list2.get(1)).default_name, ((TLRPC.TL_help_country) list2.get(2)).default_name)));
                        break;
                    }
                } else {
                    h08Var.setSubtitle(h08Var.e(sc6.G(list2.size(), "BoostingFromCountriesCount", new Object[0])));
                    break;
                }
            case 12:
                ms3 ms3Var = (ms3) view;
                TLObject tLObject = jm0Var.m;
                int i6 = jm0Var.i;
                int i7 = jm0Var.j;
                long j = jm0Var.h;
                CharSequence charSequence = jm0Var.c;
                boolean z5 = jm0Var.g;
                boolean z6 = jm0Var.b;
                ms3Var.w = tLObject;
                ff0 ff0Var3 = ms3Var.d;
                if (i6 >= 12) {
                    ff0Var3.k(sc6.G(1, "Years", new Object[0]));
                } else {
                    ff0Var3.k(sc6.G(i6, "Months", new Object[0]));
                }
                StringBuilder sb = new StringBuilder();
                sb.append(di0.h().e(i7 > 0 ? j / i7 : j, charSequence.toString()));
                sb.append(" x ");
                sb.append(i7);
                ms3Var.setSubtitle(sb.toString());
                qoa qoaVar2 = ms3Var.s;
                di0 h = di0.h();
                if (i7 <= 0) {
                    j = 0;
                }
                qoaVar2.l(h.e(j, charSequence.toString()), false);
                ms3Var.setDivider(z5);
                ms3Var.f.a(z6, false);
                break;
            case 13:
                khb khbVar = (khb) view;
                khbVar.setText(jm0Var.c);
                int i8 = jm0Var.i;
                hn hnVar = khbVar.r;
                String G = i8 > 0 ? sc6.G(i8, "BoostingBoostsCountTitle", Integer.valueOf(i8)) : "";
                hnVar.a();
                hnVar.c(G, true, true);
                break;
            case 14:
                ((qn0) view).setGiveaway((TL_stories.PrepaidGiveaway) jm0Var.f);
                break;
            case 15:
                ejb ejbVar = (ejb) view;
                CharSequence charSequence2 = jm0Var.c;
                boolean z7 = jm0Var.b;
                boolean z8 = jm0Var.g;
                ejbVar.L = jm0Var.l;
                ejbVar.f(charSequence2, z7, z8);
                break;
            case 16:
                h44 h44Var = (h44) view;
                h44Var.setCount(jm0Var.i);
                h44Var.setAfterTextChangedListener(this.s);
                break;
            case 17:
                oxa oxaVar = (oxa) view;
                TLObject tLObject2 = jm0Var.m;
                TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption = tLObject2 != null ? (TL_stars.TL_starsGiveawayOption) tLObject2 : null;
                int i9 = jm0Var.i;
                long j2 = jm0Var.h;
                boolean z9 = jm0Var.b;
                TextView textView = oxaVar.f;
                hn hnVar2 = oxaVar.e;
                boolean z10 = oxaVar.r == tL_starsGiveawayOption;
                oxaVar.a.a(z9, z10);
                oxaVar.r = tL_starsGiveawayOption;
                if (z10) {
                    hnVar2.a();
                }
                hn hnVar3 = oxaVar.d;
                if (tL_starsGiveawayOption == null) {
                    hnVar3.c(oxaVar.h, false, true);
                    hnVar2.c(oxaVar.n, z10, true);
                    textView.setText("");
                } else {
                    hnVar3.c(sc6.H(' ', "GiveawayStars", (int) tL_starsGiveawayOption.stars), false, true);
                    hnVar2.c(sc6.H(',', "BoostingStarOptionPerUser", (int) j2), z10, true);
                    textView.setText(di0.h().e(tL_starsGiveawayOption.amount, tL_starsGiveawayOption.currency));
                }
                int i10 = i9 + 1;
                oxaVar.s = i10;
                if (!z10) {
                    oxaVar.w.e(true, i10);
                }
                oxaVar.invalidate();
                break;
        }
    }

    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = viewGroup.getContext();
        kqb kqbVar = this.d;
        switch (i) {
            case 2:
                view = new pn0(context, kqbVar);
                break;
            case 3:
                view = new View(context);
                break;
            case 4:
                int i2 = pqb.a7;
                View efaVar = new efa(context, pqb.v0(i2, kqbVar), 0);
                nrb.h(i2, kqbVar, efaVar);
                view = efaVar;
                break;
            case 5:
                view = new qpa(context, kqbVar);
                break;
            case 6:
                View kg5Var = new kg5(context, pqb.L6, 21, 15, 3, false, false, this.d);
                nrb.h(pqb.h5, kqbVar, kg5Var);
                view = kg5Var;
                break;
            case 7:
                view = new wnb(context, kqbVar);
                break;
            case 8:
                view = new na(context, kqbVar);
                break;
            case 9:
                view = new p82(context, kqbVar);
                break;
            case 10:
                view = new n93(context, kqbVar);
                break;
            case 11:
                h08 h08Var = new h08(context, kqbVar);
                h08Var.c.setVisibility(8);
                view = h08Var;
                break;
            case 12:
                view = new ms3(context, kqbVar);
                break;
            case 13:
                View khbVar = new khb(context, kqbVar);
                nrb.h(pqb.h5, kqbVar, khbVar);
                view = khbVar;
                break;
            case 14:
                view = new qn0(context, kqbVar);
                break;
            case 15:
                ejb ejbVar = new ejb(context, kqbVar);
                ejbVar.setHeight(50);
                view = ejbVar;
                break;
            case 16:
                view = new h44(context, kqbVar);
                break;
            case 17:
                view = new oxa(context, kqbVar);
                break;
            case 18:
                l1b l1bVar = new l1b(context);
                String M0 = sc6.M0(2131747555, null);
                boolean z = l1bVar.c == -1;
                l1bVar.c = -1;
                hn hnVar = l1bVar.a;
                hnVar.c(M0, z, true);
                int i3 = pqb.o6;
                pqb.u0(i3);
                nrb.U(hnVar, i3, null);
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                ImageView imageView = l1bVar.b;
                nrb.s(imageView, i3, null, mode);
                if (z) {
                    imageView.animate().rotation(0.0f).setDuration(340L).setInterpolator(t43.h);
                } else {
                    imageView.setRotation(0.0f);
                }
                l1bVar.d = false;
                l1bVar.setWillNotDraw(true);
                view = l1bVar;
                break;
            default:
                view = new jg5(context, kqbVar);
                break;
        }
        return uv6.h(view, view, -1, -2);
    }
}
