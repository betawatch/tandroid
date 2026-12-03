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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class hn0 extends la {
    public final stb d;
    public mc9 f;
    public po0 h;
    public po0 n;
    public fj5 r;
    public po0 s;
    public TLRPC.Chat w;
    public ArrayList e = new ArrayList();
    public final HashMap x = new HashMap();

    public hn0(stb stbVar) {
        this.d = stbVar;
        jg2 jg2Var = new jg2(this, (byte) 5);
        pj7 a0 = pj7.a0(ygc.t0);
        a0.a.c(new w30(a0, jg2Var, (byte) 8));
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        int i = pd9Var.f;
        return i == 2 || i == 11 || i == 8 || i == 10 || i == 15 || i == 12 || i == 17 || i == 18;
    }

    public final int F(TLRPC.Chat chat) {
        Integer num;
        int i;
        TLRPC.ChatFull N0 = zg7.s1(ygc.t0).N0(chat.id);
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

    @Override // sc9
    public final int b() {
        return this.e.size();
    }

    @Override // sc9
    public final int d(int i) {
        return ((gn0) this.e.get(i)).a;
    }

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        int i2 = pd9Var.f;
        View view = pd9Var.a;
        gn0 gn0Var = (gn0) this.e.get(i);
        if (i2 == 0) {
            fj5 fj5Var = (fj5) view;
            this.r = fj5Var;
            fj5Var.setBoostViaGifsText(this.w);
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
            stb stbVar = mo0Var.a;
            cg0 cg0Var = mo0Var.d;
            ura uraVar = mo0Var.e;
            oc0 oc0Var = mo0Var.b;
            boolean z2 = mo0Var.s == b;
            mo0Var.s = b;
            if (b == 0) {
                cg0Var.k(pf6.M0(2131753526, null));
                mo0Var.setSubtitle(pf6.M0(2131753152, null));
                vub.W(uraVar, xtb.r5, stbVar);
                oc0Var.f(16);
                oc0Var.h(-15292942, -15630089);
                mo0Var.setDivider(true);
                vub.Z(mo0Var, mo0Var.getContext(), R.drawable.greydivider_bottom, xtb.b7);
            } else if (b == 1) {
                cg0Var.k(pf6.M0(2131753578, null));
                if (i3 == 1 && user != null) {
                    mo0Var.setSubtitle(mo0Var.e(z00.f(uraVar, mhc.r(user), false, null, 0)));
                } else if (i3 > 0) {
                    mo0Var.setSubtitle(mo0Var.e(pf6.G(i3, "Recipient", new Object[0])));
                } else {
                    mo0Var.setSubtitle(mo0Var.e(pf6.M0(2131753270, null)));
                }
                vub.W(uraVar, xtb.n5, stbVar);
                oc0Var.f(6);
                oc0Var.h(-3905294, -6923014);
                mo0Var.setDivider(false);
                vub.Z(mo0Var, mo0Var.getContext(), R.drawable.greydivider_top, xtb.b7);
            } else if (b == 2) {
                cg0Var.k(pf6.M0(2131753317, null));
                if (i3 == 1 && user != null) {
                    mo0Var.setSubtitle(mo0Var.e(z00.f(uraVar, mhc.r(user), false, null, 0)));
                } else if (i3 > 0) {
                    mo0Var.setSubtitle(mo0Var.e(pf6.G(i3, "Recipient", new Object[0])));
                } else {
                    mo0Var.setSubtitle(mo0Var.e(pf6.M0(2131753152, null)));
                }
                vub.W(uraVar, xtb.n5, stbVar);
                oc0Var.f(25);
                oc0Var.h(-3905294, -6923014);
                mo0Var.setDivider(true);
                vub.Z(mo0Var, mo0Var.getContext(), R.drawable.greydivider_bottom, xtb.b7);
            } else if (b == 3) {
                cg0Var.k(qqb.b(pf6.M0(2131753242, null)));
                mo0Var.setSubtitle(pf6.M0(2131753152, null));
                vub.W(uraVar, xtb.r5, stbVar);
                oc0Var.f(26);
                oc0Var.h(-146917, -625593);
                mo0Var.setDivider(false);
                vub.Z(mo0Var, mo0Var.getContext(), R.drawable.greydivider_top, xtb.b7);
            }
            mo0Var.f.a(z, z2);
            af0Var.setImageDrawable(oc0Var);
            af0Var.setRoundRadius(ol.M(20.0f));
            return;
        }
        if (i2 == 5) {
            wsa wsaVar = (wsa) view;
            List list = gn0Var.k;
            int i4 = gn0Var.i;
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
            ((gj5) view).setText(gn0Var.c);
            return;
        }
        if (i2 == 7) {
            frb frbVar = (frb) view;
            frbVar.setText(gn0Var.c);
            frbVar.setBackground(gn0Var.g);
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
                    TLRPC.Chat M0 = zg7.s1(ygc.t0).M0(Long.valueOf(inputPeer.chat_id));
                    x92Var.f(M0, gn0Var.i, gn0Var.g, F(M0));
                } else if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                    TLRPC.Chat M02 = zg7.s1(ygc.t0).M0(Long.valueOf(inputPeer.channel_id));
                    x92Var.f(M02, gn0Var.i, gn0Var.g, F(M02));
                }
                x92Var.setChatDeleteListener(this.n);
                break;
            case 10:
                ((db3) view).setDate(gn0Var.h);
                break;
            case 11:
                j38 j38Var = (j38) view;
                byte b2 = gn0Var.l;
                boolean z3 = gn0Var.b;
                boolean z4 = gn0Var.g;
                List list2 = (List) gn0Var.f;
                TLRPC.Chat chat2 = this.w;
                cg0 cg0Var2 = j38Var.d;
                j38Var.s = b2;
                boolean V = ne2.V(chat2);
                if (b2 == 0) {
                    cg0Var2.k(pf6.a0(null, null, V ? 2131753583 : 2131753584, new Object[0]));
                } else if (b2 == 1) {
                    cg0Var2.k(pf6.a0(null, null, V ? 2131753321 : 2131753322, new Object[0]));
                }
                j38Var.f.a(z3, false);
                j38Var.setDivider(z4);
                vub.W(j38Var.e, xtb.n5, j38Var.a);
                if (list2.size() == 0) {
                    j38Var.setSubtitle(j38Var.e(pf6.M0(2131753507, null)));
                    break;
                } else if (list2.size() <= 3) {
                    if (list2.size() == 1) {
                        j38Var.setSubtitle(j38Var.e(pf6.a0("BoostingFromAllCountries1", null, 2131753506, ((TLRPC.TL_help_country) list2.get(0)).default_name)));
                        break;
                    } else if (list2.size() == 2) {
                        j38Var.setSubtitle(j38Var.e(pf6.a0("BoostingFromAllCountries2", null, 2131753505, ((TLRPC.TL_help_country) list2.get(0)).default_name, ((TLRPC.TL_help_country) list2.get(1)).default_name)));
                        break;
                    } else {
                        j38Var.setSubtitle(j38Var.e(pf6.a0("BoostingFromAllCountries3", null, 2131753504, ((TLRPC.TL_help_country) list2.get(0)).default_name, ((TLRPC.TL_help_country) list2.get(1)).default_name, ((TLRPC.TL_help_country) list2.get(2)).default_name)));
                        break;
                    }
                } else {
                    j38Var.setSubtitle(j38Var.e(pf6.G(list2.size(), "BoostingFromCountriesCount", new Object[0])));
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
                    cg0Var3.k(pf6.G(1, "Years", new Object[0]));
                } else {
                    cg0Var3.k(pf6.G(i6, "Months", new Object[0]));
                }
                StringBuilder sb = new StringBuilder();
                sb.append(aj0.h().e(i7 > 0 ? j / i7 : j, charSequence.toString()));
                sb.append(" x ");
                sb.append(i7);
                eu3Var.setSubtitle(sb.toString());
                ura uraVar2 = eu3Var.s;
                aj0 h = aj0.h();
                if (i7 <= 0) {
                    j = 0;
                }
                uraVar2.l(h.e(j, charSequence.toString()), false);
                eu3Var.setDivider(z5);
                eu3Var.f.a(z6, false);
                break;
            case 13:
                qkb qkbVar = (qkb) view;
                qkbVar.setText(gn0Var.c);
                int i8 = gn0Var.i;
                un unVar = qkbVar.r;
                String G = i8 > 0 ? pf6.G(i8, "BoostingBoostsCountTitle", Integer.valueOf(i8)) : "";
                unVar.a();
                unVar.c(G, true, true);
                break;
            case 14:
                ((no0) view).setGiveaway((TL_stories.PrepaidGiveaway) gn0Var.f);
                break;
            case 15:
                kmb kmbVar = (kmb) view;
                CharSequence charSequence2 = gn0Var.c;
                boolean z7 = gn0Var.b;
                boolean z8 = gn0Var.g;
                kmbVar.L = gn0Var.l;
                kmbVar.f(charSequence2, z7, z8);
                break;
            case 16:
                a64 a64Var = (a64) view;
                a64Var.setCount(gn0Var.i);
                a64Var.setAfterTextChangedListener(this.s);
                break;
            case 17:
                u0b u0bVar = (u0b) view;
                TLObject tLObject2 = gn0Var.m;
                TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption = tLObject2 != null ? (TL_stars.TL_starsGiveawayOption) tLObject2 : null;
                int i9 = gn0Var.i;
                long j2 = gn0Var.h;
                boolean z9 = gn0Var.b;
                TextView textView = u0bVar.f;
                un unVar2 = u0bVar.e;
                boolean z10 = u0bVar.r == tL_starsGiveawayOption;
                u0bVar.a.a(z9, z10);
                u0bVar.r = tL_starsGiveawayOption;
                if (z10) {
                    unVar2.a();
                }
                un unVar3 = u0bVar.d;
                if (tL_starsGiveawayOption == null) {
                    unVar3.c(u0bVar.h, false, true);
                    unVar2.c(u0bVar.n, z10, true);
                    textView.setText("");
                } else {
                    unVar3.c(pf6.H(' ', "GiveawayStars", (int) tL_starsGiveawayOption.stars), false, true);
                    unVar2.c(pf6.H(',', "BoostingStarOptionPerUser", (int) j2), z10, true);
                    textView.setText(aj0.h().e(tL_starsGiveawayOption.amount, tL_starsGiveawayOption.currency));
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
                view = new mo0(context, stbVar);
                break;
            case 3:
                view = new View(context);
                break;
            case 4:
                int i2 = xtb.a7;
                View fiaVar = new fia(context, xtb.v0(i2, stbVar), 0);
                vub.h(i2, stbVar, fiaVar);
                view = fiaVar;
                break;
            case 5:
                view = new wsa(context, stbVar);
                break;
            case 6:
                View gj5Var = new gj5(context, xtb.L6, 21, 15, 3, false, false, this.d);
                vub.h(xtb.h5, stbVar, gj5Var);
                view = gj5Var;
                break;
            case 7:
                view = new frb(context, stbVar);
                break;
            case 8:
                view = new oa(context, stbVar);
                break;
            case 9:
                view = new x92(context, stbVar);
                break;
            case 10:
                view = new db3(context, stbVar);
                break;
            case 11:
                j38 j38Var = new j38(context, stbVar);
                j38Var.c.setVisibility(8);
                view = j38Var;
                break;
            case 12:
                view = new eu3(context, stbVar);
                break;
            case 13:
                View qkbVar = new qkb(context, stbVar);
                vub.h(xtb.h5, stbVar, qkbVar);
                view = qkbVar;
                break;
            case 14:
                view = new no0(context, stbVar);
                break;
            case 15:
                kmb kmbVar = new kmb(context, stbVar);
                kmbVar.setHeight(50);
                view = kmbVar;
                break;
            case 16:
                view = new a64(context, stbVar);
                break;
            case 17:
                view = new u0b(context, stbVar);
                break;
            case 18:
                p4b p4bVar = new p4b(context);
                String M0 = pf6.M0(2131747550, null);
                boolean z = p4bVar.c == -1;
                p4bVar.c = -1;
                un unVar = p4bVar.a;
                unVar.c(M0, z, true);
                int i3 = xtb.o6;
                xtb.u0(i3);
                vub.U(unVar, i3, null);
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                ImageView imageView = p4bVar.b;
                vub.s(imageView, i3, null, mode);
                if (z) {
                    imageView.animate().rotation(0.0f).setDuration(340L).setInterpolator(j63.h);
                } else {
                    imageView.setRotation(0.0f);
                }
                p4bVar.d = false;
                p4bVar.setWillNotDraw(true);
                view = p4bVar;
                break;
            default:
                view = new fj5(context, stbVar);
                break;
        }
        return ny6.h(view, view, -1, -2);
    }
}
