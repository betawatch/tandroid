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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class nn0 extends na {
    public final nvb d;
    public ce9 f;
    public vo0 h;
    public vo0 n;
    public uj5 r;
    public vo0 s;
    public TLRPC.Chat w;
    public ArrayList e = new ArrayList();
    public final HashMap x = new HashMap();

    public nn0(nvb nvbVar) {
        this.d = nvbVar;
        og2 og2Var = new og2(this, (byte) 5);
        gk7 a0 = gk7.a0(uic.t0);
        a0.a.b(new c40(a0, og2Var, (byte) 8));
    }

    @Override // be9
    public final boolean D(ef9 ef9Var) {
        int i = ef9Var.f;
        return i == 2 || i == 11 || i == 8 || i == 10 || i == 15 || i == 12 || i == 17 || i == 18;
    }

    public final int F(TLRPC.Chat chat) {
        Integer num;
        int i;
        TLRPC.ChatFull N0 = qh7.s1(uic.t0).N0(chat.id);
        if (N0 != null && (i = N0.participants_count) > 0) {
            return i;
        }
        HashMap hashMap = this.x;
        return (hashMap.isEmpty() || (num = (Integer) hashMap.get(Long.valueOf(chat.id))) == null) ? chat.participants_count : num.intValue();
    }

    public final void G() {
        for (int i = 0; i < this.e.size(); i++) {
            if (((mn0) this.e.get(i)).a == 7) {
                g(i);
            }
        }
    }

    @Override // ie9
    public final int b() {
        return this.e.size();
    }

    @Override // ie9
    public final int d(int i) {
        return ((mn0) this.e.get(i)).a;
    }

    @Override // ie9
    public final void t(ef9 ef9Var, int i) {
        int i2 = ef9Var.f;
        View view = ef9Var.a;
        mn0 mn0Var = (mn0) this.e.get(i);
        if (i2 == 0) {
            uj5 uj5Var = (uj5) view;
            this.r = uj5Var;
            uj5Var.setBoostViaGifsText(this.w);
            this.r.setStars(mn0Var.g);
            return;
        }
        if (i2 == 2) {
            so0 so0Var = (so0) view;
            byte b = mn0Var.l;
            int i3 = mn0Var.i;
            TLRPC.User user = (TLRPC.User) mn0Var.f;
            boolean z = mn0Var.b;
            gf0 gf0Var = so0Var.c;
            nvb nvbVar = so0Var.a;
            ig0 ig0Var = so0Var.d;
            tta ttaVar = so0Var.e;
            uc0 uc0Var = so0Var.b;
            boolean z2 = so0Var.s == b;
            so0Var.s = b;
            if (b == 0) {
                ig0Var.k(fg6.M0(2131753527, null));
                so0Var.setSubtitle(fg6.M0(2131753153, null));
                qwb.W(ttaVar, svb.r5, nvbVar);
                uc0Var.f(16);
                uc0Var.h(-15292942, -15630089);
                so0Var.setDivider(true);
                qwb.Z(so0Var, so0Var.getContext(), R.drawable.greydivider_bottom, svb.b7);
            } else if (b == 1) {
                ig0Var.k(fg6.M0(2131753579, null));
                if (i3 == 1 && user != null) {
                    so0Var.setSubtitle(so0Var.e(f10.f(ttaVar, ijc.r(user), false, null, 0)));
                } else if (i3 > 0) {
                    so0Var.setSubtitle(so0Var.e(fg6.G(i3, "Recipient", new Object[0])));
                } else {
                    so0Var.setSubtitle(so0Var.e(fg6.M0(2131753271, null)));
                }
                qwb.W(ttaVar, svb.n5, nvbVar);
                uc0Var.f(6);
                uc0Var.h(-3905294, -6923014);
                so0Var.setDivider(false);
                qwb.Z(so0Var, so0Var.getContext(), R.drawable.greydivider_top, svb.b7);
            } else if (b == 2) {
                ig0Var.k(fg6.M0(2131753318, null));
                if (i3 == 1 && user != null) {
                    so0Var.setSubtitle(so0Var.e(f10.f(ttaVar, ijc.r(user), false, null, 0)));
                } else if (i3 > 0) {
                    so0Var.setSubtitle(so0Var.e(fg6.G(i3, "Recipient", new Object[0])));
                } else {
                    so0Var.setSubtitle(so0Var.e(fg6.M0(2131753153, null)));
                }
                qwb.W(ttaVar, svb.n5, nvbVar);
                uc0Var.f(25);
                uc0Var.h(-3905294, -6923014);
                so0Var.setDivider(true);
                qwb.Z(so0Var, so0Var.getContext(), R.drawable.greydivider_bottom, svb.b7);
            } else if (b == 3) {
                ig0Var.k(ksb.b(fg6.M0(2131753243, null)));
                so0Var.setSubtitle(fg6.M0(2131753153, null));
                qwb.W(ttaVar, svb.r5, nvbVar);
                uc0Var.f(26);
                uc0Var.h(-146917, -625593);
                so0Var.setDivider(false);
                qwb.Z(so0Var, so0Var.getContext(), R.drawable.greydivider_top, svb.b7);
            }
            so0Var.f.a(z, z2);
            gf0Var.setImageDrawable(uc0Var);
            gf0Var.setRoundRadius(ul.M(20.0f));
            return;
        }
        if (i2 == 5) {
            rua ruaVar = (rua) view;
            List list = mn0Var.k;
            int i4 = mn0Var.i;
            ruaVar.getClass();
            String[] strArr = new String[list.size()];
            for (int i5 = 0; i5 < list.size(); i5++) {
                strArr[i5] = String.valueOf((Integer) list.get(i5));
            }
            ruaVar.a.b(i4, null, strArr);
            ruaVar.setCallBack(this.h);
            return;
        }
        if (i2 == 6) {
            ((vj5) view).setText(mn0Var.c);
            return;
        }
        if (i2 == 7) {
            zsb zsbVar = (zsb) view;
            zsbVar.setText(mn0Var.c);
            zsbVar.setBackground(mn0Var.g);
            return;
        }
        switch (i2) {
            case 9:
                ca2 ca2Var = (ca2) view;
                TLRPC.InputPeer inputPeer = mn0Var.d;
                if (inputPeer == null) {
                    TLRPC.Chat chat = mn0Var.e;
                    ca2Var.f(chat, mn0Var.i, mn0Var.g, F(chat));
                } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                    TLRPC.Chat M0 = qh7.s1(uic.t0).M0(Long.valueOf(inputPeer.chat_id));
                    ca2Var.f(M0, mn0Var.i, mn0Var.g, F(M0));
                } else if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                    TLRPC.Chat M02 = qh7.s1(uic.t0).M0(Long.valueOf(inputPeer.channel_id));
                    ca2Var.f(M02, mn0Var.i, mn0Var.g, F(M02));
                }
                ca2Var.setChatDeleteListener(this.n);
                break;
            case 10:
                ((ib3) view).setDate(mn0Var.h);
                break;
            case 11:
                x48 x48Var = (x48) view;
                byte b2 = mn0Var.l;
                boolean z3 = mn0Var.b;
                boolean z4 = mn0Var.g;
                List list2 = (List) mn0Var.f;
                TLRPC.Chat chat2 = this.w;
                ig0 ig0Var2 = x48Var.d;
                x48Var.s = b2;
                boolean V = se2.V(chat2);
                if (b2 == 0) {
                    ig0Var2.k(fg6.a0(null, null, V ? 2131753584 : 2131753585, new Object[0]));
                } else if (b2 == 1) {
                    ig0Var2.k(fg6.a0(null, null, V ? 2131753322 : 2131753323, new Object[0]));
                }
                x48Var.f.a(z3, false);
                x48Var.setDivider(z4);
                qwb.W(x48Var.e, svb.n5, x48Var.a);
                if (list2.size() == 0) {
                    x48Var.setSubtitle(x48Var.e(fg6.M0(2131753508, null)));
                    break;
                } else if (list2.size() <= 3) {
                    if (list2.size() == 1) {
                        x48Var.setSubtitle(x48Var.e(fg6.a0("BoostingFromAllCountries1", null, 2131753507, ((TLRPC.TL_help_country) list2.get(0)).default_name)));
                        break;
                    } else if (list2.size() == 2) {
                        x48Var.setSubtitle(x48Var.e(fg6.a0("BoostingFromAllCountries2", null, 2131753506, ((TLRPC.TL_help_country) list2.get(0)).default_name, ((TLRPC.TL_help_country) list2.get(1)).default_name)));
                        break;
                    } else {
                        x48Var.setSubtitle(x48Var.e(fg6.a0("BoostingFromAllCountries3", null, 2131753505, ((TLRPC.TL_help_country) list2.get(0)).default_name, ((TLRPC.TL_help_country) list2.get(1)).default_name, ((TLRPC.TL_help_country) list2.get(2)).default_name)));
                        break;
                    }
                } else {
                    x48Var.setSubtitle(x48Var.e(fg6.G(list2.size(), "BoostingFromCountriesCount", new Object[0])));
                    break;
                }
            case 12:
                ku3 ku3Var = (ku3) view;
                TLObject tLObject = mn0Var.m;
                int i6 = mn0Var.i;
                int i7 = mn0Var.j;
                long j = mn0Var.h;
                CharSequence charSequence = mn0Var.c;
                boolean z5 = mn0Var.g;
                boolean z6 = mn0Var.b;
                ku3Var.w = tLObject;
                ig0 ig0Var3 = ku3Var.d;
                if (i6 >= 12) {
                    ig0Var3.k(fg6.G(1, "Years", new Object[0]));
                } else {
                    ig0Var3.k(fg6.G(i6, "Months", new Object[0]));
                }
                StringBuilder sb = new StringBuilder();
                sb.append(gj0.h().e(i7 > 0 ? j / i7 : j, charSequence.toString()));
                sb.append(" x ");
                sb.append(i7);
                ku3Var.setSubtitle(sb.toString());
                tta ttaVar2 = ku3Var.s;
                gj0 h = gj0.h();
                if (i7 <= 0) {
                    j = 0;
                }
                ttaVar2.l(h.e(j, charSequence.toString()), false);
                ku3Var.setDivider(z5);
                ku3Var.f.a(z6, false);
                break;
            case 13:
                lmb lmbVar = (lmb) view;
                lmbVar.setText(mn0Var.c);
                int i8 = mn0Var.i;
                ao aoVar = lmbVar.r;
                String G = i8 > 0 ? fg6.G(i8, "BoostingBoostsCountTitle", Integer.valueOf(i8)) : "";
                aoVar.a();
                aoVar.c(G, true, true);
                break;
            case 14:
                ((to0) view).setGiveaway((TL_stories.PrepaidGiveaway) mn0Var.f);
                break;
            case 15:
                fob fobVar = (fob) view;
                CharSequence charSequence2 = mn0Var.c;
                boolean z7 = mn0Var.b;
                boolean z8 = mn0Var.g;
                fobVar.L = mn0Var.l;
                fobVar.f(charSequence2, z7, z8);
                break;
            case 16:
                f64 f64Var = (f64) view;
                f64Var.setCount(mn0Var.i);
                f64Var.setAfterTextChangedListener(this.s);
                break;
            case 17:
                q2b q2bVar = (q2b) view;
                TLObject tLObject2 = mn0Var.m;
                TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption = tLObject2 != null ? (TL_stars.TL_starsGiveawayOption) tLObject2 : null;
                int i9 = mn0Var.i;
                long j2 = mn0Var.h;
                boolean z9 = mn0Var.b;
                TextView textView = q2bVar.f;
                ao aoVar2 = q2bVar.e;
                boolean z10 = q2bVar.r == tL_starsGiveawayOption;
                q2bVar.a.a(z9, z10);
                q2bVar.r = tL_starsGiveawayOption;
                if (z10) {
                    aoVar2.a();
                }
                ao aoVar3 = q2bVar.d;
                if (tL_starsGiveawayOption == null) {
                    aoVar3.c(q2bVar.h, false, true);
                    aoVar2.c(q2bVar.n, z10, true);
                    textView.setText("");
                } else {
                    aoVar3.c(fg6.H(' ', "GiveawayStars", (int) tL_starsGiveawayOption.stars), false, true);
                    aoVar2.c(fg6.H(',', "BoostingStarOptionPerUser", (int) j2), z10, true);
                    textView.setText(gj0.h().e(tL_starsGiveawayOption.amount, tL_starsGiveawayOption.currency));
                }
                int i10 = i9 + 1;
                q2bVar.s = i10;
                if (!z10) {
                    q2bVar.w.e(true, i10);
                }
                q2bVar.invalidate();
                break;
        }
    }

    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = viewGroup.getContext();
        nvb nvbVar = this.d;
        switch (i) {
            case 2:
                view = new so0(context, nvbVar);
                break;
            case 3:
                view = new View(context);
                break;
            case 4:
                int i2 = svb.a7;
                View xjaVar = new xja(context, svb.w0(i2, nvbVar), 0);
                qwb.h(i2, nvbVar, xjaVar);
                view = xjaVar;
                break;
            case 5:
                view = new rua(context, nvbVar);
                break;
            case 6:
                View vj5Var = new vj5(context, svb.L6, 21, 15, 3, false, false, this.d);
                qwb.h(svb.h5, nvbVar, vj5Var);
                view = vj5Var;
                break;
            case 7:
                view = new zsb(context, nvbVar);
                break;
            case 8:
                view = new qa(context, nvbVar);
                break;
            case 9:
                view = new ca2(context, nvbVar);
                break;
            case 10:
                view = new ib3(context, nvbVar);
                break;
            case 11:
                x48 x48Var = new x48(context, nvbVar);
                x48Var.c.setVisibility(8);
                view = x48Var;
                break;
            case 12:
                view = new ku3(context, nvbVar);
                break;
            case 13:
                View lmbVar = new lmb(context, nvbVar);
                qwb.h(svb.h5, nvbVar, lmbVar);
                view = lmbVar;
                break;
            case 14:
                view = new to0(context, nvbVar);
                break;
            case 15:
                fob fobVar = new fob(context, nvbVar);
                fobVar.setHeight(50);
                view = fobVar;
                break;
            case 16:
                view = new f64(context, nvbVar);
                break;
            case 17:
                view = new q2b(context, nvbVar);
                break;
            case 18:
                k6b k6bVar = new k6b(context);
                String M0 = fg6.M0(2131747511, null);
                boolean z = k6bVar.c == -1;
                k6bVar.c = -1;
                ao aoVar = k6bVar.a;
                aoVar.c(M0, z, true);
                int i3 = svb.o6;
                svb.v0(i3);
                qwb.U(aoVar, i3, null);
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                ImageView imageView = k6bVar.b;
                qwb.s(imageView, i3, null, mode);
                if (z) {
                    imageView.animate().rotation(0.0f).setDuration(340L).setInterpolator(n63.h);
                } else {
                    imageView.setRotation(0.0f);
                }
                k6bVar.d = false;
                k6bVar.setWillNotDraw(true);
                view = k6bVar;
                break;
            default:
                view = new uj5(context, nvbVar);
                break;
        }
        return ez6.h(view, view, -1, -2);
    }
}
