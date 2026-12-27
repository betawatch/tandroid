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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class gp0 extends oa {
    public final krd d;
    public oo9 f;
    public nq0 h;
    public nq0 n;
    public nr5 r;
    public nq0 s;
    public TLRPC.Chat w;
    public ArrayList e = new ArrayList();
    public final HashMap x = new HashMap();

    public gp0(krd krdVar) {
        this.d = krdVar;
        yi2 yi2Var = new yi2(this, (byte) 4);
        at7 b0 = at7.b0(mfe.w0);
        b0.a.b(new y20(b0, yi2Var, (byte) 11));
    }

    @Override // no9
    public final boolean D(pp9 pp9Var) {
        int i = pp9Var.f;
        return i == 2 || i == 11 || i == 8 || i == 10 || i == 15 || i == 12 || i == 17 || i == 18;
    }

    public final int F(TLRPC.Chat chat) {
        Integer num;
        int i;
        TLRPC.ChatFull P0 = kq7.w1(mfe.w0).P0(chat.id);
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

    @Override // to9
    public final int b() {
        return this.e.size();
    }

    @Override // to9
    public final int d(int i) {
        return ((fp0) this.e.get(i)).a;
    }

    @Override // to9
    public final void t(pp9 pp9Var, int i) {
        int i2 = pp9Var.f;
        View view = pp9Var.a;
        fp0 fp0Var = (fp0) this.e.get(i);
        if (i2 == 0) {
            nr5 nr5Var = (nr5) view;
            this.r = nr5Var;
            nr5Var.setBoostViaGifsText(this.w);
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
            krd krdVar = kq0Var.a;
            xh0 xh0Var = kq0Var.d;
            i5b i5bVar = kq0Var.e;
            je0 je0Var = kq0Var.b;
            boolean z2 = kq0Var.s == b;
            kq0Var.s = b;
            if (b == 0) {
                xh0Var.k(qo6.M0(2131753496, null));
                kq0Var.setSubtitle(qo6.M0(2131753122, null));
                qsd.W(i5bVar, ord.l5, krdVar);
                je0Var.f(16);
                je0Var.h(-15292942, -15630089);
                kq0Var.setDivider(true);
                qsd.Z(kq0Var, kq0Var.getContext(), R.drawable.greydivider_bottom, ord.V6);
            } else if (b == 1) {
                xh0Var.k(qo6.M0(2131753548, null));
                if (i3 == 1 && user != null) {
                    kq0Var.setSubtitle(kq0Var.e(w50.f(i5bVar, zfe.r(user), false, null, 0)));
                } else if (i3 > 0) {
                    kq0Var.setSubtitle(kq0Var.e(qo6.G(i3, "Recipient", new Object[0])));
                } else {
                    kq0Var.setSubtitle(kq0Var.e(qo6.M0(2131753240, null)));
                }
                qsd.W(i5bVar, ord.h5, krdVar);
                je0Var.f(6);
                je0Var.h(-3905294, -6923014);
                kq0Var.setDivider(false);
                qsd.Z(kq0Var, kq0Var.getContext(), R.drawable.greydivider_top, ord.V6);
            } else if (b == 2) {
                xh0Var.k(qo6.M0(2131753287, null));
                if (i3 == 1 && user != null) {
                    kq0Var.setSubtitle(kq0Var.e(w50.f(i5bVar, zfe.r(user), false, null, 0)));
                } else if (i3 > 0) {
                    kq0Var.setSubtitle(kq0Var.e(qo6.G(i3, "Recipient", new Object[0])));
                } else {
                    kq0Var.setSubtitle(kq0Var.e(qo6.M0(2131753122, null)));
                }
                qsd.W(i5bVar, ord.h5, krdVar);
                je0Var.f(25);
                je0Var.h(-3905294, -6923014);
                kq0Var.setDivider(true);
                qsd.Z(kq0Var, kq0Var.getContext(), R.drawable.greydivider_bottom, ord.V6);
            } else if (b == 3) {
                xh0Var.k(hod.b(qo6.M0(2131753212, null)));
                kq0Var.setSubtitle(qo6.M0(2131753122, null));
                qsd.W(i5bVar, ord.l5, krdVar);
                je0Var.f(26);
                je0Var.h(-146917, -625593);
                kq0Var.setDivider(false);
                qsd.Z(kq0Var, kq0Var.getContext(), R.drawable.greydivider_top, ord.V6);
            }
            kq0Var.f.a(z, z2);
            vg0Var.setImageDrawable(je0Var);
            vg0Var.setRoundRadius(an.M(20.0f));
            return;
        }
        if (i2 == 5) {
            i6b i6bVar = (i6b) view;
            List list = fp0Var.k;
            int i4 = fp0Var.i;
            i6bVar.getClass();
            String[] strArr = new String[list.size()];
            for (int i5 = 0; i5 < list.size(); i5++) {
                strArr[i5] = String.valueOf((Integer) list.get(i5));
            }
            i6bVar.a.b(i4, null, strArr);
            i6bVar.setCallBack(this.h);
            return;
        }
        if (i2 == 6) {
            ((or5) view).setText(fp0Var.c);
            return;
        }
        if (i2 == 7) {
            wod wodVar = (wod) view;
            wodVar.setText(fp0Var.c);
            wodVar.setBackground(fp0Var.g);
            return;
        }
        switch (i2) {
            case 9:
                dc2 dc2Var = (dc2) view;
                TLRPC.InputPeer inputPeer = fp0Var.d;
                if (inputPeer == null) {
                    TLRPC.Chat chat = fp0Var.e;
                    dc2Var.f(chat, fp0Var.i, fp0Var.g, F(chat));
                } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                    TLRPC.Chat O0 = kq7.w1(mfe.w0).O0(Long.valueOf(inputPeer.chat_id));
                    dc2Var.f(O0, fp0Var.i, fp0Var.g, F(O0));
                } else if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                    TLRPC.Chat O02 = kq7.w1(mfe.w0).O0(Long.valueOf(inputPeer.channel_id));
                    dc2Var.f(O02, fp0Var.i, fp0Var.g, F(O02));
                }
                dc2Var.setChatDeleteListener(this.n);
                break;
            case 10:
                ((be3) view).setDate(fp0Var.h);
                break;
            case 11:
                ze8 ze8Var = (ze8) view;
                byte b2 = fp0Var.l;
                boolean z3 = fp0Var.b;
                boolean z4 = fp0Var.g;
                List list2 = (List) fp0Var.f;
                TLRPC.Chat chat2 = this.w;
                xh0 xh0Var2 = ze8Var.d;
                ze8Var.s = b2;
                boolean V = yg2.V(chat2);
                if (b2 == 0) {
                    xh0Var2.k(qo6.a0(null, null, V ? 2131753553 : 2131753554, new Object[0]));
                } else if (b2 == 1) {
                    xh0Var2.k(qo6.a0(null, null, V ? 2131753291 : 2131753292, new Object[0]));
                }
                ze8Var.f.a(z3, false);
                ze8Var.setDivider(z4);
                qsd.W(ze8Var.e, ord.h5, ze8Var.a);
                if (list2.size() == 0) {
                    ze8Var.setSubtitle(ze8Var.e(qo6.M0(2131753477, null)));
                    break;
                } else if (list2.size() <= 3) {
                    if (list2.size() == 1) {
                        ze8Var.setSubtitle(ze8Var.e(qo6.a0("BoostingFromAllCountries1", null, 2131753476, ((TLRPC.TL_help_country) list2.get(0)).default_name)));
                        break;
                    } else if (list2.size() == 2) {
                        ze8Var.setSubtitle(ze8Var.e(qo6.a0("BoostingFromAllCountries2", null, 2131753475, ((TLRPC.TL_help_country) list2.get(0)).default_name, ((TLRPC.TL_help_country) list2.get(1)).default_name)));
                        break;
                    } else {
                        ze8Var.setSubtitle(ze8Var.e(qo6.a0("BoostingFromAllCountries3", null, 2131753474, ((TLRPC.TL_help_country) list2.get(0)).default_name, ((TLRPC.TL_help_country) list2.get(1)).default_name, ((TLRPC.TL_help_country) list2.get(2)).default_name)));
                        break;
                    }
                } else {
                    ze8Var.setSubtitle(ze8Var.e(qo6.G(list2.size(), "BoostingFromCountriesCount", new Object[0])));
                    break;
                }
            case 12:
                sy3 sy3Var = (sy3) view;
                TLObject tLObject = fp0Var.m;
                int i6 = fp0Var.i;
                int i7 = fp0Var.j;
                long j = fp0Var.h;
                CharSequence charSequence = fp0Var.c;
                boolean z5 = fp0Var.g;
                boolean z6 = fp0Var.b;
                sy3Var.w = tLObject;
                xh0 xh0Var3 = sy3Var.d;
                if (i6 >= 12) {
                    xh0Var3.k(qo6.G(1, "Years", new Object[0]));
                } else {
                    xh0Var3.k(qo6.G(i6, "Months", new Object[0]));
                }
                StringBuilder sb = new StringBuilder();
                sb.append(vk0.h().e(i7 > 0 ? j / i7 : j, charSequence.toString()));
                sb.append(" x ");
                sb.append(i7);
                sy3Var.setSubtitle(sb.toString());
                i5b i5bVar2 = sy3Var.s;
                vk0 h = vk0.h();
                if (i7 <= 0) {
                    j = 0;
                }
                i5bVar2.l(h.e(j, charSequence.toString()), false);
                sy3Var.setDivider(z5);
                sy3Var.f.a(z6, false);
                break;
            case 13:
                wyb wybVar = (wyb) view;
                wybVar.setText(fp0Var.c);
                int i8 = fp0Var.i;
                ip ipVar = wybVar.r;
                String G = i8 > 0 ? qo6.G(i8, "BoostingBoostsCountTitle", Integer.valueOf(i8)) : "";
                ipVar.a();
                ipVar.c(G, true, true);
                break;
            case 14:
                ((lq0) view).setGiveaway((TL_stories.PrepaidGiveaway) fp0Var.f);
                break;
            case 15:
                r0c r0cVar = (r0c) view;
                CharSequence charSequence2 = fp0Var.c;
                boolean z7 = fp0Var.b;
                boolean z8 = fp0Var.g;
                r0cVar.O = fp0Var.l;
                r0cVar.f(charSequence2, z7, z8);
                break;
            case 16:
                ua4 ua4Var = (ua4) view;
                ua4Var.setCount(fp0Var.i);
                ua4Var.setAfterTextChangedListener(this.s);
                break;
            case 17:
                keb kebVar = (keb) view;
                TLObject tLObject2 = fp0Var.m;
                TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption = tLObject2 != null ? (TL_stars.TL_starsGiveawayOption) tLObject2 : null;
                int i9 = fp0Var.i;
                long j2 = fp0Var.h;
                boolean z9 = fp0Var.b;
                TextView textView = kebVar.f;
                ip ipVar2 = kebVar.e;
                boolean z10 = kebVar.r == tL_starsGiveawayOption;
                kebVar.a.a(z9, z10);
                kebVar.r = tL_starsGiveawayOption;
                if (z10) {
                    ipVar2.a();
                }
                ip ipVar3 = kebVar.d;
                if (tL_starsGiveawayOption == null) {
                    ipVar3.c(kebVar.h, false, true);
                    ipVar2.c(kebVar.n, z10, true);
                    textView.setText("");
                } else {
                    ipVar3.c(qo6.H(' ', "GiveawayStars", (int) tL_starsGiveawayOption.stars), false, true);
                    ipVar2.c(qo6.H(',', "BoostingStarOptionPerUser", (int) j2), z10, true);
                    textView.setText(vk0.h().e(tL_starsGiveawayOption.amount, tL_starsGiveawayOption.currency));
                }
                int i10 = i9 + 1;
                kebVar.s = i10;
                if (!z10) {
                    kebVar.w.f(true, i10);
                }
                kebVar.invalidate();
                break;
        }
    }

    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = viewGroup.getContext();
        krd krdVar = this.d;
        switch (i) {
            case 2:
                view = new kq0(context, krdVar);
                break;
            case 3:
                view = new View(context);
                break;
            case 4:
                int i2 = ord.U6;
                View ivaVar = new iva(context, ord.u0(i2, krdVar), 0);
                qsd.h(i2, krdVar, ivaVar);
                view = ivaVar;
                break;
            case 5:
                view = new i6b(context, krdVar);
                break;
            case 6:
                View or5Var = new or5(context, ord.F6, 21, 15, 3, false, false, this.d);
                qsd.h(ord.b5, krdVar, or5Var);
                view = or5Var;
                break;
            case 7:
                view = new wod(context, krdVar);
                break;
            case 8:
                view = new ra(context, krdVar);
                break;
            case 9:
                view = new dc2(context, krdVar);
                break;
            case 10:
                view = new be3(context, krdVar);
                break;
            case 11:
                ze8 ze8Var = new ze8(context, krdVar);
                ze8Var.c.setVisibility(8);
                view = ze8Var;
                break;
            case 12:
                view = new sy3(context, krdVar);
                break;
            case 13:
                View wybVar = new wyb(context, krdVar);
                qsd.h(ord.b5, krdVar, wybVar);
                view = wybVar;
                break;
            case 14:
                view = new lq0(context, krdVar);
                break;
            case 15:
                r0c r0cVar = new r0c(context, krdVar);
                r0cVar.setHeight(50);
                view = r0cVar;
                break;
            case 16:
                view = new ua4(context, krdVar);
                break;
            case 17:
                view = new keb(context, krdVar);
                break;
            case 18:
                fib fibVar = new fib(context);
                String M0 = qo6.M0(2131747401, null);
                boolean z = fibVar.c == -1;
                fibVar.c = -1;
                ip ipVar = fibVar.a;
                ipVar.c(M0, z, true);
                int i3 = ord.i6;
                ord.t0(i3);
                qsd.U(ipVar, i3, null);
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                ImageView imageView = fibVar.b;
                qsd.s(imageView, i3, null, mode);
                if (z) {
                    imageView.animate().rotation(0.0f).setDuration(340L).setInterpolator(d93.h);
                } else {
                    imageView.setRotation(0.0f);
                }
                fibVar.d = false;
                fibVar.setWillNotDraw(true);
                view = fibVar;
                break;
            default:
                view = new nr5(context, krdVar);
                break;
        }
        return qz6.h(view, view, -1, -2);
    }
}
