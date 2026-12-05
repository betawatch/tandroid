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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class in0 extends la {
    public final hvb d;
    public td9 f;
    public qo0 h;
    public qo0 n;
    public oj5 r;
    public qo0 s;
    public TLRPC.Chat w;
    public ArrayList e = new ArrayList();
    public final HashMap x = new HashMap();

    public in0(hvb hvbVar) {
        this.d = hvbVar;
        jg2 jg2Var = new jg2(this, (byte) 5);
        ak7 a0 = ak7.a0(nic.t0);
        a0.a.b(new x30(a0, jg2Var, (byte) 8));
    }

    @Override // sd9
    public final boolean D(ue9 ue9Var) {
        int i = ue9Var.f;
        return i == 2 || i == 11 || i == 8 || i == 10 || i == 15 || i == 12 || i == 17 || i == 18;
    }

    public final int F(TLRPC.Chat chat) {
        Integer num;
        int i;
        TLRPC.ChatFull N0 = kh7.s1(nic.t0).N0(chat.id);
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

    @Override // yd9
    public final int b() {
        return this.e.size();
    }

    @Override // yd9
    public final int d(int i) {
        return ((hn0) this.e.get(i)).a;
    }

    @Override // yd9
    public final void t(ue9 ue9Var, int i) {
        int i2 = ue9Var.f;
        View view = ue9Var.a;
        hn0 hn0Var = (hn0) this.e.get(i);
        if (i2 == 0) {
            oj5 oj5Var = (oj5) view;
            this.r = oj5Var;
            oj5Var.setBoostViaGifsText(this.w);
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
            hvb hvbVar = no0Var.a;
            dg0 dg0Var = no0Var.d;
            gta gtaVar = no0Var.e;
            pc0 pc0Var = no0Var.b;
            boolean z2 = no0Var.s == b;
            no0Var.s = b;
            if (b == 0) {
                dg0Var.k(ag6.M0(2131753526, null));
                no0Var.setSubtitle(ag6.M0(2131753152, null));
                jwb.W(gtaVar, lvb.r5, hvbVar);
                pc0Var.f(16);
                pc0Var.h(-15292942, -15630089);
                no0Var.setDivider(true);
                jwb.Z(no0Var, no0Var.getContext(), R.drawable.greydivider_bottom, lvb.b7);
            } else if (b == 1) {
                dg0Var.k(ag6.M0(2131753578, null));
                if (i3 == 1 && user != null) {
                    no0Var.setSubtitle(no0Var.e(a10.f(gtaVar, bjc.r(user), false, null, 0)));
                } else if (i3 > 0) {
                    no0Var.setSubtitle(no0Var.e(ag6.G(i3, "Recipient", new Object[0])));
                } else {
                    no0Var.setSubtitle(no0Var.e(ag6.M0(2131753270, null)));
                }
                jwb.W(gtaVar, lvb.n5, hvbVar);
                pc0Var.f(6);
                pc0Var.h(-3905294, -6923014);
                no0Var.setDivider(false);
                jwb.Z(no0Var, no0Var.getContext(), R.drawable.greydivider_top, lvb.b7);
            } else if (b == 2) {
                dg0Var.k(ag6.M0(2131753317, null));
                if (i3 == 1 && user != null) {
                    no0Var.setSubtitle(no0Var.e(a10.f(gtaVar, bjc.r(user), false, null, 0)));
                } else if (i3 > 0) {
                    no0Var.setSubtitle(no0Var.e(ag6.G(i3, "Recipient", new Object[0])));
                } else {
                    no0Var.setSubtitle(no0Var.e(ag6.M0(2131753152, null)));
                }
                jwb.W(gtaVar, lvb.n5, hvbVar);
                pc0Var.f(25);
                pc0Var.h(-3905294, -6923014);
                no0Var.setDivider(true);
                jwb.Z(no0Var, no0Var.getContext(), R.drawable.greydivider_bottom, lvb.b7);
            } else if (b == 3) {
                dg0Var.k(dsb.b(ag6.M0(2131753242, null)));
                no0Var.setSubtitle(ag6.M0(2131753152, null));
                jwb.W(gtaVar, lvb.r5, hvbVar);
                pc0Var.f(26);
                pc0Var.h(-146917, -625593);
                no0Var.setDivider(false);
                jwb.Z(no0Var, no0Var.getContext(), R.drawable.greydivider_top, lvb.b7);
            }
            no0Var.f.a(z, z2);
            bf0Var.setImageDrawable(pc0Var);
            bf0Var.setRoundRadius(pl.M(20.0f));
            return;
        }
        if (i2 == 5) {
            iua iuaVar = (iua) view;
            List list = hn0Var.k;
            int i4 = hn0Var.i;
            iuaVar.getClass();
            String[] strArr = new String[list.size()];
            for (int i5 = 0; i5 < list.size(); i5++) {
                strArr[i5] = String.valueOf((Integer) list.get(i5));
            }
            iuaVar.a.b(i4, null, strArr);
            iuaVar.setCallBack(this.h);
            return;
        }
        if (i2 == 6) {
            ((pj5) view).setText(hn0Var.c);
            return;
        }
        if (i2 == 7) {
            ssb ssbVar = (ssb) view;
            ssbVar.setText(hn0Var.c);
            ssbVar.setBackground(hn0Var.g);
            return;
        }
        switch (i2) {
            case 9:
                x92 x92Var = (x92) view;
                TLRPC.InputPeer inputPeer = hn0Var.d;
                if (inputPeer == null) {
                    TLRPC.Chat chat = hn0Var.e;
                    x92Var.f(chat, hn0Var.i, hn0Var.g, F(chat));
                } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                    TLRPC.Chat M0 = kh7.s1(nic.t0).M0(Long.valueOf(inputPeer.chat_id));
                    x92Var.f(M0, hn0Var.i, hn0Var.g, F(M0));
                } else if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                    TLRPC.Chat M02 = kh7.s1(nic.t0).M0(Long.valueOf(inputPeer.channel_id));
                    x92Var.f(M02, hn0Var.i, hn0Var.g, F(M02));
                }
                x92Var.setChatDeleteListener(this.n);
                break;
            case 10:
                ((db3) view).setDate(hn0Var.h);
                break;
            case 11:
                r48 r48Var = (r48) view;
                byte b2 = hn0Var.l;
                boolean z3 = hn0Var.b;
                boolean z4 = hn0Var.g;
                List list2 = (List) hn0Var.f;
                TLRPC.Chat chat2 = this.w;
                dg0 dg0Var2 = r48Var.d;
                r48Var.s = b2;
                boolean V = ne2.V(chat2);
                if (b2 == 0) {
                    dg0Var2.k(ag6.a0(null, null, V ? 2131753583 : 2131753584, new Object[0]));
                } else if (b2 == 1) {
                    dg0Var2.k(ag6.a0(null, null, V ? 2131753321 : 2131753322, new Object[0]));
                }
                r48Var.f.a(z3, false);
                r48Var.setDivider(z4);
                jwb.W(r48Var.e, lvb.n5, r48Var.a);
                if (list2.size() == 0) {
                    r48Var.setSubtitle(r48Var.e(ag6.M0(2131753507, null)));
                    break;
                } else if (list2.size() <= 3) {
                    if (list2.size() == 1) {
                        r48Var.setSubtitle(r48Var.e(ag6.a0("BoostingFromAllCountries1", null, 2131753506, ((TLRPC.TL_help_country) list2.get(0)).default_name)));
                        break;
                    } else if (list2.size() == 2) {
                        r48Var.setSubtitle(r48Var.e(ag6.a0("BoostingFromAllCountries2", null, 2131753505, ((TLRPC.TL_help_country) list2.get(0)).default_name, ((TLRPC.TL_help_country) list2.get(1)).default_name)));
                        break;
                    } else {
                        r48Var.setSubtitle(r48Var.e(ag6.a0("BoostingFromAllCountries3", null, 2131753504, ((TLRPC.TL_help_country) list2.get(0)).default_name, ((TLRPC.TL_help_country) list2.get(1)).default_name, ((TLRPC.TL_help_country) list2.get(2)).default_name)));
                        break;
                    }
                } else {
                    r48Var.setSubtitle(r48Var.e(ag6.G(list2.size(), "BoostingFromCountriesCount", new Object[0])));
                    break;
                }
            case 12:
                gu3 gu3Var = (gu3) view;
                TLObject tLObject = hn0Var.m;
                int i6 = hn0Var.i;
                int i7 = hn0Var.j;
                long j = hn0Var.h;
                CharSequence charSequence = hn0Var.c;
                boolean z5 = hn0Var.g;
                boolean z6 = hn0Var.b;
                gu3Var.w = tLObject;
                dg0 dg0Var3 = gu3Var.d;
                if (i6 >= 12) {
                    dg0Var3.k(ag6.G(1, "Years", new Object[0]));
                } else {
                    dg0Var3.k(ag6.G(i6, "Months", new Object[0]));
                }
                StringBuilder sb = new StringBuilder();
                sb.append(bj0.h().e(i7 > 0 ? j / i7 : j, charSequence.toString()));
                sb.append(" x ");
                sb.append(i7);
                gu3Var.setSubtitle(sb.toString());
                gta gtaVar2 = gu3Var.s;
                bj0 h = bj0.h();
                if (i7 <= 0) {
                    j = 0;
                }
                gtaVar2.l(h.e(j, charSequence.toString()), false);
                gu3Var.setDivider(z5);
                gu3Var.f.a(z6, false);
                break;
            case 13:
                dmb dmbVar = (dmb) view;
                dmbVar.setText(hn0Var.c);
                int i8 = hn0Var.i;
                vn vnVar = dmbVar.r;
                String G = i8 > 0 ? ag6.G(i8, "BoostingBoostsCountTitle", Integer.valueOf(i8)) : "";
                vnVar.a();
                vnVar.c(G, true, true);
                break;
            case 14:
                ((oo0) view).setGiveaway((TL_stories.PrepaidGiveaway) hn0Var.f);
                break;
            case 15:
                xnb xnbVar = (xnb) view;
                CharSequence charSequence2 = hn0Var.c;
                boolean z7 = hn0Var.b;
                boolean z8 = hn0Var.g;
                xnbVar.L = hn0Var.l;
                xnbVar.f(charSequence2, z7, z8);
                break;
            case 16:
                b64 b64Var = (b64) view;
                b64Var.setCount(hn0Var.i);
                b64Var.setAfterTextChangedListener(this.s);
                break;
            case 17:
                h2b h2bVar = (h2b) view;
                TLObject tLObject2 = hn0Var.m;
                TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption = tLObject2 != null ? (TL_stars.TL_starsGiveawayOption) tLObject2 : null;
                int i9 = hn0Var.i;
                long j2 = hn0Var.h;
                boolean z9 = hn0Var.b;
                TextView textView = h2bVar.f;
                vn vnVar2 = h2bVar.e;
                boolean z10 = h2bVar.r == tL_starsGiveawayOption;
                h2bVar.a.a(z9, z10);
                h2bVar.r = tL_starsGiveawayOption;
                if (z10) {
                    vnVar2.a();
                }
                vn vnVar3 = h2bVar.d;
                if (tL_starsGiveawayOption == null) {
                    vnVar3.c(h2bVar.h, false, true);
                    vnVar2.c(h2bVar.n, z10, true);
                    textView.setText("");
                } else {
                    vnVar3.c(ag6.H(' ', "GiveawayStars", (int) tL_starsGiveawayOption.stars), false, true);
                    vnVar2.c(ag6.H(',', "BoostingStarOptionPerUser", (int) j2), z10, true);
                    textView.setText(bj0.h().e(tL_starsGiveawayOption.amount, tL_starsGiveawayOption.currency));
                }
                int i10 = i9 + 1;
                h2bVar.s = i10;
                if (!z10) {
                    h2bVar.w.e(true, i10);
                }
                h2bVar.invalidate();
                break;
        }
    }

    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = viewGroup.getContext();
        hvb hvbVar = this.d;
        switch (i) {
            case 2:
                view = new no0(context, hvbVar);
                break;
            case 3:
                view = new View(context);
                break;
            case 4:
                int i2 = lvb.a7;
                View mjaVar = new mja(context, lvb.v0(i2, hvbVar), 0);
                jwb.h(i2, hvbVar, mjaVar);
                view = mjaVar;
                break;
            case 5:
                view = new iua(context, hvbVar);
                break;
            case 6:
                View pj5Var = new pj5(context, lvb.L6, 21, 15, 3, false, false, this.d);
                jwb.h(lvb.h5, hvbVar, pj5Var);
                view = pj5Var;
                break;
            case 7:
                view = new ssb(context, hvbVar);
                break;
            case 8:
                view = new oa(context, hvbVar);
                break;
            case 9:
                view = new x92(context, hvbVar);
                break;
            case 10:
                view = new db3(context, hvbVar);
                break;
            case 11:
                r48 r48Var = new r48(context, hvbVar);
                r48Var.c.setVisibility(8);
                view = r48Var;
                break;
            case 12:
                view = new gu3(context, hvbVar);
                break;
            case 13:
                View dmbVar = new dmb(context, hvbVar);
                jwb.h(lvb.h5, hvbVar, dmbVar);
                view = dmbVar;
                break;
            case 14:
                view = new oo0(context, hvbVar);
                break;
            case 15:
                xnb xnbVar = new xnb(context, hvbVar);
                xnbVar.setHeight(50);
                view = xnbVar;
                break;
            case 16:
                view = new b64(context, hvbVar);
                break;
            case 17:
                view = new h2b(context, hvbVar);
                break;
            case 18:
                b6b b6bVar = new b6b(context);
                String M0 = ag6.M0(2131747510, null);
                boolean z = b6bVar.c == -1;
                b6bVar.c = -1;
                vn vnVar = b6bVar.a;
                vnVar.c(M0, z, true);
                int i3 = lvb.o6;
                lvb.u0(i3);
                jwb.U(vnVar, i3, null);
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                ImageView imageView = b6bVar.b;
                jwb.s(imageView, i3, null, mode);
                if (z) {
                    imageView.animate().rotation(0.0f).setDuration(340L).setInterpolator(j63.h);
                } else {
                    imageView.setRotation(0.0f);
                }
                b6bVar.d = false;
                b6bVar.setWillNotDraw(true);
                view = b6bVar;
                break;
            default:
                view = new oj5(context, hvbVar);
                break;
        }
        return wx6.h(view, view, -1, -2);
    }
}
