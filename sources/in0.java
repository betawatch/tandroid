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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class in0 extends la {
    public final stb d;
    public mc9 f;
    public qo0 h;
    public qo0 n;
    public gj5 r;
    public qo0 s;
    public TLRPC.Chat w;
    public ArrayList e = new ArrayList();
    public final HashMap x = new HashMap();

    public in0(stb stbVar) {
        this.d = stbVar;
        kg2 kg2Var = new kg2(this, (byte) 5);
        pj7 a0 = pj7.a0(ygc.t0);
        a0.a.b(new x30(a0, kg2Var, (byte) 8));
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        int i = pd9Var.f;
        return i == 2 || i == 11 || i == 8 || i == 10 || i == 15 || i == 12 || i == 17 || i == 18;
    }

    public final int F(TLRPC.Chat chat) {
        Integer num;
        int i;
        TLRPC.ChatFull N0 = ah7.s1(ygc.t0).N0(chat.id);
        if (N0 != null && (i = N0.participants_count) > 0) {
            return i;
        }
        HashMap hashMap = this.x;
        return (hashMap.isEmpty() || (num = (Integer) hashMap.get(Long.valueOf(chat.id))) == null) ? chat.participants_count : num.intValue();
    }

    public final void G() {
        for (int i = 0; i < this.e.size(); i++) {
            if (((hn0) this.e.get(i)).a == 7) {
                g(i);
            }
        }
    }

    @Override // sc9
    public final int b() {
        return this.e.size();
    }

    @Override // sc9
    public final int d(int i) {
        return ((hn0) this.e.get(i)).a;
    }

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        int i2 = pd9Var.f;
        View view = pd9Var.a;
        hn0 hn0Var = (hn0) this.e.get(i);
        if (i2 == 0) {
            gj5 gj5Var = (gj5) view;
            this.r = gj5Var;
            gj5Var.setBoostViaGifsText(this.w);
            this.r.setStars(hn0Var.g);
            return;
        }
        if (i2 == 2) {
            no0 no0Var = (no0) view;
            byte b = hn0Var.l;
            int i3 = hn0Var.i;
            TLRPC.User user = (TLRPC.User) hn0Var.f;
            boolean z = hn0Var.b;
            bf0 bf0Var = no0Var.c;
            stb stbVar = no0Var.a;
            dg0 dg0Var = no0Var.d;
            ura uraVar = no0Var.e;
            pc0 pc0Var = no0Var.b;
            boolean z2 = no0Var.s == b;
            no0Var.s = b;
            if (b == 0) {
                dg0Var.k(qf6.M0(2131753526, null));
                no0Var.setSubtitle(qf6.M0(2131753152, null));
                uub.W(uraVar, wtb.r5, stbVar);
                pc0Var.f(16);
                pc0Var.h(-15292942, -15630089);
                no0Var.setDivider(true);
                uub.Z(no0Var, no0Var.getContext(), R.drawable.greydivider_bottom, wtb.b7);
            } else if (b == 1) {
                dg0Var.k(qf6.M0(2131753578, null));
                if (i3 == 1 && user != null) {
                    no0Var.setSubtitle(no0Var.e(a10.f(uraVar, mhc.r(user), false, null, 0)));
                } else if (i3 > 0) {
                    no0Var.setSubtitle(no0Var.e(qf6.G(i3, "Recipient", new Object[0])));
                } else {
                    no0Var.setSubtitle(no0Var.e(qf6.M0(2131753270, null)));
                }
                uub.W(uraVar, wtb.n5, stbVar);
                pc0Var.f(6);
                pc0Var.h(-3905294, -6923014);
                no0Var.setDivider(false);
                uub.Z(no0Var, no0Var.getContext(), R.drawable.greydivider_top, wtb.b7);
            } else if (b == 2) {
                dg0Var.k(qf6.M0(2131753317, null));
                if (i3 == 1 && user != null) {
                    no0Var.setSubtitle(no0Var.e(a10.f(uraVar, mhc.r(user), false, null, 0)));
                } else if (i3 > 0) {
                    no0Var.setSubtitle(no0Var.e(qf6.G(i3, "Recipient", new Object[0])));
                } else {
                    no0Var.setSubtitle(no0Var.e(qf6.M0(2131753152, null)));
                }
                uub.W(uraVar, wtb.n5, stbVar);
                pc0Var.f(25);
                pc0Var.h(-3905294, -6923014);
                no0Var.setDivider(true);
                uub.Z(no0Var, no0Var.getContext(), R.drawable.greydivider_bottom, wtb.b7);
            } else if (b == 3) {
                dg0Var.k(qqb.b(qf6.M0(2131753242, null)));
                no0Var.setSubtitle(qf6.M0(2131753152, null));
                uub.W(uraVar, wtb.r5, stbVar);
                pc0Var.f(26);
                pc0Var.h(-146917, -625593);
                no0Var.setDivider(false);
                uub.Z(no0Var, no0Var.getContext(), R.drawable.greydivider_top, wtb.b7);
            }
            no0Var.f.a(z, z2);
            bf0Var.setImageDrawable(pc0Var);
            bf0Var.setRoundRadius(pl.M(20.0f));
            return;
        }
        if (i2 == 5) {
            wsa wsaVar = (wsa) view;
            List list = hn0Var.k;
            int i4 = hn0Var.i;
            wsaVar.getClass();
            String[] strArr = new String[list.size()];
            for (int i5 = 0; i5 < list.size(); i5++) {
                strArr[i5] = String.valueOf((Integer) list.get(i5));
            }
            wsaVar.a.b(i4, null, strArr);
            wsaVar.setCallBack(this.h);
            return;
        }
        if (i2 == 6) {
            ((hj5) view).setText(hn0Var.c);
            return;
        }
        if (i2 == 7) {
            frb frbVar = (frb) view;
            frbVar.setText(hn0Var.c);
            frbVar.setBackground(hn0Var.g);
            return;
        }
        switch (i2) {
            case 9:
                y92 y92Var = (y92) view;
                TLRPC.InputPeer inputPeer = hn0Var.d;
                if (inputPeer == null) {
                    TLRPC.Chat chat = hn0Var.e;
                    y92Var.f(chat, hn0Var.i, hn0Var.g, F(chat));
                } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                    TLRPC.Chat M0 = ah7.s1(ygc.t0).M0(Long.valueOf(inputPeer.chat_id));
                    y92Var.f(M0, hn0Var.i, hn0Var.g, F(M0));
                } else if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                    TLRPC.Chat M02 = ah7.s1(ygc.t0).M0(Long.valueOf(inputPeer.channel_id));
                    y92Var.f(M02, hn0Var.i, hn0Var.g, F(M02));
                }
                y92Var.setChatDeleteListener(this.n);
                break;
            case 10:
                ((eb3) view).setDate(hn0Var.h);
                break;
            case 11:
                j38 j38Var = (j38) view;
                byte b2 = hn0Var.l;
                boolean z3 = hn0Var.b;
                boolean z4 = hn0Var.g;
                List list2 = (List) hn0Var.f;
                TLRPC.Chat chat2 = this.w;
                dg0 dg0Var2 = j38Var.d;
                j38Var.s = b2;
                boolean V = oe2.V(chat2);
                if (b2 == 0) {
                    dg0Var2.k(qf6.a0(null, null, V ? 2131753583 : 2131753584, new Object[0]));
                } else if (b2 == 1) {
                    dg0Var2.k(qf6.a0(null, null, V ? 2131753321 : 2131753322, new Object[0]));
                }
                j38Var.f.a(z3, false);
                j38Var.setDivider(z4);
                uub.W(j38Var.e, wtb.n5, j38Var.a);
                if (list2.size() == 0) {
                    j38Var.setSubtitle(j38Var.e(qf6.M0(2131753507, null)));
                    break;
                } else if (list2.size() <= 3) {
                    if (list2.size() == 1) {
                        j38Var.setSubtitle(j38Var.e(qf6.a0("BoostingFromAllCountries1", null, 2131753506, ((TLRPC.TL_help_country) list2.get(0)).default_name)));
                        break;
                    } else if (list2.size() == 2) {
                        j38Var.setSubtitle(j38Var.e(qf6.a0("BoostingFromAllCountries2", null, 2131753505, ((TLRPC.TL_help_country) list2.get(0)).default_name, ((TLRPC.TL_help_country) list2.get(1)).default_name)));
                        break;
                    } else {
                        j38Var.setSubtitle(j38Var.e(qf6.a0("BoostingFromAllCountries3", null, 2131753504, ((TLRPC.TL_help_country) list2.get(0)).default_name, ((TLRPC.TL_help_country) list2.get(1)).default_name, ((TLRPC.TL_help_country) list2.get(2)).default_name)));
                        break;
                    }
                } else {
                    j38Var.setSubtitle(j38Var.e(qf6.G(list2.size(), "BoostingFromCountriesCount", new Object[0])));
                    break;
                }
            case 12:
                fu3 fu3Var = (fu3) view;
                TLObject tLObject = hn0Var.m;
                int i6 = hn0Var.i;
                int i7 = hn0Var.j;
                long j = hn0Var.h;
                CharSequence charSequence = hn0Var.c;
                boolean z5 = hn0Var.g;
                boolean z6 = hn0Var.b;
                fu3Var.w = tLObject;
                dg0 dg0Var3 = fu3Var.d;
                if (i6 >= 12) {
                    dg0Var3.k(qf6.G(1, "Years", new Object[0]));
                } else {
                    dg0Var3.k(qf6.G(i6, "Months", new Object[0]));
                }
                StringBuilder sb = new StringBuilder();
                sb.append(bj0.h().e(i7 > 0 ? j / i7 : j, charSequence.toString()));
                sb.append(" x ");
                sb.append(i7);
                fu3Var.setSubtitle(sb.toString());
                ura uraVar2 = fu3Var.s;
                bj0 h = bj0.h();
                if (i7 <= 0) {
                    j = 0;
                }
                uraVar2.l(h.e(j, charSequence.toString()), false);
                fu3Var.setDivider(z5);
                fu3Var.f.a(z6, false);
                break;
            case 13:
                qkb qkbVar = (qkb) view;
                qkbVar.setText(hn0Var.c);
                int i8 = hn0Var.i;
                vn vnVar = qkbVar.r;
                String G = i8 > 0 ? qf6.G(i8, "BoostingBoostsCountTitle", Integer.valueOf(i8)) : "";
                vnVar.a();
                vnVar.c(G, true, true);
                break;
            case 14:
                ((oo0) view).setGiveaway((TL_stories.PrepaidGiveaway) hn0Var.f);
                break;
            case 15:
                kmb kmbVar = (kmb) view;
                CharSequence charSequence2 = hn0Var.c;
                boolean z7 = hn0Var.b;
                boolean z8 = hn0Var.g;
                kmbVar.L = hn0Var.l;
                kmbVar.f(charSequence2, z7, z8);
                break;
            case 16:
                b64 b64Var = (b64) view;
                b64Var.setCount(hn0Var.i);
                b64Var.setAfterTextChangedListener(this.s);
                break;
            case 17:
                u0b u0bVar = (u0b) view;
                TLObject tLObject2 = hn0Var.m;
                TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption = tLObject2 != null ? (TL_stars.TL_starsGiveawayOption) tLObject2 : null;
                int i9 = hn0Var.i;
                long j2 = hn0Var.h;
                boolean z9 = hn0Var.b;
                TextView textView = u0bVar.f;
                vn vnVar2 = u0bVar.e;
                boolean z10 = u0bVar.r == tL_starsGiveawayOption;
                u0bVar.a.a(z9, z10);
                u0bVar.r = tL_starsGiveawayOption;
                if (z10) {
                    vnVar2.a();
                }
                vn vnVar3 = u0bVar.d;
                if (tL_starsGiveawayOption == null) {
                    vnVar3.c(u0bVar.h, false, true);
                    vnVar2.c(u0bVar.n, z10, true);
                    textView.setText("");
                } else {
                    vnVar3.c(qf6.H(' ', "GiveawayStars", (int) tL_starsGiveawayOption.stars), false, true);
                    vnVar2.c(qf6.H(',', "BoostingStarOptionPerUser", (int) j2), z10, true);
                    textView.setText(bj0.h().e(tL_starsGiveawayOption.amount, tL_starsGiveawayOption.currency));
                }
                int i10 = i9 + 1;
                u0bVar.s = i10;
                if (!z10) {
                    u0bVar.w.e(true, i10);
                }
                u0bVar.invalidate();
                break;
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = viewGroup.getContext();
        stb stbVar = this.d;
        switch (i) {
            case 2:
                view = new no0(context, stbVar);
                break;
            case 3:
                view = new View(context);
                break;
            case 4:
                int i2 = wtb.a7;
                View fiaVar = new fia(context, wtb.v0(i2, stbVar), 0);
                uub.h(i2, stbVar, fiaVar);
                view = fiaVar;
                break;
            case 5:
                view = new wsa(context, stbVar);
                break;
            case 6:
                View hj5Var = new hj5(context, wtb.L6, 21, 15, 3, false, false, this.d);
                uub.h(wtb.h5, stbVar, hj5Var);
                view = hj5Var;
                break;
            case 7:
                view = new frb(context, stbVar);
                break;
            case 8:
                view = new oa(context, stbVar);
                break;
            case 9:
                view = new y92(context, stbVar);
                break;
            case 10:
                view = new eb3(context, stbVar);
                break;
            case 11:
                j38 j38Var = new j38(context, stbVar);
                j38Var.c.setVisibility(8);
                view = j38Var;
                break;
            case 12:
                view = new fu3(context, stbVar);
                break;
            case 13:
                View qkbVar = new qkb(context, stbVar);
                uub.h(wtb.h5, stbVar, qkbVar);
                view = qkbVar;
                break;
            case 14:
                view = new oo0(context, stbVar);
                break;
            case 15:
                kmb kmbVar = new kmb(context, stbVar);
                kmbVar.setHeight(50);
                view = kmbVar;
                break;
            case 16:
                view = new b64(context, stbVar);
                break;
            case 17:
                view = new u0b(context, stbVar);
                break;
            case 18:
                p4b p4bVar = new p4b(context);
                String M0 = qf6.M0(2131747550, null);
                boolean z = p4bVar.c == -1;
                p4bVar.c = -1;
                vn vnVar = p4bVar.a;
                vnVar.c(M0, z, true);
                int i3 = wtb.o6;
                wtb.u0(i3);
                uub.U(vnVar, i3, null);
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                ImageView imageView = p4bVar.b;
                uub.s(imageView, i3, null, mode);
                if (z) {
                    imageView.animate().rotation(0.0f).setDuration(340L).setInterpolator(k63.h);
                } else {
                    imageView.setRotation(0.0f);
                }
                p4bVar.d = false;
                p4bVar.setWillNotDraw(true);
                view = p4bVar;
                break;
            default:
                view = new gj5(context, stbVar);
                break;
        }
        return x07.h(view, view, -1, -2);
    }
}
