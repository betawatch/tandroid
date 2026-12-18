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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ko0 extends oa {
    public final f6c d;
    public bn9 f;
    public rp0 h;
    public rp0 n;
    public pq5 r;
    public rp0 s;
    public TLRPC.Chat w;
    public ArrayList e = new ArrayList();
    public final HashMap x = new HashMap();

    public ko0(f6c f6cVar) {
        this.d = f6cVar;
        di2 di2Var = new di2(this, (byte) 4);
        sr7 a0 = sr7.a0(ztc.w0);
        a0.a.b(new n40(a0, di2Var, (byte) 10));
    }

    @Override // an9
    public final boolean D(co9 co9Var) {
        int i = co9Var.f;
        return i == 2 || i == 11 || i == 8 || i == 10 || i == 15 || i == 12 || i == 17 || i == 18;
    }

    public final int F(TLRPC.Chat chat) {
        Integer num;
        int i;
        TLRPC.ChatFull N0 = ep7.s1(ztc.w0).N0(chat.id);
        if (N0 != null && (i = N0.participants_count) > 0) {
            return i;
        }
        HashMap hashMap = this.x;
        return (hashMap.isEmpty() || (num = (Integer) hashMap.get(Long.valueOf(chat.id))) == null) ? chat.participants_count : num.intValue();
    }

    public final void G() {
        for (int i = 0; i < this.e.size(); i++) {
            if (((jo0) this.e.get(i)).a == 7) {
                g(i);
            }
        }
    }

    @Override // gn9
    public final int b() {
        return this.e.size();
    }

    @Override // gn9
    public final int d(int i) {
        return ((jo0) this.e.get(i)).a;
    }

    @Override // gn9
    public final void t(co9 co9Var, int i) {
        int i2 = co9Var.f;
        View view = co9Var.a;
        jo0 jo0Var = (jo0) this.e.get(i);
        if (i2 == 0) {
            pq5 pq5Var = (pq5) view;
            this.r = pq5Var;
            pq5Var.setBoostViaGifsText(this.w);
            this.r.setStars(jo0Var.g);
            return;
        }
        if (i2 == 2) {
            op0 op0Var = (op0) view;
            byte b = jo0Var.l;
            int i3 = jo0Var.i;
            TLRPC.User user = (TLRPC.User) jo0Var.f;
            boolean z = jo0Var.b;
            xf0 xf0Var = op0Var.c;
            f6c f6cVar = op0Var.a;
            zg0 zg0Var = op0Var.d;
            t3b t3bVar = op0Var.e;
            ld0 ld0Var = op0Var.b;
            boolean z2 = op0Var.s == b;
            op0Var.s = b;
            if (b == 0) {
                zg0Var.k(on6.M0(2131753528, null));
                op0Var.setSubtitle(on6.M0(2131753154, null));
                m7c.W(t3bVar, j6c.l5, f6cVar);
                ld0Var.f(16);
                ld0Var.h(-15292942, -15630089);
                op0Var.setDivider(true);
                m7c.Z(op0Var, op0Var.getContext(), R.drawable.greydivider_bottom, j6c.V6);
            } else if (b == 1) {
                zg0Var.k(on6.M0(2131753580, null));
                if (i3 == 1 && user != null) {
                    op0Var.setSubtitle(op0Var.e(y40.f(t3bVar, muc.r(user), false, null, 0)));
                } else if (i3 > 0) {
                    op0Var.setSubtitle(op0Var.e(on6.G(i3, "Recipient", new Object[0])));
                } else {
                    op0Var.setSubtitle(op0Var.e(on6.M0(2131753272, null)));
                }
                m7c.W(t3bVar, j6c.h5, f6cVar);
                ld0Var.f(6);
                ld0Var.h(-3905294, -6923014);
                op0Var.setDivider(false);
                m7c.Z(op0Var, op0Var.getContext(), R.drawable.greydivider_top, j6c.V6);
            } else if (b == 2) {
                zg0Var.k(on6.M0(2131753319, null));
                if (i3 == 1 && user != null) {
                    op0Var.setSubtitle(op0Var.e(y40.f(t3bVar, muc.r(user), false, null, 0)));
                } else if (i3 > 0) {
                    op0Var.setSubtitle(op0Var.e(on6.G(i3, "Recipient", new Object[0])));
                } else {
                    op0Var.setSubtitle(op0Var.e(on6.M0(2131753154, null)));
                }
                m7c.W(t3bVar, j6c.h5, f6cVar);
                ld0Var.f(25);
                ld0Var.h(-3905294, -6923014);
                op0Var.setDivider(true);
                m7c.Z(op0Var, op0Var.getContext(), R.drawable.greydivider_bottom, j6c.V6);
            } else if (b == 3) {
                zg0Var.k(b3c.b(on6.M0(2131753244, null)));
                op0Var.setSubtitle(on6.M0(2131753154, null));
                m7c.W(t3bVar, j6c.l5, f6cVar);
                ld0Var.f(26);
                ld0Var.h(-146917, -625593);
                op0Var.setDivider(false);
                m7c.Z(op0Var, op0Var.getContext(), R.drawable.greydivider_top, j6c.V6);
            }
            op0Var.f.a(z, z2);
            xf0Var.setImageDrawable(ld0Var);
            xf0Var.setRoundRadius(cm.M(20.0f));
            return;
        }
        if (i2 == 5) {
            s4b s4bVar = (s4b) view;
            List list = jo0Var.k;
            int i4 = jo0Var.i;
            s4bVar.getClass();
            String[] strArr = new String[list.size()];
            for (int i5 = 0; i5 < list.size(); i5++) {
                strArr[i5] = String.valueOf((Integer) list.get(i5));
            }
            s4bVar.a.b(i4, null, strArr);
            s4bVar.setCallBack(this.h);
            return;
        }
        if (i2 == 6) {
            ((qq5) view).setText(jo0Var.c);
            return;
        }
        if (i2 == 7) {
            q3c q3cVar = (q3c) view;
            q3cVar.setText(jo0Var.c);
            q3cVar.setBackground(jo0Var.g);
            return;
        }
        switch (i2) {
            case 9:
                kb2 kb2Var = (kb2) view;
                TLRPC.InputPeer inputPeer = jo0Var.d;
                if (inputPeer == null) {
                    TLRPC.Chat chat = jo0Var.e;
                    kb2Var.f(chat, jo0Var.i, jo0Var.g, F(chat));
                } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                    TLRPC.Chat M0 = ep7.s1(ztc.w0).M0(Long.valueOf(inputPeer.chat_id));
                    kb2Var.f(M0, jo0Var.i, jo0Var.g, F(M0));
                } else if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                    TLRPC.Chat M02 = ep7.s1(ztc.w0).M0(Long.valueOf(inputPeer.channel_id));
                    kb2Var.f(M02, jo0Var.i, jo0Var.g, F(M02));
                }
                kb2Var.setChatDeleteListener(this.n);
                break;
            case 10:
                ((fd3) view).setDate(jo0Var.h);
                break;
            case 11:
                pd8 pd8Var = (pd8) view;
                byte b2 = jo0Var.l;
                boolean z3 = jo0Var.b;
                boolean z4 = jo0Var.g;
                List list2 = (List) jo0Var.f;
                TLRPC.Chat chat2 = this.w;
                zg0 zg0Var2 = pd8Var.d;
                pd8Var.s = b2;
                boolean V = dg2.V(chat2);
                if (b2 == 0) {
                    zg0Var2.k(on6.a0(null, null, V ? 2131753585 : 2131753586, new Object[0]));
                } else if (b2 == 1) {
                    zg0Var2.k(on6.a0(null, null, V ? 2131753323 : 2131753324, new Object[0]));
                }
                pd8Var.f.a(z3, false);
                pd8Var.setDivider(z4);
                m7c.W(pd8Var.e, j6c.h5, pd8Var.a);
                if (list2.size() == 0) {
                    pd8Var.setSubtitle(pd8Var.e(on6.M0(2131753509, null)));
                    break;
                } else if (list2.size() <= 3) {
                    if (list2.size() == 1) {
                        pd8Var.setSubtitle(pd8Var.e(on6.a0("BoostingFromAllCountries1", null, 2131753508, ((TLRPC.TL_help_country) list2.get(0)).default_name)));
                        break;
                    } else if (list2.size() == 2) {
                        pd8Var.setSubtitle(pd8Var.e(on6.a0("BoostingFromAllCountries2", null, 2131753507, ((TLRPC.TL_help_country) list2.get(0)).default_name, ((TLRPC.TL_help_country) list2.get(1)).default_name)));
                        break;
                    } else {
                        pd8Var.setSubtitle(pd8Var.e(on6.a0("BoostingFromAllCountries3", null, 2131753506, ((TLRPC.TL_help_country) list2.get(0)).default_name, ((TLRPC.TL_help_country) list2.get(1)).default_name, ((TLRPC.TL_help_country) list2.get(2)).default_name)));
                        break;
                    }
                } else {
                    pd8Var.setSubtitle(pd8Var.e(on6.G(list2.size(), "BoostingFromCountriesCount", new Object[0])));
                    break;
                }
            case 12:
                qx3 qx3Var = (qx3) view;
                TLObject tLObject = jo0Var.m;
                int i6 = jo0Var.i;
                int i7 = jo0Var.j;
                long j = jo0Var.h;
                CharSequence charSequence = jo0Var.c;
                boolean z5 = jo0Var.g;
                boolean z6 = jo0Var.b;
                qx3Var.w = tLObject;
                zg0 zg0Var3 = qx3Var.d;
                if (i6 >= 12) {
                    zg0Var3.k(on6.G(1, "Years", new Object[0]));
                } else {
                    zg0Var3.k(on6.G(i6, "Months", new Object[0]));
                }
                StringBuilder sb = new StringBuilder();
                sb.append(yj0.h().e(i7 > 0 ? j / i7 : j, charSequence.toString()));
                sb.append(" x ");
                sb.append(i7);
                qx3Var.setSubtitle(sb.toString());
                t3b t3bVar2 = qx3Var.s;
                yj0 h = yj0.h();
                if (i7 <= 0) {
                    j = 0;
                }
                t3bVar2.l(h.e(j, charSequence.toString()), false);
                qx3Var.setDivider(z5);
                qx3Var.f.a(z6, false);
                break;
            case 13:
                axb axbVar = (axb) view;
                axbVar.setText(jo0Var.c);
                int i8 = jo0Var.i;
                ko koVar = axbVar.r;
                String G = i8 > 0 ? on6.G(i8, "BoostingBoostsCountTitle", Integer.valueOf(i8)) : "";
                koVar.a();
                koVar.c(G, true, true);
                break;
            case 14:
                ((pp0) view).setGiveaway((TL_stories.PrepaidGiveaway) jo0Var.f);
                break;
            case 15:
                wyb wybVar = (wyb) view;
                CharSequence charSequence2 = jo0Var.c;
                boolean z7 = jo0Var.b;
                boolean z8 = jo0Var.g;
                wybVar.O = jo0Var.l;
                wybVar.f(charSequence2, z7, z8);
                break;
            case 16:
                t94 t94Var = (t94) view;
                t94Var.setCount(jo0Var.i);
                t94Var.setAfterTextChangedListener(this.s);
                break;
            case 17:
                tcb tcbVar = (tcb) view;
                TLObject tLObject2 = jo0Var.m;
                TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption = tLObject2 != null ? (TL_stars.TL_starsGiveawayOption) tLObject2 : null;
                int i9 = jo0Var.i;
                long j2 = jo0Var.h;
                boolean z9 = jo0Var.b;
                TextView textView = tcbVar.f;
                ko koVar2 = tcbVar.e;
                boolean z10 = tcbVar.r == tL_starsGiveawayOption;
                tcbVar.a.a(z9, z10);
                tcbVar.r = tL_starsGiveawayOption;
                if (z10) {
                    koVar2.a();
                }
                ko koVar3 = tcbVar.d;
                if (tL_starsGiveawayOption == null) {
                    koVar3.c(tcbVar.h, false, true);
                    koVar2.c(tcbVar.n, z10, true);
                    textView.setText("");
                } else {
                    koVar3.c(on6.H(' ', "GiveawayStars", (int) tL_starsGiveawayOption.stars), false, true);
                    koVar2.c(on6.H(',', "BoostingStarOptionPerUser", (int) j2), z10, true);
                    textView.setText(yj0.h().e(tL_starsGiveawayOption.amount, tL_starsGiveawayOption.currency));
                }
                int i10 = i9 + 1;
                tcbVar.s = i10;
                if (!z10) {
                    tcbVar.w.e(true, i10);
                }
                tcbVar.invalidate();
                break;
        }
    }

    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = viewGroup.getContext();
        f6c f6cVar = this.d;
        switch (i) {
            case 2:
                view = new op0(context, f6cVar);
                break;
            case 3:
                view = new View(context);
                break;
            case 4:
                int i2 = j6c.U6;
                View auaVar = new aua(context, j6c.u0(i2, f6cVar), 0);
                m7c.h(i2, f6cVar, auaVar);
                view = auaVar;
                break;
            case 5:
                view = new s4b(context, f6cVar);
                break;
            case 6:
                View qq5Var = new qq5(context, j6c.F6, 21, 15, 3, false, false, this.d);
                m7c.h(j6c.b5, f6cVar, qq5Var);
                view = qq5Var;
                break;
            case 7:
                view = new q3c(context, f6cVar);
                break;
            case 8:
                view = new ra(context, f6cVar);
                break;
            case 9:
                view = new kb2(context, f6cVar);
                break;
            case 10:
                view = new fd3(context, f6cVar);
                break;
            case 11:
                pd8 pd8Var = new pd8(context, f6cVar);
                pd8Var.c.setVisibility(8);
                view = pd8Var;
                break;
            case 12:
                view = new qx3(context, f6cVar);
                break;
            case 13:
                View axbVar = new axb(context, f6cVar);
                m7c.h(j6c.b5, f6cVar, axbVar);
                view = axbVar;
                break;
            case 14:
                view = new pp0(context, f6cVar);
                break;
            case 15:
                wyb wybVar = new wyb(context, f6cVar);
                wybVar.setHeight(50);
                view = wybVar;
                break;
            case 16:
                view = new t94(context, f6cVar);
                break;
            case 17:
                view = new tcb(context, f6cVar);
                break;
            case 18:
                ogb ogbVar = new ogb(context);
                String M0 = on6.M0(2131747442, null);
                boolean z = ogbVar.c == -1;
                ogbVar.c = -1;
                ko koVar = ogbVar.a;
                koVar.c(M0, z, true);
                int i3 = j6c.i6;
                j6c.t0(i3);
                m7c.U(koVar, i3, null);
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                ImageView imageView = ogbVar.b;
                m7c.s(imageView, i3, null, mode);
                if (z) {
                    imageView.animate().rotation(0.0f).setDuration(340L).setInterpolator(i83.h);
                } else {
                    imageView.setRotation(0.0f);
                }
                ogbVar.d = false;
                ogbVar.setWillNotDraw(true);
                view = ogbVar;
                break;
            default:
                view = new pq5(context, f6cVar);
                break;
        }
        return ny6.g(view, view, -1, -2);
    }
}
