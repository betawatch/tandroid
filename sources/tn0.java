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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class tn0 extends na {
    public final ewb d;
    public ye9 f;
    public bp0 h;
    public bp0 n;
    public xk5 r;
    public bp0 s;
    public TLRPC.Chat w;
    public ArrayList e = new ArrayList();
    public final HashMap x = new HashMap();

    public tn0(ewb ewbVar) {
        this.d = ewbVar;
        rg2 rg2Var = new rg2(this, (byte) 5);
        zk7 a0 = zk7.a0(djc.t0);
        a0.a.b(new d40(a0, rg2Var, (byte) 9));
    }

    @Override // xe9
    public final boolean D(zf9 zf9Var) {
        int i = zf9Var.f;
        return i == 2 || i == 11 || i == 8 || i == 10 || i == 15 || i == 12 || i == 17 || i == 18;
    }

    public final int F(TLRPC.Chat chat) {
        Integer num;
        int i;
        TLRPC.ChatFull N0 = li7.s1(djc.t0).N0(chat.id);
        if (N0 != null && (i = N0.participants_count) > 0) {
            return i;
        }
        HashMap hashMap = this.x;
        return (hashMap.isEmpty() || (num = (Integer) hashMap.get(Long.valueOf(chat.id))) == null) ? chat.participants_count : num.intValue();
    }

    public final void G() {
        for (int i = 0; i < this.e.size(); i++) {
            if (((sn0) this.e.get(i)).a == 7) {
                g(i);
            }
        }
    }

    @Override // df9
    public final int b() {
        return this.e.size();
    }

    @Override // df9
    public final int d(int i) {
        return ((sn0) this.e.get(i)).a;
    }

    @Override // df9
    public final void t(zf9 zf9Var, int i) {
        int i2 = zf9Var.f;
        View view = zf9Var.a;
        sn0 sn0Var = (sn0) this.e.get(i);
        if (i2 == 0) {
            xk5 xk5Var = (xk5) view;
            this.r = xk5Var;
            xk5Var.setBoostViaGifsText(this.w);
            this.r.setStars(sn0Var.g);
            return;
        }
        if (i2 == 2) {
            yo0 yo0Var = (yo0) view;
            byte b = sn0Var.l;
            int i3 = sn0Var.i;
            TLRPC.User user = (TLRPC.User) sn0Var.f;
            boolean z = sn0Var.b;
            lf0 lf0Var = yo0Var.c;
            ewb ewbVar = yo0Var.a;
            ng0 ng0Var = yo0Var.d;
            kua kuaVar = yo0Var.e;
            zc0 zc0Var = yo0Var.b;
            boolean z2 = yo0Var.s == b;
            yo0Var.s = b;
            if (b == 0) {
                ng0Var.k(jh6.M0(2131753528, null));
                yo0Var.setSubtitle(jh6.M0(2131753154, null));
                hxb.W(kuaVar, jwb.r5, ewbVar);
                zc0Var.f(16);
                zc0Var.h(-15292942, -15630089);
                yo0Var.setDivider(true);
                hxb.Z(yo0Var, yo0Var.getContext(), R.drawable.greydivider_bottom, jwb.b7);
            } else if (b == 1) {
                ng0Var.k(jh6.M0(2131753580, null));
                if (i3 == 1 && user != null) {
                    yo0Var.setSubtitle(yo0Var.e(j10.f(kuaVar, rjc.r(user), false, null, 0)));
                } else if (i3 > 0) {
                    yo0Var.setSubtitle(yo0Var.e(jh6.G(i3, "Recipient", new Object[0])));
                } else {
                    yo0Var.setSubtitle(yo0Var.e(jh6.M0(2131753272, null)));
                }
                hxb.W(kuaVar, jwb.n5, ewbVar);
                zc0Var.f(6);
                zc0Var.h(-3905294, -6923014);
                yo0Var.setDivider(false);
                hxb.Z(yo0Var, yo0Var.getContext(), R.drawable.greydivider_top, jwb.b7);
            } else if (b == 2) {
                ng0Var.k(jh6.M0(2131753319, null));
                if (i3 == 1 && user != null) {
                    yo0Var.setSubtitle(yo0Var.e(j10.f(kuaVar, rjc.r(user), false, null, 0)));
                } else if (i3 > 0) {
                    yo0Var.setSubtitle(yo0Var.e(jh6.G(i3, "Recipient", new Object[0])));
                } else {
                    yo0Var.setSubtitle(yo0Var.e(jh6.M0(2131753154, null)));
                }
                hxb.W(kuaVar, jwb.n5, ewbVar);
                zc0Var.f(25);
                zc0Var.h(-3905294, -6923014);
                yo0Var.setDivider(true);
                hxb.Z(yo0Var, yo0Var.getContext(), R.drawable.greydivider_bottom, jwb.b7);
            } else if (b == 3) {
                ng0Var.k(btb.b(jh6.M0(2131753244, null)));
                yo0Var.setSubtitle(jh6.M0(2131753154, null));
                hxb.W(kuaVar, jwb.r5, ewbVar);
                zc0Var.f(26);
                zc0Var.h(-146917, -625593);
                yo0Var.setDivider(false);
                hxb.Z(yo0Var, yo0Var.getContext(), R.drawable.greydivider_top, jwb.b7);
            }
            yo0Var.f.a(z, z2);
            lf0Var.setImageDrawable(zc0Var);
            lf0Var.setRoundRadius(am.M(20.0f));
            return;
        }
        if (i2 == 5) {
            iva ivaVar = (iva) view;
            List list = sn0Var.k;
            int i4 = sn0Var.i;
            ivaVar.getClass();
            String[] strArr = new String[list.size()];
            for (int i5 = 0; i5 < list.size(); i5++) {
                strArr[i5] = String.valueOf((Integer) list.get(i5));
            }
            ivaVar.a.b(i4, null, strArr);
            ivaVar.setCallBack(this.h);
            return;
        }
        if (i2 == 6) {
            ((yk5) view).setText(sn0Var.c);
            return;
        }
        if (i2 == 7) {
            qtb qtbVar = (qtb) view;
            qtbVar.setText(sn0Var.c);
            qtbVar.setBackground(sn0Var.g);
            return;
        }
        switch (i2) {
            case 9:
                ea2 ea2Var = (ea2) view;
                TLRPC.InputPeer inputPeer = sn0Var.d;
                if (inputPeer == null) {
                    TLRPC.Chat chat = sn0Var.e;
                    ea2Var.f(chat, sn0Var.i, sn0Var.g, F(chat));
                } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                    TLRPC.Chat M0 = li7.s1(djc.t0).M0(Long.valueOf(inputPeer.chat_id));
                    ea2Var.f(M0, sn0Var.i, sn0Var.g, F(M0));
                } else if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                    TLRPC.Chat M02 = li7.s1(djc.t0).M0(Long.valueOf(inputPeer.channel_id));
                    ea2Var.f(M02, sn0Var.i, sn0Var.g, F(M02));
                }
                ea2Var.setChatDeleteListener(this.n);
                break;
            case 10:
                ((lb3) view).setDate(sn0Var.h);
                break;
            case 11:
                u58 u58Var = (u58) view;
                byte b2 = sn0Var.l;
                boolean z3 = sn0Var.b;
                boolean z4 = sn0Var.g;
                List list2 = (List) sn0Var.f;
                TLRPC.Chat chat2 = this.w;
                ng0 ng0Var2 = u58Var.d;
                u58Var.s = b2;
                boolean V = ve2.V(chat2);
                if (b2 == 0) {
                    ng0Var2.k(jh6.a0(null, null, V ? 2131753585 : 2131753586, new Object[0]));
                } else if (b2 == 1) {
                    ng0Var2.k(jh6.a0(null, null, V ? 2131753323 : 2131753324, new Object[0]));
                }
                u58Var.f.a(z3, false);
                u58Var.setDivider(z4);
                hxb.W(u58Var.e, jwb.n5, u58Var.a);
                if (list2.size() == 0) {
                    u58Var.setSubtitle(u58Var.e(jh6.M0(2131753509, null)));
                    break;
                } else if (list2.size() <= 3) {
                    if (list2.size() == 1) {
                        u58Var.setSubtitle(u58Var.e(jh6.a0("BoostingFromAllCountries1", null, 2131753508, ((TLRPC.TL_help_country) list2.get(0)).default_name)));
                        break;
                    } else if (list2.size() == 2) {
                        u58Var.setSubtitle(u58Var.e(jh6.a0("BoostingFromAllCountries2", null, 2131753507, ((TLRPC.TL_help_country) list2.get(0)).default_name, ((TLRPC.TL_help_country) list2.get(1)).default_name)));
                        break;
                    } else {
                        u58Var.setSubtitle(u58Var.e(jh6.a0("BoostingFromAllCountries3", null, 2131753506, ((TLRPC.TL_help_country) list2.get(0)).default_name, ((TLRPC.TL_help_country) list2.get(1)).default_name, ((TLRPC.TL_help_country) list2.get(2)).default_name)));
                        break;
                    }
                } else {
                    u58Var.setSubtitle(u58Var.e(jh6.G(list2.size(), "BoostingFromCountriesCount", new Object[0])));
                    break;
                }
            case 12:
                mu3 mu3Var = (mu3) view;
                TLObject tLObject = sn0Var.m;
                int i6 = sn0Var.i;
                int i7 = sn0Var.j;
                long j = sn0Var.h;
                CharSequence charSequence = sn0Var.c;
                boolean z5 = sn0Var.g;
                boolean z6 = sn0Var.b;
                mu3Var.w = tLObject;
                ng0 ng0Var3 = mu3Var.d;
                if (i6 >= 12) {
                    ng0Var3.k(jh6.G(1, "Years", new Object[0]));
                } else {
                    ng0Var3.k(jh6.G(i6, "Months", new Object[0]));
                }
                StringBuilder sb = new StringBuilder();
                sb.append(mj0.h().e(i7 > 0 ? j / i7 : j, charSequence.toString()));
                sb.append(" x ");
                sb.append(i7);
                mu3Var.setSubtitle(sb.toString());
                kua kuaVar2 = mu3Var.s;
                mj0 h = mj0.h();
                if (i7 <= 0) {
                    j = 0;
                }
                kuaVar2.l(h.e(j, charSequence.toString()), false);
                mu3Var.setDivider(z5);
                mu3Var.f.a(z6, false);
                break;
            case 13:
                dnb dnbVar = (dnb) view;
                dnbVar.setText(sn0Var.c);
                int i8 = sn0Var.i;
                io ioVar = dnbVar.r;
                String G = i8 > 0 ? jh6.G(i8, "BoostingBoostsCountTitle", Integer.valueOf(i8)) : "";
                ioVar.a();
                ioVar.c(G, true, true);
                break;
            case 14:
                ((zo0) view).setGiveaway((TL_stories.PrepaidGiveaway) sn0Var.f);
                break;
            case 15:
                xob xobVar = (xob) view;
                CharSequence charSequence2 = sn0Var.c;
                boolean z7 = sn0Var.b;
                boolean z8 = sn0Var.g;
                xobVar.L = sn0Var.l;
                xobVar.f(charSequence2, z7, z8);
                break;
            case 16:
                h64 h64Var = (h64) view;
                h64Var.setCount(sn0Var.i);
                h64Var.setAfterTextChangedListener(this.s);
                break;
            case 17:
                h3b h3bVar = (h3b) view;
                TLObject tLObject2 = sn0Var.m;
                TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption = tLObject2 != null ? (TL_stars.TL_starsGiveawayOption) tLObject2 : null;
                int i9 = sn0Var.i;
                long j2 = sn0Var.h;
                boolean z9 = sn0Var.b;
                TextView textView = h3bVar.f;
                io ioVar2 = h3bVar.e;
                boolean z10 = h3bVar.r == tL_starsGiveawayOption;
                h3bVar.a.a(z9, z10);
                h3bVar.r = tL_starsGiveawayOption;
                if (z10) {
                    ioVar2.a();
                }
                io ioVar3 = h3bVar.d;
                if (tL_starsGiveawayOption == null) {
                    ioVar3.c(h3bVar.h, false, true);
                    ioVar2.c(h3bVar.n, z10, true);
                    textView.setText("");
                } else {
                    ioVar3.c(jh6.H(' ', "GiveawayStars", (int) tL_starsGiveawayOption.stars), false, true);
                    ioVar2.c(jh6.H(',', "BoostingStarOptionPerUser", (int) j2), z10, true);
                    textView.setText(mj0.h().e(tL_starsGiveawayOption.amount, tL_starsGiveawayOption.currency));
                }
                int i10 = i9 + 1;
                h3bVar.s = i10;
                if (!z10) {
                    h3bVar.w.e(true, i10);
                }
                h3bVar.invalidate();
                break;
        }
    }

    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = viewGroup.getContext();
        ewb ewbVar = this.d;
        switch (i) {
            case 2:
                view = new yo0(context, ewbVar);
                break;
            case 3:
                view = new View(context);
                break;
            case 4:
                int i2 = jwb.a7;
                View mkaVar = new mka(context, jwb.w0(i2, ewbVar), 0);
                hxb.h(i2, ewbVar, mkaVar);
                view = mkaVar;
                break;
            case 5:
                view = new iva(context, ewbVar);
                break;
            case 6:
                View yk5Var = new yk5(context, jwb.L6, 21, 15, 3, false, false, this.d);
                hxb.h(jwb.h5, ewbVar, yk5Var);
                view = yk5Var;
                break;
            case 7:
                view = new qtb(context, ewbVar);
                break;
            case 8:
                view = new qa(context, ewbVar);
                break;
            case 9:
                view = new ea2(context, ewbVar);
                break;
            case 10:
                view = new lb3(context, ewbVar);
                break;
            case 11:
                u58 u58Var = new u58(context, ewbVar);
                u58Var.c.setVisibility(8);
                view = u58Var;
                break;
            case 12:
                view = new mu3(context, ewbVar);
                break;
            case 13:
                View dnbVar = new dnb(context, ewbVar);
                hxb.h(jwb.h5, ewbVar, dnbVar);
                view = dnbVar;
                break;
            case 14:
                view = new zo0(context, ewbVar);
                break;
            case 15:
                xob xobVar = new xob(context, ewbVar);
                xobVar.setHeight(50);
                view = xobVar;
                break;
            case 16:
                view = new h64(context, ewbVar);
                break;
            case 17:
                view = new h3b(context, ewbVar);
                break;
            case 18:
                c7b c7bVar = new c7b(context);
                String M0 = jh6.M0(2131747494, null);
                boolean z = c7bVar.c == -1;
                c7bVar.c = -1;
                io ioVar = c7bVar.a;
                ioVar.c(M0, z, true);
                int i3 = jwb.o6;
                jwb.v0(i3);
                hxb.U(ioVar, i3, null);
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                ImageView imageView = c7bVar.b;
                hxb.s(imageView, i3, null, mode);
                if (z) {
                    imageView.animate().rotation(0.0f).setDuration(340L).setInterpolator(r63.h);
                } else {
                    imageView.setRotation(0.0f);
                }
                c7bVar.d = false;
                c7bVar.setWillNotDraw(true);
                view = c7bVar;
                break;
            default:
                view = new xk5(context, ewbVar);
                break;
        }
        return xz6.h(view, view, -1, -2);
    }
}
