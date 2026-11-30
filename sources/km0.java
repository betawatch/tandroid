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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class km0 extends la {
    public final trb d;
    public ra9 f;
    public sn0 h;
    public sn0 n;
    public nh5 r;
    public sn0 s;
    public TLRPC.Chat w;
    public ArrayList e = new ArrayList();
    public final HashMap x = new HashMap();

    public km0(trb trbVar) {
        this.d = trbVar;
        df2 df2Var = new df2(this, (byte) 5);
        uh7 a0 = uh7.a0(wec.t0);
        a0.a.c(new z20(a0, df2Var, (byte) 8));
    }

    @Override // qa9
    public final boolean D(ub9 ub9Var) {
        int i = ub9Var.f;
        return i == 2 || i == 11 || i == 8 || i == 10 || i == 15 || i == 12 || i == 17 || i == 18;
    }

    public final int F(TLRPC.Chat chat) {
        Integer num;
        int i;
        TLRPC.ChatFull N0 = ef7.s1(wec.t0).N0(chat.id);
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

    @Override // xa9
    public final int b() {
        return this.e.size();
    }

    @Override // xa9
    public final int d(int i) {
        return ((jm0) this.e.get(i)).a;
    }

    @Override // xa9
    public final void t(ub9 ub9Var, int i) {
        int i2 = ub9Var.f;
        View view = ub9Var.a;
        jm0 jm0Var = (jm0) this.e.get(i);
        if (i2 == 0) {
            nh5 nh5Var = (nh5) view;
            this.r = nh5Var;
            nh5Var.setBoostViaGifsText(this.w);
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
            trb trbVar = pn0Var.a;
            ff0 ff0Var = pn0Var.d;
            xpa xpaVar = pn0Var.e;
            rb0 rb0Var = pn0Var.b;
            boolean z2 = pn0Var.s == b;
            pn0Var.s = b;
            if (b == 0) {
                ff0Var.k(xd6.M0(2131753526, null));
                pn0Var.setSubtitle(xd6.M0(2131753152, null));
                vsb.W(xpaVar, xrb.r5, trbVar);
                rb0Var.f(16);
                rb0Var.h(-15292942, -15630089);
                pn0Var.setDivider(true);
                vsb.Z(pn0Var, pn0Var.getContext(), R.drawable.greydivider_bottom, xrb.b7);
            } else if (b == 1) {
                ff0Var.k(xd6.M0(2131753578, null));
                if (i3 == 1 && user != null) {
                    pn0Var.setSubtitle(pn0Var.e(b00.f(xpaVar, jfc.r(user), false, null, 0)));
                } else if (i3 > 0) {
                    pn0Var.setSubtitle(pn0Var.e(xd6.G(i3, "Recipient", new Object[0])));
                } else {
                    pn0Var.setSubtitle(pn0Var.e(xd6.M0(2131753270, null)));
                }
                vsb.W(xpaVar, xrb.n5, trbVar);
                rb0Var.f(6);
                rb0Var.h(-3905294, -6923014);
                pn0Var.setDivider(false);
                vsb.Z(pn0Var, pn0Var.getContext(), R.drawable.greydivider_top, xrb.b7);
            } else if (b == 2) {
                ff0Var.k(xd6.M0(2131753317, null));
                if (i3 == 1 && user != null) {
                    pn0Var.setSubtitle(pn0Var.e(b00.f(xpaVar, jfc.r(user), false, null, 0)));
                } else if (i3 > 0) {
                    pn0Var.setSubtitle(pn0Var.e(xd6.G(i3, "Recipient", new Object[0])));
                } else {
                    pn0Var.setSubtitle(pn0Var.e(xd6.M0(2131753152, null)));
                }
                vsb.W(xpaVar, xrb.n5, trbVar);
                rb0Var.f(25);
                rb0Var.h(-3905294, -6923014);
                pn0Var.setDivider(true);
                vsb.Z(pn0Var, pn0Var.getContext(), R.drawable.greydivider_bottom, xrb.b7);
            } else if (b == 3) {
                ff0Var.k(pob.b(xd6.M0(2131753242, null)));
                pn0Var.setSubtitle(xd6.M0(2131753152, null));
                vsb.W(xpaVar, xrb.r5, trbVar);
                rb0Var.f(26);
                rb0Var.h(-146917, -625593);
                pn0Var.setDivider(false);
                vsb.Z(pn0Var, pn0Var.getContext(), R.drawable.greydivider_top, xrb.b7);
            }
            pn0Var.f.a(z, z2);
            de0Var.setImageDrawable(rb0Var);
            de0Var.setRoundRadius(hl.M(20.0f));
            return;
        }
        if (i2 == 5) {
            yqa yqaVar = (yqa) view;
            List list = jm0Var.k;
            int i4 = jm0Var.i;
            yqaVar.getClass();
            String[] strArr = new String[list.size()];
            for (int i5 = 0; i5 < list.size(); i5++) {
                strArr[i5] = String.valueOf((Integer) list.get(i5));
            }
            yqaVar.a.b(i4, null, strArr);
            yqaVar.setCallBack(this.h);
            return;
        }
        if (i2 == 6) {
            ((oh5) view).setText(jm0Var.c);
            return;
        }
        if (i2 == 7) {
            epb epbVar = (epb) view;
            epbVar.setText(jm0Var.c);
            epbVar.setBackground(jm0Var.g);
            return;
        }
        switch (i2) {
            case 9:
                q82 q82Var = (q82) view;
                TLRPC.InputPeer inputPeer = jm0Var.d;
                if (inputPeer == null) {
                    TLRPC.Chat chat = jm0Var.e;
                    q82Var.f(chat, jm0Var.i, jm0Var.g, F(chat));
                } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                    TLRPC.Chat M0 = ef7.s1(wec.t0).M0(Long.valueOf(inputPeer.chat_id));
                    q82Var.f(M0, jm0Var.i, jm0Var.g, F(M0));
                } else if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                    TLRPC.Chat M02 = ef7.s1(wec.t0).M0(Long.valueOf(inputPeer.channel_id));
                    q82Var.f(M02, jm0Var.i, jm0Var.g, F(M02));
                }
                q82Var.setChatDeleteListener(this.n);
                break;
            case 10:
                ((q93) view).setDate(jm0Var.h);
                break;
            case 11:
                o18 o18Var = (o18) view;
                byte b2 = jm0Var.l;
                boolean z3 = jm0Var.b;
                boolean z4 = jm0Var.g;
                List list2 = (List) jm0Var.f;
                TLRPC.Chat chat2 = this.w;
                ff0 ff0Var2 = o18Var.d;
                o18Var.s = b2;
                boolean V = gd2.V(chat2);
                if (b2 == 0) {
                    ff0Var2.k(xd6.a0(null, null, V ? 2131753583 : 2131753584, new Object[0]));
                } else if (b2 == 1) {
                    ff0Var2.k(xd6.a0(null, null, V ? 2131753321 : 2131753322, new Object[0]));
                }
                o18Var.f.a(z3, false);
                o18Var.setDivider(z4);
                vsb.W(o18Var.e, xrb.n5, o18Var.a);
                if (list2.size() == 0) {
                    o18Var.setSubtitle(o18Var.e(xd6.M0(2131753507, null)));
                    break;
                } else if (list2.size() <= 3) {
                    if (list2.size() == 1) {
                        o18Var.setSubtitle(o18Var.e(xd6.a0("BoostingFromAllCountries1", null, 2131753506, ((TLRPC.TL_help_country) list2.get(0)).default_name)));
                        break;
                    } else if (list2.size() == 2) {
                        o18Var.setSubtitle(o18Var.e(xd6.a0("BoostingFromAllCountries2", null, 2131753505, ((TLRPC.TL_help_country) list2.get(0)).default_name, ((TLRPC.TL_help_country) list2.get(1)).default_name)));
                        break;
                    } else {
                        o18Var.setSubtitle(o18Var.e(xd6.a0("BoostingFromAllCountries3", null, 2131753504, ((TLRPC.TL_help_country) list2.get(0)).default_name, ((TLRPC.TL_help_country) list2.get(1)).default_name, ((TLRPC.TL_help_country) list2.get(2)).default_name)));
                        break;
                    }
                } else {
                    o18Var.setSubtitle(o18Var.e(xd6.G(list2.size(), "BoostingFromCountriesCount", new Object[0])));
                    break;
                }
            case 12:
                qs3 qs3Var = (qs3) view;
                TLObject tLObject = jm0Var.m;
                int i6 = jm0Var.i;
                int i7 = jm0Var.j;
                long j = jm0Var.h;
                CharSequence charSequence = jm0Var.c;
                boolean z5 = jm0Var.g;
                boolean z6 = jm0Var.b;
                qs3Var.w = tLObject;
                ff0 ff0Var3 = qs3Var.d;
                if (i6 >= 12) {
                    ff0Var3.k(xd6.G(1, "Years", new Object[0]));
                } else {
                    ff0Var3.k(xd6.G(i6, "Months", new Object[0]));
                }
                StringBuilder sb = new StringBuilder();
                sb.append(di0.h().e(i7 > 0 ? j / i7 : j, charSequence.toString()));
                sb.append(" x ");
                sb.append(i7);
                qs3Var.setSubtitle(sb.toString());
                xpa xpaVar2 = qs3Var.s;
                di0 h = di0.h();
                if (i7 <= 0) {
                    j = 0;
                }
                xpaVar2.l(h.e(j, charSequence.toString()), false);
                qs3Var.setDivider(z5);
                qs3Var.f.a(z6, false);
                break;
            case 13:
                rib ribVar = (rib) view;
                ribVar.setText(jm0Var.c);
                int i8 = jm0Var.i;
                in inVar = ribVar.r;
                String G = i8 > 0 ? xd6.G(i8, "BoostingBoostsCountTitle", Integer.valueOf(i8)) : "";
                inVar.a();
                inVar.c(G, true, true);
                break;
            case 14:
                ((qn0) view).setGiveaway((TL_stories.PrepaidGiveaway) jm0Var.f);
                break;
            case 15:
                lkb lkbVar = (lkb) view;
                CharSequence charSequence2 = jm0Var.c;
                boolean z7 = jm0Var.b;
                boolean z8 = jm0Var.g;
                lkbVar.L = jm0Var.l;
                lkbVar.f(charSequence2, z7, z8);
                break;
            case 16:
                k44 k44Var = (k44) view;
                k44Var.setCount(jm0Var.i);
                k44Var.setAfterTextChangedListener(this.s);
                break;
            case 17:
                wya wyaVar = (wya) view;
                TLObject tLObject2 = jm0Var.m;
                TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption = tLObject2 != null ? (TL_stars.TL_starsGiveawayOption) tLObject2 : null;
                int i9 = jm0Var.i;
                long j2 = jm0Var.h;
                boolean z9 = jm0Var.b;
                TextView textView = wyaVar.f;
                in inVar2 = wyaVar.e;
                boolean z10 = wyaVar.r == tL_starsGiveawayOption;
                wyaVar.a.a(z9, z10);
                wyaVar.r = tL_starsGiveawayOption;
                if (z10) {
                    inVar2.a();
                }
                in inVar3 = wyaVar.d;
                if (tL_starsGiveawayOption == null) {
                    inVar3.c(wyaVar.h, false, true);
                    inVar2.c(wyaVar.n, z10, true);
                    textView.setText("");
                } else {
                    inVar3.c(xd6.H(' ', "GiveawayStars", (int) tL_starsGiveawayOption.stars), false, true);
                    inVar2.c(xd6.H(',', "BoostingStarOptionPerUser", (int) j2), z10, true);
                    textView.setText(di0.h().e(tL_starsGiveawayOption.amount, tL_starsGiveawayOption.currency));
                }
                int i10 = i9 + 1;
                wyaVar.s = i10;
                if (!z10) {
                    wyaVar.w.e(true, i10);
                }
                wyaVar.invalidate();
                break;
        }
    }

    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = viewGroup.getContext();
        trb trbVar = this.d;
        switch (i) {
            case 2:
                view = new pn0(context, trbVar);
                break;
            case 3:
                view = new View(context);
                break;
            case 4:
                int i2 = xrb.a7;
                View kgaVar = new kga(context, xrb.v0(i2, trbVar), 0);
                vsb.h(i2, trbVar, kgaVar);
                view = kgaVar;
                break;
            case 5:
                view = new yqa(context, trbVar);
                break;
            case 6:
                View oh5Var = new oh5(context, xrb.L6, 21, 15, 3, false, false, this.d);
                vsb.h(xrb.h5, trbVar, oh5Var);
                view = oh5Var;
                break;
            case 7:
                view = new epb(context, trbVar);
                break;
            case 8:
                view = new oa(context, trbVar);
                break;
            case 9:
                view = new q82(context, trbVar);
                break;
            case 10:
                view = new q93(context, trbVar);
                break;
            case 11:
                o18 o18Var = new o18(context, trbVar);
                o18Var.c.setVisibility(8);
                view = o18Var;
                break;
            case 12:
                view = new qs3(context, trbVar);
                break;
            case 13:
                View ribVar = new rib(context, trbVar);
                vsb.h(xrb.h5, trbVar, ribVar);
                view = ribVar;
                break;
            case 14:
                view = new qn0(context, trbVar);
                break;
            case 15:
                lkb lkbVar = new lkb(context, trbVar);
                lkbVar.setHeight(50);
                view = lkbVar;
                break;
            case 16:
                view = new k44(context, trbVar);
                break;
            case 17:
                view = new wya(context, trbVar);
                break;
            case 18:
                r2b r2bVar = new r2b(context);
                String M0 = xd6.M0(2131747555, null);
                boolean z = r2bVar.c == -1;
                r2bVar.c = -1;
                in inVar = r2bVar.a;
                inVar.c(M0, z, true);
                int i3 = xrb.o6;
                xrb.u0(i3);
                vsb.U(inVar, i3, null);
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                ImageView imageView = r2bVar.b;
                vsb.s(imageView, i3, null, mode);
                if (z) {
                    imageView.animate().rotation(0.0f).setDuration(340L).setInterpolator(v43.h);
                } else {
                    imageView.setRotation(0.0f);
                }
                r2bVar.d = false;
                r2bVar.setWillNotDraw(true);
                view = r2bVar;
                break;
            default:
                view = new nh5(context, trbVar);
                break;
        }
        return uv6.h(view, view, -1, -2);
    }
}
