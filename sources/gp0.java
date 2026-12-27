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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class gp0 extends oa {
    public final bqd d;
    public pn9 f;
    public nq0 h;
    public nq0 n;
    public lr5 r;
    public nq0 s;
    public TLRPC.Chat w;
    public ArrayList e = new ArrayList();
    public final HashMap x = new HashMap();

    public gp0(bqd bqdVar) {
        this.d = bqdVar;
        xi2 xi2Var = new xi2(this, (byte) 4);
        ms7 b0 = ms7.b0(aee.w0);
        b0.a.b(new y20(b0, xi2Var, (byte) 11));
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        int i = qo9Var.f;
        return i == 2 || i == 11 || i == 8 || i == 10 || i == 15 || i == 12 || i == 17 || i == 18;
    }

    public final int F(TLRPC.Chat chat) {
        Integer num;
        int i;
        TLRPC.ChatFull P0 = wp7.w1(aee.w0).P0(chat.id);
        if (P0 != null && (i = P0.participants_count) > 0) {
            return i;
        }
        HashMap hashMap = this.x;
        return (hashMap.isEmpty() || (num = (Integer) hashMap.get(Long.valueOf(chat.id))) == null) ? chat.participants_count : num.intValue();
    }

    public final void G() {
        for (int i = 0; i < this.e.size(); i++) {
            if (((fp0) this.e.get(i)).a == 7) {
                g(i);
            }
        }
    }

    @Override // un9
    public final int b() {
        return this.e.size();
    }

    @Override // un9
    public final int d(int i) {
        return ((fp0) this.e.get(i)).a;
    }

    @Override // un9
    public final void t(qo9 qo9Var, int i) {
        int i2 = qo9Var.f;
        View view = qo9Var.a;
        fp0 fp0Var = (fp0) this.e.get(i);
        if (i2 == 0) {
            lr5 lr5Var = (lr5) view;
            this.r = lr5Var;
            lr5Var.setBoostViaGifsText(this.w);
            this.r.setStars(fp0Var.g);
            return;
        }
        if (i2 == 2) {
            kq0 kq0Var = (kq0) view;
            byte b = fp0Var.l;
            int i3 = fp0Var.i;
            TLRPC.User user = (TLRPC.User) fp0Var.f;
            boolean z = fp0Var.b;
            vg0 vg0Var = kq0Var.c;
            bqd bqdVar = kq0Var.a;
            xh0 xh0Var = kq0Var.d;
            j4b j4bVar = kq0Var.e;
            je0 je0Var = kq0Var.b;
            boolean z2 = kq0Var.s == b;
            kq0Var.s = b;
            if (b == 0) {
                xh0Var.k(oo6.M0(2131753496, null));
                kq0Var.setSubtitle(oo6.M0(2131753122, null));
                hrd.W(j4bVar, fqd.l5, bqdVar);
                je0Var.f(16);
                je0Var.h(-15292942, -15630089);
                kq0Var.setDivider(true);
                hrd.Z(kq0Var, kq0Var.getContext(), R.drawable.greydivider_bottom, fqd.V6);
            } else if (b == 1) {
                xh0Var.k(oo6.M0(2131753548, null));
                if (i3 == 1 && user != null) {
                    kq0Var.setSubtitle(kq0Var.e(w50.f(j4bVar, nee.r(user), false, null, 0)));
                } else if (i3 > 0) {
                    kq0Var.setSubtitle(kq0Var.e(oo6.G(i3, "Recipient", new Object[0])));
                } else {
                    kq0Var.setSubtitle(kq0Var.e(oo6.M0(2131753240, null)));
                }
                hrd.W(j4bVar, fqd.h5, bqdVar);
                je0Var.f(6);
                je0Var.h(-3905294, -6923014);
                kq0Var.setDivider(false);
                hrd.Z(kq0Var, kq0Var.getContext(), R.drawable.greydivider_top, fqd.V6);
            } else if (b == 2) {
                xh0Var.k(oo6.M0(2131753287, null));
                if (i3 == 1 && user != null) {
                    kq0Var.setSubtitle(kq0Var.e(w50.f(j4bVar, nee.r(user), false, null, 0)));
                } else if (i3 > 0) {
                    kq0Var.setSubtitle(kq0Var.e(oo6.G(i3, "Recipient", new Object[0])));
                } else {
                    kq0Var.setSubtitle(kq0Var.e(oo6.M0(2131753122, null)));
                }
                hrd.W(j4bVar, fqd.h5, bqdVar);
                je0Var.f(25);
                je0Var.h(-3905294, -6923014);
                kq0Var.setDivider(true);
                hrd.Z(kq0Var, kq0Var.getContext(), R.drawable.greydivider_bottom, fqd.V6);
            } else if (b == 3) {
                xh0Var.k(ymd.b(oo6.M0(2131753212, null)));
                kq0Var.setSubtitle(oo6.M0(2131753122, null));
                hrd.W(j4bVar, fqd.l5, bqdVar);
                je0Var.f(26);
                je0Var.h(-146917, -625593);
                kq0Var.setDivider(false);
                hrd.Z(kq0Var, kq0Var.getContext(), R.drawable.greydivider_top, fqd.V6);
            }
            kq0Var.f.a(z, z2);
            vg0Var.setImageDrawable(je0Var);
            vg0Var.setRoundRadius(an.M(20.0f));
            return;
        }
        if (i2 == 5) {
            j5b j5bVar = (j5b) view;
            List list = fp0Var.k;
            int i4 = fp0Var.i;
            j5bVar.getClass();
            String[] strArr = new String[list.size()];
            for (int i5 = 0; i5 < list.size(); i5++) {
                strArr[i5] = String.valueOf((Integer) list.get(i5));
            }
            j5bVar.a.b(i4, null, strArr);
            j5bVar.setCallBack(this.h);
            return;
        }
        if (i2 == 6) {
            ((mr5) view).setText(fp0Var.c);
            return;
        }
        if (i2 == 7) {
            nnd nndVar = (nnd) view;
            nndVar.setText(fp0Var.c);
            nndVar.setBackground(fp0Var.g);
            return;
        }
        switch (i2) {
            case 9:
                cc2 cc2Var = (cc2) view;
                TLRPC.InputPeer inputPeer = fp0Var.d;
                if (inputPeer == null) {
                    TLRPC.Chat chat = fp0Var.e;
                    cc2Var.f(chat, fp0Var.i, fp0Var.g, F(chat));
                } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                    TLRPC.Chat O0 = wp7.w1(aee.w0).O0(Long.valueOf(inputPeer.chat_id));
                    cc2Var.f(O0, fp0Var.i, fp0Var.g, F(O0));
                } else if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                    TLRPC.Chat O02 = wp7.w1(aee.w0).O0(Long.valueOf(inputPeer.channel_id));
                    cc2Var.f(O02, fp0Var.i, fp0Var.g, F(O02));
                }
                cc2Var.setChatDeleteListener(this.n);
                break;
            case 10:
                ((ae3) view).setDate(fp0Var.h);
                break;
            case 11:
                zd8 zd8Var = (zd8) view;
                byte b2 = fp0Var.l;
                boolean z3 = fp0Var.b;
                boolean z4 = fp0Var.g;
                List list2 = (List) fp0Var.f;
                TLRPC.Chat chat2 = this.w;
                xh0 xh0Var2 = zd8Var.d;
                zd8Var.s = b2;
                boolean V = xg2.V(chat2);
                if (b2 == 0) {
                    xh0Var2.k(oo6.a0(null, null, V ? 2131753553 : 2131753554, new Object[0]));
                } else if (b2 == 1) {
                    xh0Var2.k(oo6.a0(null, null, V ? 2131753291 : 2131753292, new Object[0]));
                }
                zd8Var.f.a(z3, false);
                zd8Var.setDivider(z4);
                hrd.W(zd8Var.e, fqd.h5, zd8Var.a);
                if (list2.size() == 0) {
                    zd8Var.setSubtitle(zd8Var.e(oo6.M0(2131753477, null)));
                    break;
                } else if (list2.size() <= 3) {
                    if (list2.size() == 1) {
                        zd8Var.setSubtitle(zd8Var.e(oo6.a0("BoostingFromAllCountries1", null, 2131753476, ((TLRPC.TL_help_country) list2.get(0)).default_name)));
                        break;
                    } else if (list2.size() == 2) {
                        zd8Var.setSubtitle(zd8Var.e(oo6.a0("BoostingFromAllCountries2", null, 2131753475, ((TLRPC.TL_help_country) list2.get(0)).default_name, ((TLRPC.TL_help_country) list2.get(1)).default_name)));
                        break;
                    } else {
                        zd8Var.setSubtitle(zd8Var.e(oo6.a0("BoostingFromAllCountries3", null, 2131753474, ((TLRPC.TL_help_country) list2.get(0)).default_name, ((TLRPC.TL_help_country) list2.get(1)).default_name, ((TLRPC.TL_help_country) list2.get(2)).default_name)));
                        break;
                    }
                } else {
                    zd8Var.setSubtitle(zd8Var.e(oo6.G(list2.size(), "BoostingFromCountriesCount", new Object[0])));
                    break;
                }
            case 12:
                ry3 ry3Var = (ry3) view;
                TLObject tLObject = fp0Var.m;
                int i6 = fp0Var.i;
                int i7 = fp0Var.j;
                long j = fp0Var.h;
                CharSequence charSequence = fp0Var.c;
                boolean z5 = fp0Var.g;
                boolean z6 = fp0Var.b;
                ry3Var.w = tLObject;
                xh0 xh0Var3 = ry3Var.d;
                if (i6 >= 12) {
                    xh0Var3.k(oo6.G(1, "Years", new Object[0]));
                } else {
                    xh0Var3.k(oo6.G(i6, "Months", new Object[0]));
                }
                StringBuilder sb = new StringBuilder();
                sb.append(vk0.h().e(i7 > 0 ? j / i7 : j, charSequence.toString()));
                sb.append(" x ");
                sb.append(i7);
                ry3Var.setSubtitle(sb.toString());
                j4b j4bVar2 = ry3Var.s;
                vk0 h = vk0.h();
                if (i7 <= 0) {
                    j = 0;
                }
                j4bVar2.l(h.e(j, charSequence.toString()), false);
                ry3Var.setDivider(z5);
                ry3Var.f.a(z6, false);
                break;
            case 13:
                pxb pxbVar = (pxb) view;
                pxbVar.setText(fp0Var.c);
                int i8 = fp0Var.i;
                ip ipVar = pxbVar.r;
                String G = i8 > 0 ? oo6.G(i8, "BoostingBoostsCountTitle", Integer.valueOf(i8)) : "";
                ipVar.a();
                ipVar.c(G, true, true);
                break;
            case 14:
                ((lq0) view).setGiveaway((TL_stories.PrepaidGiveaway) fp0Var.f);
                break;
            case 15:
                kzb kzbVar = (kzb) view;
                CharSequence charSequence2 = fp0Var.c;
                boolean z7 = fp0Var.b;
                boolean z8 = fp0Var.g;
                kzbVar.O = fp0Var.l;
                kzbVar.f(charSequence2, z7, z8);
                break;
            case 16:
                ta4 ta4Var = (ta4) view;
                ta4Var.setCount(fp0Var.i);
                ta4Var.setAfterTextChangedListener(this.s);
                break;
            case 17:
                ldb ldbVar = (ldb) view;
                TLObject tLObject2 = fp0Var.m;
                TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption = tLObject2 != null ? (TL_stars.TL_starsGiveawayOption) tLObject2 : null;
                int i9 = fp0Var.i;
                long j2 = fp0Var.h;
                boolean z9 = fp0Var.b;
                TextView textView = ldbVar.f;
                ip ipVar2 = ldbVar.e;
                boolean z10 = ldbVar.r == tL_starsGiveawayOption;
                ldbVar.a.a(z9, z10);
                ldbVar.r = tL_starsGiveawayOption;
                if (z10) {
                    ipVar2.a();
                }
                ip ipVar3 = ldbVar.d;
                if (tL_starsGiveawayOption == null) {
                    ipVar3.c(ldbVar.h, false, true);
                    ipVar2.c(ldbVar.n, z10, true);
                    textView.setText("");
                } else {
                    ipVar3.c(oo6.H(' ', "GiveawayStars", (int) tL_starsGiveawayOption.stars), false, true);
                    ipVar2.c(oo6.H(',', "BoostingStarOptionPerUser", (int) j2), z10, true);
                    textView.setText(vk0.h().e(tL_starsGiveawayOption.amount, tL_starsGiveawayOption.currency));
                }
                int i10 = i9 + 1;
                ldbVar.s = i10;
                if (!z10) {
                    ldbVar.w.f(true, i10);
                }
                ldbVar.invalidate();
                break;
        }
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = viewGroup.getContext();
        bqd bqdVar = this.d;
        switch (i) {
            case 2:
                view = new kq0(context, bqdVar);
                break;
            case 3:
                view = new View(context);
                break;
            case 4:
                int i2 = fqd.U6;
                View iuaVar = new iua(context, fqd.u0(i2, bqdVar), 0);
                hrd.h(i2, bqdVar, iuaVar);
                view = iuaVar;
                break;
            case 5:
                view = new j5b(context, bqdVar);
                break;
            case 6:
                View mr5Var = new mr5(context, fqd.F6, 21, 15, 3, false, false, this.d);
                hrd.h(fqd.b5, bqdVar, mr5Var);
                view = mr5Var;
                break;
            case 7:
                view = new nnd(context, bqdVar);
                break;
            case 8:
                view = new ra(context, bqdVar);
                break;
            case 9:
                view = new cc2(context, bqdVar);
                break;
            case 10:
                view = new ae3(context, bqdVar);
                break;
            case 11:
                zd8 zd8Var = new zd8(context, bqdVar);
                zd8Var.c.setVisibility(8);
                view = zd8Var;
                break;
            case 12:
                view = new ry3(context, bqdVar);
                break;
            case 13:
                View pxbVar = new pxb(context, bqdVar);
                hrd.h(fqd.b5, bqdVar, pxbVar);
                view = pxbVar;
                break;
            case 14:
                view = new lq0(context, bqdVar);
                break;
            case 15:
                kzb kzbVar = new kzb(context, bqdVar);
                kzbVar.setHeight(50);
                view = kzbVar;
                break;
            case 16:
                view = new ta4(context, bqdVar);
                break;
            case 17:
                view = new ldb(context, bqdVar);
                break;
            case 18:
                ghb ghbVar = new ghb(context);
                String M0 = oo6.M0(2131747401, null);
                boolean z = ghbVar.c == -1;
                ghbVar.c = -1;
                ip ipVar = ghbVar.a;
                ipVar.c(M0, z, true);
                int i3 = fqd.i6;
                fqd.t0(i3);
                hrd.U(ipVar, i3, null);
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                ImageView imageView = ghbVar.b;
                hrd.s(imageView, i3, null, mode);
                if (z) {
                    imageView.animate().rotation(0.0f).setDuration(340L).setInterpolator(c93.h);
                } else {
                    imageView.setRotation(0.0f);
                }
                ghbVar.d = false;
                ghbVar.setWillNotDraw(true);
                view = ghbVar;
                break;
            default:
                view = new lr5(context, bqdVar);
                break;
        }
        return cz6.h(view, view, -1, -2);
    }
}
