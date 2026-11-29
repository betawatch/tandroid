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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class kn0 extends la {
    public final wqb d;
    public u99 f;
    public so0 h;
    public so0 n;
    public eh5 r;
    public so0 s;
    public TLRPC.Chat w;
    public ArrayList e = new ArrayList();
    public final HashMap x = new HashMap();

    public kn0(wqb wqbVar) {
        this.d = wqbVar;
        zf2 zf2Var = new zf2(this, (byte) 5);
        nh7 a0 = nh7.a0(aec.t0);
        a0.a.c(new x30(a0, zf2Var, (byte) 9));
    }

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        int i = xa9Var.f;
        return i == 2 || i == 11 || i == 8 || i == 10 || i == 15 || i == 12 || i == 17 || i == 18;
    }

    public final int F(TLRPC.Chat chat) {
        Integer num;
        int i;
        TLRPC.ChatFull O0 = ye7.t1(aec.t0).O0(chat.id);
        if (O0 != null && (i = O0.participants_count) > 0) {
            return i;
        }
        HashMap hashMap = this.x;
        return (hashMap.isEmpty() || (num = (Integer) hashMap.get(Long.valueOf(chat.id))) == null) ? chat.participants_count : num.intValue();
    }

    public final void G() {
        for (int i = 0; i < this.e.size(); i++) {
            if (((jn0) this.e.get(i)).a == 7) {
                g(i);
            }
        }
    }

    @Override // aa9
    public final int b() {
        return this.e.size();
    }

    @Override // aa9
    public final int d(int i) {
        return ((jn0) this.e.get(i)).a;
    }

    @Override // aa9
    public final void t(xa9 xa9Var, int i) {
        int i2 = xa9Var.f;
        View view = xa9Var.a;
        jn0 jn0Var = (jn0) this.e.get(i);
        if (i2 == 0) {
            eh5 eh5Var = (eh5) view;
            this.r = eh5Var;
            eh5Var.setBoostViaGifsText(this.w);
            this.r.setStars(jn0Var.g);
            return;
        }
        if (i2 == 2) {
            po0 po0Var = (po0) view;
            byte b = jn0Var.l;
            int i3 = jn0Var.i;
            TLRPC.User user = (TLRPC.User) jn0Var.f;
            boolean z = jn0Var.b;
            df0 df0Var = po0Var.c;
            wqb wqbVar = po0Var.a;
            fg0 fg0Var = po0Var.d;
            yoa yoaVar = po0Var.e;
            rc0 rc0Var = po0Var.b;
            boolean z2 = po0Var.s == b;
            po0Var.s = b;
            if (b == 0) {
                fg0Var.k(nd6.M0(2131753502, null));
                po0Var.setSubtitle(nd6.M0(2131753128, null));
                asb.W(yoaVar, brb.r5, wqbVar);
                rc0Var.f(16);
                rc0Var.h(-15292942, -15630089);
                po0Var.setDivider(true);
                asb.Z(po0Var, po0Var.getContext(), R.drawable.greydivider_bottom, brb.b7);
            } else if (b == 1) {
                fg0Var.k(nd6.M0(2131753554, null));
                if (i3 == 1 && user != null) {
                    po0Var.setSubtitle(po0Var.e(b10.f(yoaVar, nec.r(user), false, null, 0)));
                } else if (i3 > 0) {
                    po0Var.setSubtitle(po0Var.e(nd6.G(i3, "Recipient", new Object[0])));
                } else {
                    po0Var.setSubtitle(po0Var.e(nd6.M0(2131753246, null)));
                }
                asb.W(yoaVar, brb.n5, wqbVar);
                rc0Var.f(6);
                rc0Var.h(-3905294, -6923014);
                po0Var.setDivider(false);
                asb.Z(po0Var, po0Var.getContext(), R.drawable.greydivider_top, brb.b7);
            } else if (b == 2) {
                fg0Var.k(nd6.M0(2131753293, null));
                if (i3 == 1 && user != null) {
                    po0Var.setSubtitle(po0Var.e(b10.f(yoaVar, nec.r(user), false, null, 0)));
                } else if (i3 > 0) {
                    po0Var.setSubtitle(po0Var.e(nd6.G(i3, "Recipient", new Object[0])));
                } else {
                    po0Var.setSubtitle(po0Var.e(nd6.M0(2131753128, null)));
                }
                asb.W(yoaVar, brb.n5, wqbVar);
                rc0Var.f(25);
                rc0Var.h(-3905294, -6923014);
                po0Var.setDivider(true);
                asb.Z(po0Var, po0Var.getContext(), R.drawable.greydivider_bottom, brb.b7);
            } else if (b == 3) {
                fg0Var.k(tnb.b(nd6.M0(2131753218, null)));
                po0Var.setSubtitle(nd6.M0(2131753128, null));
                asb.W(yoaVar, brb.r5, wqbVar);
                rc0Var.f(26);
                rc0Var.h(-146917, -625593);
                po0Var.setDivider(false);
                asb.Z(po0Var, po0Var.getContext(), R.drawable.greydivider_top, brb.b7);
            }
            po0Var.f.a(z, z2);
            df0Var.setImageDrawable(rc0Var);
            df0Var.setRoundRadius(hm.L(20.0f));
            return;
        }
        if (i2 == 5) {
            zpa zpaVar = (zpa) view;
            List list = jn0Var.k;
            int i4 = jn0Var.i;
            zpaVar.getClass();
            String[] strArr = new String[list.size()];
            for (int i5 = 0; i5 < list.size(); i5++) {
                strArr[i5] = String.valueOf((Integer) list.get(i5));
            }
            zpaVar.a.b(i4, null, strArr);
            zpaVar.setCallBack(this.h);
            return;
        }
        if (i2 == 6) {
            ((fh5) view).setText(jn0Var.c);
            return;
        }
        if (i2 == 7) {
            iob iobVar = (iob) view;
            iobVar.setText(jn0Var.c);
            iobVar.setBackground(jn0Var.g);
            return;
        }
        switch (i2) {
            case 9:
                m92 m92Var = (m92) view;
                TLRPC.InputPeer inputPeer = jn0Var.d;
                if (inputPeer == null) {
                    TLRPC.Chat chat = jn0Var.e;
                    m92Var.f(chat, jn0Var.i, jn0Var.g, F(chat));
                } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                    TLRPC.Chat N0 = ye7.t1(aec.t0).N0(Long.valueOf(inputPeer.chat_id));
                    m92Var.f(N0, jn0Var.i, jn0Var.g, F(N0));
                } else if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                    TLRPC.Chat N02 = ye7.t1(aec.t0).N0(Long.valueOf(inputPeer.channel_id));
                    m92Var.f(N02, jn0Var.i, jn0Var.g, F(N02));
                }
                m92Var.setChatDeleteListener(this.n);
                break;
            case 10:
                ((ma3) view).setDate(jn0Var.h);
                break;
            case 11:
                t08 t08Var = (t08) view;
                byte b2 = jn0Var.l;
                boolean z3 = jn0Var.b;
                boolean z4 = jn0Var.g;
                List list2 = (List) jn0Var.f;
                TLRPC.Chat chat2 = this.w;
                fg0 fg0Var2 = t08Var.d;
                t08Var.s = b2;
                boolean V = de2.V(chat2);
                if (b2 == 0) {
                    fg0Var2.k(nd6.a0(null, null, V ? 2131753559 : 2131753560, new Object[0]));
                } else if (b2 == 1) {
                    fg0Var2.k(nd6.a0(null, null, V ? 2131753297 : 2131753298, new Object[0]));
                }
                t08Var.f.a(z3, false);
                t08Var.setDivider(z4);
                asb.W(t08Var.e, brb.n5, t08Var.a);
                if (list2.size() == 0) {
                    t08Var.setSubtitle(t08Var.e(nd6.M0(2131753483, null)));
                    break;
                } else if (list2.size() <= 3) {
                    if (list2.size() == 1) {
                        t08Var.setSubtitle(t08Var.e(nd6.a0("BoostingFromAllCountries1", null, 2131753482, ((TLRPC.TL_help_country) list2.get(0)).default_name)));
                        break;
                    } else if (list2.size() == 2) {
                        t08Var.setSubtitle(t08Var.e(nd6.a0("BoostingFromAllCountries2", null, 2131753481, ((TLRPC.TL_help_country) list2.get(0)).default_name, ((TLRPC.TL_help_country) list2.get(1)).default_name)));
                        break;
                    } else {
                        t08Var.setSubtitle(t08Var.e(nd6.a0("BoostingFromAllCountries3", null, 2131753480, ((TLRPC.TL_help_country) list2.get(0)).default_name, ((TLRPC.TL_help_country) list2.get(1)).default_name, ((TLRPC.TL_help_country) list2.get(2)).default_name)));
                        break;
                    }
                } else {
                    t08Var.setSubtitle(t08Var.e(nd6.G(list2.size(), "BoostingFromCountriesCount", new Object[0])));
                    break;
                }
            case 12:
                lt3 lt3Var = (lt3) view;
                TLObject tLObject = jn0Var.m;
                int i6 = jn0Var.i;
                int i7 = jn0Var.j;
                long j = jn0Var.h;
                CharSequence charSequence = jn0Var.c;
                boolean z5 = jn0Var.g;
                boolean z6 = jn0Var.b;
                lt3Var.w = tLObject;
                fg0 fg0Var3 = lt3Var.d;
                if (i6 >= 12) {
                    fg0Var3.k(nd6.G(1, "Years", new Object[0]));
                } else {
                    fg0Var3.k(nd6.G(i6, "Months", new Object[0]));
                }
                StringBuilder sb = new StringBuilder();
                sb.append(dj0.h().e(i7 > 0 ? j / i7 : j, charSequence.toString()));
                sb.append(" x ");
                sb.append(i7);
                lt3Var.setSubtitle(sb.toString());
                yoa yoaVar2 = lt3Var.s;
                dj0 h = dj0.h();
                if (i7 <= 0) {
                    j = 0;
                }
                yoaVar2.l(h.e(j, charSequence.toString()), false);
                lt3Var.setDivider(z5);
                lt3Var.f.a(z6, false);
                break;
            case 13:
                uhb uhbVar = (uhb) view;
                uhbVar.setText(jn0Var.c);
                int i8 = jn0Var.i;
                jo joVar = uhbVar.r;
                String G = i8 > 0 ? nd6.G(i8, "BoostingBoostsCountTitle", Integer.valueOf(i8)) : "";
                joVar.a();
                joVar.c(G, true, true);
                break;
            case 14:
                ((qo0) view).setGiveaway((TL_stories.PrepaidGiveaway) jn0Var.f);
                break;
            case 15:
                ojb ojbVar = (ojb) view;
                CharSequence charSequence2 = jn0Var.c;
                boolean z7 = jn0Var.b;
                boolean z8 = jn0Var.g;
                ojbVar.L = jn0Var.l;
                ojbVar.f(charSequence2, z7, z8);
                break;
            case 16:
                d54 d54Var = (d54) view;
                d54Var.setCount(jn0Var.i);
                d54Var.setAfterTextChangedListener(this.s);
                break;
            case 17:
                wxa wxaVar = (wxa) view;
                TLObject tLObject2 = jn0Var.m;
                TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption = tLObject2 != null ? (TL_stars.TL_starsGiveawayOption) tLObject2 : null;
                int i9 = jn0Var.i;
                long j2 = jn0Var.h;
                boolean z9 = jn0Var.b;
                TextView textView = wxaVar.f;
                jo joVar2 = wxaVar.e;
                boolean z10 = wxaVar.r == tL_starsGiveawayOption;
                wxaVar.a.a(z9, z10);
                wxaVar.r = tL_starsGiveawayOption;
                if (z10) {
                    joVar2.a();
                }
                jo joVar3 = wxaVar.d;
                if (tL_starsGiveawayOption == null) {
                    joVar3.c(wxaVar.h, false, true);
                    joVar2.c(wxaVar.n, z10, true);
                    textView.setText("");
                } else {
                    joVar3.c(nd6.H(' ', "GiveawayStars", (int) tL_starsGiveawayOption.stars), false, true);
                    joVar2.c(nd6.H(',', "BoostingStarOptionPerUser", (int) j2), z10, true);
                    textView.setText(dj0.h().e(tL_starsGiveawayOption.amount, tL_starsGiveawayOption.currency));
                }
                int i10 = i9 + 1;
                wxaVar.s = i10;
                if (!z10) {
                    wxaVar.w.e(true, i10);
                }
                wxaVar.invalidate();
                break;
        }
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = viewGroup.getContext();
        wqb wqbVar = this.d;
        switch (i) {
            case 2:
                view = new po0(context, wqbVar);
                break;
            case 3:
                view = new View(context);
                break;
            case 4:
                int i2 = brb.a7;
                View kfaVar = new kfa(context, brb.v0(i2, wqbVar), 0);
                asb.h(i2, wqbVar, kfaVar);
                view = kfaVar;
                break;
            case 5:
                view = new zpa(context, wqbVar);
                break;
            case 6:
                View fh5Var = new fh5(context, brb.L6, 21, 15, 3, false, false, this.d);
                asb.h(brb.h5, wqbVar, fh5Var);
                view = fh5Var;
                break;
            case 7:
                view = new iob(context, wqbVar);
                break;
            case 8:
                view = new oa(context, wqbVar);
                break;
            case 9:
                view = new m92(context, wqbVar);
                break;
            case 10:
                view = new ma3(context, wqbVar);
                break;
            case 11:
                t08 t08Var = new t08(context, wqbVar);
                t08Var.c.setVisibility(8);
                view = t08Var;
                break;
            case 12:
                view = new lt3(context, wqbVar);
                break;
            case 13:
                View uhbVar = new uhb(context, wqbVar);
                asb.h(brb.h5, wqbVar, uhbVar);
                view = uhbVar;
                break;
            case 14:
                view = new qo0(context, wqbVar);
                break;
            case 15:
                ojb ojbVar = new ojb(context, wqbVar);
                ojbVar.setHeight(50);
                view = ojbVar;
                break;
            case 16:
                view = new d54(context, wqbVar);
                break;
            case 17:
                view = new wxa(context, wqbVar);
                break;
            case 18:
                r1b r1bVar = new r1b(context);
                String M0 = nd6.M0(2131747531, null);
                boolean z = r1bVar.c == -1;
                r1bVar.c = -1;
                jo joVar = r1bVar.a;
                joVar.c(M0, z, true);
                int i3 = brb.o6;
                brb.u0(i3);
                asb.U(joVar, i3, null);
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                ImageView imageView = r1bVar.b;
                asb.s(imageView, i3, null, mode);
                if (z) {
                    imageView.animate().rotation(0.0f).setDuration(340L).setInterpolator(r53.h);
                } else {
                    imageView.setRotation(0.0f);
                }
                r1bVar.d = false;
                r1bVar.setWillNotDraw(true);
                view = r1bVar;
                break;
            default:
                view = new eh5(context, wqbVar);
                break;
        }
        return ow6.h(view, view, -1, -2);
    }
}
