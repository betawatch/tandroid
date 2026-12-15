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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class tn0 extends oa {
    public final yxb d;
    public dg9 f;
    public bp0 h;
    public bp0 n;
    public ul5 r;
    public bp0 s;
    public TLRPC.Chat w;
    public ArrayList e = new ArrayList();
    public final HashMap x = new HashMap();

    public tn0(yxb yxbVar) {
        this.d = yxbVar;
        ah2 ah2Var = new ah2(this, (byte) 5);
        zl7 a0 = zl7.a0(dlc.t0);
        a0.a.b(new d40(a0, ah2Var, (byte) 9));
    }

    @Override // cg9
    public final boolean D(eh9 eh9Var) {
        int i = eh9Var.f;
        return i == 2 || i == 11 || i == 8 || i == 10 || i == 15 || i == 12 || i == 17 || i == 18;
    }

    public final int F(TLRPC.Chat chat) {
        Integer num;
        int i;
        TLRPC.ChatFull N0 = lj7.s1(dlc.t0).N0(chat.id);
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

    @Override // ig9
    public final int b() {
        return this.e.size();
    }

    @Override // ig9
    public final int d(int i) {
        return ((sn0) this.e.get(i)).a;
    }

    @Override // ig9
    public final void t(eh9 eh9Var, int i) {
        int i2 = eh9Var.f;
        View view = eh9Var.a;
        sn0 sn0Var = (sn0) this.e.get(i);
        if (i2 == 0) {
            ul5 ul5Var = (ul5) view;
            this.r = ul5Var;
            ul5Var.setBoostViaGifsText(this.w);
            this.r.setStars(sn0Var.g);
            return;
        }
        if (i2 == 2) {
            yo0 yo0Var = (yo0) view;
            byte b = sn0Var.l;
            int i3 = sn0Var.i;
            TLRPC.User user = (TLRPC.User) sn0Var.f;
            boolean z = sn0Var.b;
            mf0 mf0Var = yo0Var.c;
            yxb yxbVar = yo0Var.a;
            og0 og0Var = yo0Var.d;
            vva vvaVar = yo0Var.e;
            ad0 ad0Var = yo0Var.b;
            boolean z2 = yo0Var.s == b;
            yo0Var.s = b;
            if (b == 0) {
                og0Var.k(hi6.M0(2131753528, null));
                yo0Var.setSubtitle(hi6.M0(2131753154, null));
                ezb.W(vvaVar, cyb.l5, yxbVar);
                ad0Var.f(16);
                ad0Var.h(-15292942, -15630089);
                yo0Var.setDivider(true);
                ezb.Z(yo0Var, yo0Var.getContext(), R.drawable.greydivider_bottom, cyb.V6);
            } else if (b == 1) {
                og0Var.k(hi6.M0(2131753580, null));
                if (i3 == 1 && user != null) {
                    yo0Var.setSubtitle(yo0Var.e(o40.f(vvaVar, rlc.r(user), false, null, 0)));
                } else if (i3 > 0) {
                    yo0Var.setSubtitle(yo0Var.e(hi6.G(i3, "Recipient", new Object[0])));
                } else {
                    yo0Var.setSubtitle(yo0Var.e(hi6.M0(2131753272, null)));
                }
                ezb.W(vvaVar, cyb.h5, yxbVar);
                ad0Var.f(6);
                ad0Var.h(-3905294, -6923014);
                yo0Var.setDivider(false);
                ezb.Z(yo0Var, yo0Var.getContext(), R.drawable.greydivider_top, cyb.V6);
            } else if (b == 2) {
                og0Var.k(hi6.M0(2131753319, null));
                if (i3 == 1 && user != null) {
                    yo0Var.setSubtitle(yo0Var.e(o40.f(vvaVar, rlc.r(user), false, null, 0)));
                } else if (i3 > 0) {
                    yo0Var.setSubtitle(yo0Var.e(hi6.G(i3, "Recipient", new Object[0])));
                } else {
                    yo0Var.setSubtitle(yo0Var.e(hi6.M0(2131753154, null)));
                }
                ezb.W(vvaVar, cyb.h5, yxbVar);
                ad0Var.f(25);
                ad0Var.h(-3905294, -6923014);
                yo0Var.setDivider(true);
                ezb.Z(yo0Var, yo0Var.getContext(), R.drawable.greydivider_bottom, cyb.V6);
            } else if (b == 3) {
                og0Var.k(wub.b(hi6.M0(2131753244, null)));
                yo0Var.setSubtitle(hi6.M0(2131753154, null));
                ezb.W(vvaVar, cyb.l5, yxbVar);
                ad0Var.f(26);
                ad0Var.h(-146917, -625593);
                yo0Var.setDivider(false);
                ezb.Z(yo0Var, yo0Var.getContext(), R.drawable.greydivider_top, cyb.V6);
            }
            yo0Var.f.a(z, z2);
            mf0Var.setImageDrawable(ad0Var);
            mf0Var.setRoundRadius(bm.M(20.0f));
            return;
        }
        if (i2 == 5) {
            twa twaVar = (twa) view;
            List list = sn0Var.k;
            int i4 = sn0Var.i;
            twaVar.getClass();
            String[] strArr = new String[list.size()];
            for (int i5 = 0; i5 < list.size(); i5++) {
                strArr[i5] = String.valueOf((Integer) list.get(i5));
            }
            twaVar.a.b(i4, null, strArr);
            twaVar.setCallBack(this.h);
            return;
        }
        if (i2 == 6) {
            ((vl5) view).setText(sn0Var.c);
            return;
        }
        if (i2 == 7) {
            lvb lvbVar = (lvb) view;
            lvbVar.setText(sn0Var.c);
            lvbVar.setBackground(sn0Var.g);
            return;
        }
        switch (i2) {
            case 9:
                ha2 ha2Var = (ha2) view;
                TLRPC.InputPeer inputPeer = sn0Var.d;
                if (inputPeer == null) {
                    TLRPC.Chat chat = sn0Var.e;
                    ha2Var.f(chat, sn0Var.i, sn0Var.g, F(chat));
                } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                    TLRPC.Chat M0 = lj7.s1(dlc.t0).M0(Long.valueOf(inputPeer.chat_id));
                    ha2Var.f(M0, sn0Var.i, sn0Var.g, F(M0));
                } else if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                    TLRPC.Chat M02 = lj7.s1(dlc.t0).M0(Long.valueOf(inputPeer.channel_id));
                    ha2Var.f(M02, sn0Var.i, sn0Var.g, F(M02));
                }
                ha2Var.setChatDeleteListener(this.n);
                break;
            case 10:
                ((zb3) view).setDate(sn0Var.h);
                break;
            case 11:
                y68 y68Var = (y68) view;
                byte b2 = sn0Var.l;
                boolean z3 = sn0Var.b;
                boolean z4 = sn0Var.g;
                List list2 = (List) sn0Var.f;
                TLRPC.Chat chat2 = this.w;
                og0 og0Var2 = y68Var.d;
                y68Var.s = b2;
                boolean V = bf2.V(chat2);
                if (b2 == 0) {
                    og0Var2.k(hi6.a0(null, null, V ? 2131753585 : 2131753586, new Object[0]));
                } else if (b2 == 1) {
                    og0Var2.k(hi6.a0(null, null, V ? 2131753323 : 2131753324, new Object[0]));
                }
                y68Var.f.a(z3, false);
                y68Var.setDivider(z4);
                ezb.W(y68Var.e, cyb.h5, y68Var.a);
                if (list2.size() == 0) {
                    y68Var.setSubtitle(y68Var.e(hi6.M0(2131753509, null)));
                    break;
                } else if (list2.size() <= 3) {
                    if (list2.size() == 1) {
                        y68Var.setSubtitle(y68Var.e(hi6.a0("BoostingFromAllCountries1", null, 2131753508, ((TLRPC.TL_help_country) list2.get(0)).default_name)));
                        break;
                    } else if (list2.size() == 2) {
                        y68Var.setSubtitle(y68Var.e(hi6.a0("BoostingFromAllCountries2", null, 2131753507, ((TLRPC.TL_help_country) list2.get(0)).default_name, ((TLRPC.TL_help_country) list2.get(1)).default_name)));
                        break;
                    } else {
                        y68Var.setSubtitle(y68Var.e(hi6.a0("BoostingFromAllCountries3", null, 2131753506, ((TLRPC.TL_help_country) list2.get(0)).default_name, ((TLRPC.TL_help_country) list2.get(1)).default_name, ((TLRPC.TL_help_country) list2.get(2)).default_name)));
                        break;
                    }
                } else {
                    y68Var.setSubtitle(y68Var.e(hi6.G(list2.size(), "BoostingFromCountriesCount", new Object[0])));
                    break;
                }
            case 12:
                cv3 cv3Var = (cv3) view;
                TLObject tLObject = sn0Var.m;
                int i6 = sn0Var.i;
                int i7 = sn0Var.j;
                long j = sn0Var.h;
                CharSequence charSequence = sn0Var.c;
                boolean z5 = sn0Var.g;
                boolean z6 = sn0Var.b;
                cv3Var.w = tLObject;
                og0 og0Var3 = cv3Var.d;
                if (i6 >= 12) {
                    og0Var3.k(hi6.G(1, "Years", new Object[0]));
                } else {
                    og0Var3.k(hi6.G(i6, "Months", new Object[0]));
                }
                StringBuilder sb = new StringBuilder();
                sb.append(mj0.h().e(i7 > 0 ? j / i7 : j, charSequence.toString()));
                sb.append(" x ");
                sb.append(i7);
                cv3Var.setSubtitle(sb.toString());
                vva vvaVar2 = cv3Var.s;
                mj0 h = mj0.h();
                if (i7 <= 0) {
                    j = 0;
                }
                vvaVar2.l(h.e(j, charSequence.toString()), false);
                cv3Var.setDivider(z5);
                cv3Var.f.a(z6, false);
                break;
            case 13:
                vob vobVar = (vob) view;
                vobVar.setText(sn0Var.c);
                int i8 = sn0Var.i;
                jo joVar = vobVar.r;
                String G = i8 > 0 ? hi6.G(i8, "BoostingBoostsCountTitle", Integer.valueOf(i8)) : "";
                joVar.a();
                joVar.c(G, true, true);
                break;
            case 14:
                ((zo0) view).setGiveaway((TL_stories.PrepaidGiveaway) sn0Var.f);
                break;
            case 15:
                pqb pqbVar = (pqb) view;
                CharSequence charSequence2 = sn0Var.c;
                boolean z7 = sn0Var.b;
                boolean z8 = sn0Var.g;
                pqbVar.L = sn0Var.l;
                pqbVar.f(charSequence2, z7, z8);
                break;
            case 16:
                y64 y64Var = (y64) view;
                y64Var.setCount(sn0Var.i);
                y64Var.setAfterTextChangedListener(this.s);
                break;
            case 17:
                w4b w4bVar = (w4b) view;
                TLObject tLObject2 = sn0Var.m;
                TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption = tLObject2 != null ? (TL_stars.TL_starsGiveawayOption) tLObject2 : null;
                int i9 = sn0Var.i;
                long j2 = sn0Var.h;
                boolean z9 = sn0Var.b;
                TextView textView = w4bVar.f;
                jo joVar2 = w4bVar.e;
                boolean z10 = w4bVar.r == tL_starsGiveawayOption;
                w4bVar.a.a(z9, z10);
                w4bVar.r = tL_starsGiveawayOption;
                if (z10) {
                    joVar2.a();
                }
                jo joVar3 = w4bVar.d;
                if (tL_starsGiveawayOption == null) {
                    joVar3.c(w4bVar.h, false, true);
                    joVar2.c(w4bVar.n, z10, true);
                    textView.setText("");
                } else {
                    joVar3.c(hi6.H(' ', "GiveawayStars", (int) tL_starsGiveawayOption.stars), false, true);
                    joVar2.c(hi6.H(',', "BoostingStarOptionPerUser", (int) j2), z10, true);
                    textView.setText(mj0.h().e(tL_starsGiveawayOption.amount, tL_starsGiveawayOption.currency));
                }
                int i10 = i9 + 1;
                w4bVar.s = i10;
                if (!z10) {
                    w4bVar.w.e(true, i10);
                }
                w4bVar.invalidate();
                break;
        }
    }

    @Override // ig9
    public final eh9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = viewGroup.getContext();
        yxb yxbVar = this.d;
        switch (i) {
            case 2:
                view = new yo0(context, yxbVar);
                break;
            case 3:
                view = new View(context);
                break;
            case 4:
                int i2 = cyb.U6;
                View zlaVar = new zla(context, cyb.u0(i2, yxbVar), 0);
                ezb.h(i2, yxbVar, zlaVar);
                view = zlaVar;
                break;
            case 5:
                view = new twa(context, yxbVar);
                break;
            case 6:
                View vl5Var = new vl5(context, cyb.F6, 21, 15, 3, false, false, this.d);
                ezb.h(cyb.b5, yxbVar, vl5Var);
                view = vl5Var;
                break;
            case 7:
                view = new lvb(context, yxbVar);
                break;
            case 8:
                view = new ra(context, yxbVar);
                break;
            case 9:
                view = new ha2(context, yxbVar);
                break;
            case 10:
                view = new zb3(context, yxbVar);
                break;
            case 11:
                y68 y68Var = new y68(context, yxbVar);
                y68Var.c.setVisibility(8);
                view = y68Var;
                break;
            case 12:
                view = new cv3(context, yxbVar);
                break;
            case 13:
                View vobVar = new vob(context, yxbVar);
                ezb.h(cyb.b5, yxbVar, vobVar);
                view = vobVar;
                break;
            case 14:
                view = new zo0(context, yxbVar);
                break;
            case 15:
                pqb pqbVar = new pqb(context, yxbVar);
                pqbVar.setHeight(50);
                view = pqbVar;
                break;
            case 16:
                view = new y64(context, yxbVar);
                break;
            case 17:
                view = new w4b(context, yxbVar);
                break;
            case 18:
                r8b r8bVar = new r8b(context);
                String M0 = hi6.M0(2131747478, null);
                boolean z = r8bVar.c == -1;
                r8bVar.c = -1;
                jo joVar = r8bVar.a;
                joVar.c(M0, z, true);
                int i3 = cyb.i6;
                cyb.t0(i3);
                ezb.U(joVar, i3, null);
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                ImageView imageView = r8bVar.b;
                ezb.s(imageView, i3, null, mode);
                if (z) {
                    imageView.animate().rotation(0.0f).setDuration(340L).setInterpolator(f73.h);
                } else {
                    imageView.setRotation(0.0f);
                }
                r8bVar.d = false;
                r8bVar.setWillNotDraw(true);
                view = r8bVar;
                break;
            default:
                view = new ul5(context, yxbVar);
                break;
        }
        return d37.h(view, view, -1, -2);
    }
}
