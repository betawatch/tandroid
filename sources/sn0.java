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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class sn0 extends oa {
    public final iwb d;
    public hf9 f;
    public ap0 h;
    public ap0 n;
    public yk5 r;
    public ap0 s;
    public TLRPC.Chat w;
    public ArrayList e = new ArrayList();
    public final HashMap x = new HashMap();

    public sn0(iwb iwbVar) {
        this.d = iwbVar;
        sg2 sg2Var = new sg2(this, (byte) 5);
        ml7 a0 = ml7.a0(njc.t0);
        a0.a.b(new f40(a0, sg2Var, (byte) 9));
    }

    @Override // gf9
    public final boolean D(ig9 ig9Var) {
        int i = ig9Var.f;
        return i == 2 || i == 11 || i == 8 || i == 10 || i == 15 || i == 12 || i == 17 || i == 18;
    }

    public final int F(TLRPC.Chat chat) {
        Integer num;
        int i;
        TLRPC.ChatFull N0 = xi7.s1(njc.t0).N0(chat.id);
        if (N0 != null && (i = N0.participants_count) > 0) {
            return i;
        }
        HashMap hashMap = this.x;
        return (hashMap.isEmpty() || (num = (Integer) hashMap.get(Long.valueOf(chat.id))) == null) ? chat.participants_count : num.intValue();
    }

    public final void G() {
        for (int i = 0; i < this.e.size(); i++) {
            if (((rn0) this.e.get(i)).a == 7) {
                g(i);
            }
        }
    }

    @Override // mf9
    public final int b() {
        return this.e.size();
    }

    @Override // mf9
    public final int d(int i) {
        return ((rn0) this.e.get(i)).a;
    }

    @Override // mf9
    public final void t(ig9 ig9Var, int i) {
        int i2 = ig9Var.f;
        View view = ig9Var.a;
        rn0 rn0Var = (rn0) this.e.get(i);
        if (i2 == 0) {
            yk5 yk5Var = (yk5) view;
            this.r = yk5Var;
            yk5Var.setBoostViaGifsText(this.w);
            this.r.setStars(rn0Var.g);
            return;
        }
        if (i2 == 2) {
            xo0 xo0Var = (xo0) view;
            byte b = rn0Var.l;
            int i3 = rn0Var.i;
            TLRPC.User user = (TLRPC.User) rn0Var.f;
            boolean z = rn0Var.b;
            lf0 lf0Var = xo0Var.c;
            iwb iwbVar = xo0Var.a;
            ng0 ng0Var = xo0Var.d;
            qua quaVar = xo0Var.e;
            zc0 zc0Var = xo0Var.b;
            boolean z2 = xo0Var.s == b;
            xo0Var.s = b;
            if (b == 0) {
                ng0Var.k(kh6.M0(2131753527, null));
                xo0Var.setSubtitle(kh6.M0(2131753153, null));
                lxb.W(quaVar, nwb.r5, iwbVar);
                zc0Var.f(16);
                zc0Var.h(-15292942, -15630089);
                xo0Var.setDivider(true);
                lxb.Z(xo0Var, xo0Var.getContext(), R.drawable.greydivider_bottom, nwb.b7);
            } else if (b == 1) {
                ng0Var.k(kh6.M0(2131753579, null));
                if (i3 == 1 && user != null) {
                    xo0Var.setSubtitle(xo0Var.e(k10.f(quaVar, bkc.r(user), false, null, 0)));
                } else if (i3 > 0) {
                    xo0Var.setSubtitle(xo0Var.e(kh6.G(i3, "Recipient", new Object[0])));
                } else {
                    xo0Var.setSubtitle(xo0Var.e(kh6.M0(2131753271, null)));
                }
                lxb.W(quaVar, nwb.n5, iwbVar);
                zc0Var.f(6);
                zc0Var.h(-3905294, -6923014);
                xo0Var.setDivider(false);
                lxb.Z(xo0Var, xo0Var.getContext(), R.drawable.greydivider_top, nwb.b7);
            } else if (b == 2) {
                ng0Var.k(kh6.M0(2131753318, null));
                if (i3 == 1 && user != null) {
                    xo0Var.setSubtitle(xo0Var.e(k10.f(quaVar, bkc.r(user), false, null, 0)));
                } else if (i3 > 0) {
                    xo0Var.setSubtitle(xo0Var.e(kh6.G(i3, "Recipient", new Object[0])));
                } else {
                    xo0Var.setSubtitle(xo0Var.e(kh6.M0(2131753153, null)));
                }
                lxb.W(quaVar, nwb.n5, iwbVar);
                zc0Var.f(25);
                zc0Var.h(-3905294, -6923014);
                xo0Var.setDivider(true);
                lxb.Z(xo0Var, xo0Var.getContext(), R.drawable.greydivider_bottom, nwb.b7);
            } else if (b == 3) {
                ng0Var.k(gtb.b(kh6.M0(2131753243, null)));
                xo0Var.setSubtitle(kh6.M0(2131753153, null));
                lxb.W(quaVar, nwb.r5, iwbVar);
                zc0Var.f(26);
                zc0Var.h(-146917, -625593);
                xo0Var.setDivider(false);
                lxb.Z(xo0Var, xo0Var.getContext(), R.drawable.greydivider_top, nwb.b7);
            }
            xo0Var.f.a(z, z2);
            lf0Var.setImageDrawable(zc0Var);
            lf0Var.setRoundRadius(bm.M(20.0f));
            return;
        }
        if (i2 == 5) {
            ova ovaVar = (ova) view;
            List list = rn0Var.k;
            int i4 = rn0Var.i;
            ovaVar.getClass();
            String[] strArr = new String[list.size()];
            for (int i5 = 0; i5 < list.size(); i5++) {
                strArr[i5] = String.valueOf((Integer) list.get(i5));
            }
            ovaVar.a.b(i4, null, strArr);
            ovaVar.setCallBack(this.h);
            return;
        }
        if (i2 == 6) {
            ((zk5) view).setText(rn0Var.c);
            return;
        }
        if (i2 == 7) {
            vtb vtbVar = (vtb) view;
            vtbVar.setText(rn0Var.c);
            vtbVar.setBackground(rn0Var.g);
            return;
        }
        switch (i2) {
            case 9:
                ga2 ga2Var = (ga2) view;
                TLRPC.InputPeer inputPeer = rn0Var.d;
                if (inputPeer == null) {
                    TLRPC.Chat chat = rn0Var.e;
                    ga2Var.f(chat, rn0Var.i, rn0Var.g, F(chat));
                } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                    TLRPC.Chat M0 = xi7.s1(njc.t0).M0(Long.valueOf(inputPeer.chat_id));
                    ga2Var.f(M0, rn0Var.i, rn0Var.g, F(M0));
                } else if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                    TLRPC.Chat M02 = xi7.s1(njc.t0).M0(Long.valueOf(inputPeer.channel_id));
                    ga2Var.f(M02, rn0Var.i, rn0Var.g, F(M02));
                }
                ga2Var.setChatDeleteListener(this.n);
                break;
            case 10:
                ((nb3) view).setDate(rn0Var.h);
                break;
            case 11:
                f68 f68Var = (f68) view;
                byte b2 = rn0Var.l;
                boolean z3 = rn0Var.b;
                boolean z4 = rn0Var.g;
                List list2 = (List) rn0Var.f;
                TLRPC.Chat chat2 = this.w;
                ng0 ng0Var2 = f68Var.d;
                f68Var.s = b2;
                boolean V = we2.V(chat2);
                if (b2 == 0) {
                    ng0Var2.k(kh6.a0(null, null, V ? 2131753584 : 2131753585, new Object[0]));
                } else if (b2 == 1) {
                    ng0Var2.k(kh6.a0(null, null, V ? 2131753322 : 2131753323, new Object[0]));
                }
                f68Var.f.a(z3, false);
                f68Var.setDivider(z4);
                lxb.W(f68Var.e, nwb.n5, f68Var.a);
                if (list2.size() == 0) {
                    f68Var.setSubtitle(f68Var.e(kh6.M0(2131753508, null)));
                    break;
                } else if (list2.size() <= 3) {
                    if (list2.size() == 1) {
                        f68Var.setSubtitle(f68Var.e(kh6.a0("BoostingFromAllCountries1", null, 2131753507, ((TLRPC.TL_help_country) list2.get(0)).default_name)));
                        break;
                    } else if (list2.size() == 2) {
                        f68Var.setSubtitle(f68Var.e(kh6.a0("BoostingFromAllCountries2", null, 2131753506, ((TLRPC.TL_help_country) list2.get(0)).default_name, ((TLRPC.TL_help_country) list2.get(1)).default_name)));
                        break;
                    } else {
                        f68Var.setSubtitle(f68Var.e(kh6.a0("BoostingFromAllCountries3", null, 2131753505, ((TLRPC.TL_help_country) list2.get(0)).default_name, ((TLRPC.TL_help_country) list2.get(1)).default_name, ((TLRPC.TL_help_country) list2.get(2)).default_name)));
                        break;
                    }
                } else {
                    f68Var.setSubtitle(f68Var.e(kh6.G(list2.size(), "BoostingFromCountriesCount", new Object[0])));
                    break;
                }
            case 12:
                ou3 ou3Var = (ou3) view;
                TLObject tLObject = rn0Var.m;
                int i6 = rn0Var.i;
                int i7 = rn0Var.j;
                long j = rn0Var.h;
                CharSequence charSequence = rn0Var.c;
                boolean z5 = rn0Var.g;
                boolean z6 = rn0Var.b;
                ou3Var.w = tLObject;
                ng0 ng0Var3 = ou3Var.d;
                if (i6 >= 12) {
                    ng0Var3.k(kh6.G(1, "Years", new Object[0]));
                } else {
                    ng0Var3.k(kh6.G(i6, "Months", new Object[0]));
                }
                StringBuilder sb = new StringBuilder();
                sb.append(lj0.h().e(i7 > 0 ? j / i7 : j, charSequence.toString()));
                sb.append(" x ");
                sb.append(i7);
                ou3Var.setSubtitle(sb.toString());
                qua quaVar2 = ou3Var.s;
                lj0 h = lj0.h();
                if (i7 <= 0) {
                    j = 0;
                }
                quaVar2.l(h.e(j, charSequence.toString()), false);
                ou3Var.setDivider(z5);
                ou3Var.f.a(z6, false);
                break;
            case 13:
                hnb hnbVar = (hnb) view;
                hnbVar.setText(rn0Var.c);
                int i8 = rn0Var.i;
                io ioVar = hnbVar.r;
                String G = i8 > 0 ? kh6.G(i8, "BoostingBoostsCountTitle", Integer.valueOf(i8)) : "";
                ioVar.a();
                ioVar.c(G, true, true);
                break;
            case 14:
                ((yo0) view).setGiveaway((TL_stories.PrepaidGiveaway) rn0Var.f);
                break;
            case 15:
                bpb bpbVar = (bpb) view;
                CharSequence charSequence2 = rn0Var.c;
                boolean z7 = rn0Var.b;
                boolean z8 = rn0Var.g;
                bpbVar.L = rn0Var.l;
                bpbVar.f(charSequence2, z7, z8);
                break;
            case 16:
                j64 j64Var = (j64) view;
                j64Var.setCount(rn0Var.i);
                j64Var.setAfterTextChangedListener(this.s);
                break;
            case 17:
                l3b l3bVar = (l3b) view;
                TLObject tLObject2 = rn0Var.m;
                TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption = tLObject2 != null ? (TL_stars.TL_starsGiveawayOption) tLObject2 : null;
                int i9 = rn0Var.i;
                long j2 = rn0Var.h;
                boolean z9 = rn0Var.b;
                TextView textView = l3bVar.f;
                io ioVar2 = l3bVar.e;
                boolean z10 = l3bVar.r == tL_starsGiveawayOption;
                l3bVar.a.a(z9, z10);
                l3bVar.r = tL_starsGiveawayOption;
                if (z10) {
                    ioVar2.a();
                }
                io ioVar3 = l3bVar.d;
                if (tL_starsGiveawayOption == null) {
                    ioVar3.c(l3bVar.h, false, true);
                    ioVar2.c(l3bVar.n, z10, true);
                    textView.setText("");
                } else {
                    ioVar3.c(kh6.H(' ', "GiveawayStars", (int) tL_starsGiveawayOption.stars), false, true);
                    ioVar2.c(kh6.H(',', "BoostingStarOptionPerUser", (int) j2), z10, true);
                    textView.setText(lj0.h().e(tL_starsGiveawayOption.amount, tL_starsGiveawayOption.currency));
                }
                int i10 = i9 + 1;
                l3bVar.s = i10;
                if (!z10) {
                    l3bVar.w.e(true, i10);
                }
                l3bVar.invalidate();
                break;
        }
    }

    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = viewGroup.getContext();
        iwb iwbVar = this.d;
        switch (i) {
            case 2:
                view = new xo0(context, iwbVar);
                break;
            case 3:
                view = new View(context);
                break;
            case 4:
                int i2 = nwb.a7;
                View skaVar = new ska(context, nwb.w0(i2, iwbVar), 0);
                lxb.h(i2, iwbVar, skaVar);
                view = skaVar;
                break;
            case 5:
                view = new ova(context, iwbVar);
                break;
            case 6:
                View zk5Var = new zk5(context, nwb.L6, 21, 15, 3, false, false, this.d);
                lxb.h(nwb.h5, iwbVar, zk5Var);
                view = zk5Var;
                break;
            case 7:
                view = new vtb(context, iwbVar);
                break;
            case 8:
                view = new ra(context, iwbVar);
                break;
            case 9:
                view = new ga2(context, iwbVar);
                break;
            case 10:
                view = new nb3(context, iwbVar);
                break;
            case 11:
                f68 f68Var = new f68(context, iwbVar);
                f68Var.c.setVisibility(8);
                view = f68Var;
                break;
            case 12:
                view = new ou3(context, iwbVar);
                break;
            case 13:
                View hnbVar = new hnb(context, iwbVar);
                lxb.h(nwb.h5, iwbVar, hnbVar);
                view = hnbVar;
                break;
            case 14:
                view = new yo0(context, iwbVar);
                break;
            case 15:
                bpb bpbVar = new bpb(context, iwbVar);
                bpbVar.setHeight(50);
                view = bpbVar;
                break;
            case 16:
                view = new j64(context, iwbVar);
                break;
            case 17:
                view = new l3b(context, iwbVar);
                break;
            case 18:
                g7b g7bVar = new g7b(context);
                String M0 = kh6.M0(2131747502, null);
                boolean z = g7bVar.c == -1;
                g7bVar.c = -1;
                io ioVar = g7bVar.a;
                ioVar.c(M0, z, true);
                int i3 = nwb.o6;
                nwb.v0(i3);
                lxb.U(ioVar, i3, null);
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                ImageView imageView = g7bVar.b;
                lxb.s(imageView, i3, null, mode);
                if (z) {
                    imageView.animate().rotation(0.0f).setDuration(340L).setInterpolator(t63.h);
                } else {
                    imageView.setRotation(0.0f);
                }
                g7bVar.d = false;
                g7bVar.setWillNotDraw(true);
                view = g7bVar;
                break;
            default:
                view = new yk5(context, iwbVar);
                break;
        }
        return j07.h(view, view, -1, -2);
    }
}
