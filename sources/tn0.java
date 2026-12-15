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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class tn0 extends oa {
    public final cyb d;
    public gg9 f;
    public bp0 h;
    public bp0 n;
    public xl5 r;
    public bp0 s;
    public TLRPC.Chat w;
    public ArrayList e = new ArrayList();
    public final HashMap x = new HashMap();

    public tn0(cyb cybVar) {
        this.d = cybVar;
        ah2 ah2Var = new ah2(this, (byte) 5);
        cm7 a0 = cm7.a0(ilc.t0);
        a0.a.b(new d40(a0, ah2Var, (byte) 9));
    }

    @Override // fg9
    public final boolean D(hh9 hh9Var) {
        int i = hh9Var.f;
        return i == 2 || i == 11 || i == 8 || i == 10 || i == 15 || i == 12 || i == 17 || i == 18;
    }

    public final int F(TLRPC.Chat chat) {
        Integer num;
        int i;
        TLRPC.ChatFull N0 = oj7.s1(ilc.t0).N0(chat.id);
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

    @Override // lg9
    public final int b() {
        return this.e.size();
    }

    @Override // lg9
    public final int d(int i) {
        return ((sn0) this.e.get(i)).a;
    }

    @Override // lg9
    public final void t(hh9 hh9Var, int i) {
        int i2 = hh9Var.f;
        View view = hh9Var.a;
        sn0 sn0Var = (sn0) this.e.get(i);
        if (i2 == 0) {
            xl5 xl5Var = (xl5) view;
            this.r = xl5Var;
            xl5Var.setBoostViaGifsText(this.w);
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
            cyb cybVar = yo0Var.a;
            og0 og0Var = yo0Var.d;
            yva yvaVar = yo0Var.e;
            ad0 ad0Var = yo0Var.b;
            boolean z2 = yo0Var.s == b;
            yo0Var.s = b;
            if (b == 0) {
                og0Var.k(ki6.M0(2131753528, null));
                yo0Var.setSubtitle(ki6.M0(2131753154, null));
                izb.W(yvaVar, gyb.l5, cybVar);
                ad0Var.f(16);
                ad0Var.h(-15292942, -15630089);
                yo0Var.setDivider(true);
                izb.Z(yo0Var, yo0Var.getContext(), R.drawable.greydivider_bottom, gyb.V6);
            } else if (b == 1) {
                og0Var.k(ki6.M0(2131753580, null));
                if (i3 == 1 && user != null) {
                    yo0Var.setSubtitle(yo0Var.e(o40.f(yvaVar, wlc.r(user), false, null, 0)));
                } else if (i3 > 0) {
                    yo0Var.setSubtitle(yo0Var.e(ki6.G(i3, "Recipient", new Object[0])));
                } else {
                    yo0Var.setSubtitle(yo0Var.e(ki6.M0(2131753272, null)));
                }
                izb.W(yvaVar, gyb.h5, cybVar);
                ad0Var.f(6);
                ad0Var.h(-3905294, -6923014);
                yo0Var.setDivider(false);
                izb.Z(yo0Var, yo0Var.getContext(), R.drawable.greydivider_top, gyb.V6);
            } else if (b == 2) {
                og0Var.k(ki6.M0(2131753319, null));
                if (i3 == 1 && user != null) {
                    yo0Var.setSubtitle(yo0Var.e(o40.f(yvaVar, wlc.r(user), false, null, 0)));
                } else if (i3 > 0) {
                    yo0Var.setSubtitle(yo0Var.e(ki6.G(i3, "Recipient", new Object[0])));
                } else {
                    yo0Var.setSubtitle(yo0Var.e(ki6.M0(2131753154, null)));
                }
                izb.W(yvaVar, gyb.h5, cybVar);
                ad0Var.f(25);
                ad0Var.h(-3905294, -6923014);
                yo0Var.setDivider(true);
                izb.Z(yo0Var, yo0Var.getContext(), R.drawable.greydivider_bottom, gyb.V6);
            } else if (b == 3) {
                og0Var.k(avb.b(ki6.M0(2131753244, null)));
                yo0Var.setSubtitle(ki6.M0(2131753154, null));
                izb.W(yvaVar, gyb.l5, cybVar);
                ad0Var.f(26);
                ad0Var.h(-146917, -625593);
                yo0Var.setDivider(false);
                izb.Z(yo0Var, yo0Var.getContext(), R.drawable.greydivider_top, gyb.V6);
            }
            yo0Var.f.a(z, z2);
            mf0Var.setImageDrawable(ad0Var);
            mf0Var.setRoundRadius(bm.M(20.0f));
            return;
        }
        if (i2 == 5) {
            wwa wwaVar = (wwa) view;
            List list = sn0Var.k;
            int i4 = sn0Var.i;
            wwaVar.getClass();
            String[] strArr = new String[list.size()];
            for (int i5 = 0; i5 < list.size(); i5++) {
                strArr[i5] = String.valueOf((Integer) list.get(i5));
            }
            wwaVar.a.b(i4, null, strArr);
            wwaVar.setCallBack(this.h);
            return;
        }
        if (i2 == 6) {
            ((yl5) view).setText(sn0Var.c);
            return;
        }
        if (i2 == 7) {
            pvb pvbVar = (pvb) view;
            pvbVar.setText(sn0Var.c);
            pvbVar.setBackground(sn0Var.g);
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
                    TLRPC.Chat M0 = oj7.s1(ilc.t0).M0(Long.valueOf(inputPeer.chat_id));
                    ha2Var.f(M0, sn0Var.i, sn0Var.g, F(M0));
                } else if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                    TLRPC.Chat M02 = oj7.s1(ilc.t0).M0(Long.valueOf(inputPeer.channel_id));
                    ha2Var.f(M02, sn0Var.i, sn0Var.g, F(M02));
                }
                ha2Var.setChatDeleteListener(this.n);
                break;
            case 10:
                ((zb3) view).setDate(sn0Var.h);
                break;
            case 11:
                b78 b78Var = (b78) view;
                byte b2 = sn0Var.l;
                boolean z3 = sn0Var.b;
                boolean z4 = sn0Var.g;
                List list2 = (List) sn0Var.f;
                TLRPC.Chat chat2 = this.w;
                og0 og0Var2 = b78Var.d;
                b78Var.s = b2;
                boolean V = bf2.V(chat2);
                if (b2 == 0) {
                    og0Var2.k(ki6.a0(null, null, V ? 2131753585 : 2131753586, new Object[0]));
                } else if (b2 == 1) {
                    og0Var2.k(ki6.a0(null, null, V ? 2131753323 : 2131753324, new Object[0]));
                }
                b78Var.f.a(z3, false);
                b78Var.setDivider(z4);
                izb.W(b78Var.e, gyb.h5, b78Var.a);
                if (list2.size() == 0) {
                    b78Var.setSubtitle(b78Var.e(ki6.M0(2131753509, null)));
                    break;
                } else if (list2.size() <= 3) {
                    if (list2.size() == 1) {
                        b78Var.setSubtitle(b78Var.e(ki6.a0("BoostingFromAllCountries1", null, 2131753508, ((TLRPC.TL_help_country) list2.get(0)).default_name)));
                        break;
                    } else if (list2.size() == 2) {
                        b78Var.setSubtitle(b78Var.e(ki6.a0("BoostingFromAllCountries2", null, 2131753507, ((TLRPC.TL_help_country) list2.get(0)).default_name, ((TLRPC.TL_help_country) list2.get(1)).default_name)));
                        break;
                    } else {
                        b78Var.setSubtitle(b78Var.e(ki6.a0("BoostingFromAllCountries3", null, 2131753506, ((TLRPC.TL_help_country) list2.get(0)).default_name, ((TLRPC.TL_help_country) list2.get(1)).default_name, ((TLRPC.TL_help_country) list2.get(2)).default_name)));
                        break;
                    }
                } else {
                    b78Var.setSubtitle(b78Var.e(ki6.G(list2.size(), "BoostingFromCountriesCount", new Object[0])));
                    break;
                }
            case 12:
                dv3 dv3Var = (dv3) view;
                TLObject tLObject = sn0Var.m;
                int i6 = sn0Var.i;
                int i7 = sn0Var.j;
                long j = sn0Var.h;
                CharSequence charSequence = sn0Var.c;
                boolean z5 = sn0Var.g;
                boolean z6 = sn0Var.b;
                dv3Var.w = tLObject;
                og0 og0Var3 = dv3Var.d;
                if (i6 >= 12) {
                    og0Var3.k(ki6.G(1, "Years", new Object[0]));
                } else {
                    og0Var3.k(ki6.G(i6, "Months", new Object[0]));
                }
                StringBuilder sb = new StringBuilder();
                sb.append(mj0.h().e(i7 > 0 ? j / i7 : j, charSequence.toString()));
                sb.append(" x ");
                sb.append(i7);
                dv3Var.setSubtitle(sb.toString());
                yva yvaVar2 = dv3Var.s;
                mj0 h = mj0.h();
                if (i7 <= 0) {
                    j = 0;
                }
                yvaVar2.l(h.e(j, charSequence.toString()), false);
                dv3Var.setDivider(z5);
                dv3Var.f.a(z6, false);
                break;
            case 13:
                apb apbVar = (apb) view;
                apbVar.setText(sn0Var.c);
                int i8 = sn0Var.i;
                jo joVar = apbVar.r;
                String G = i8 > 0 ? ki6.G(i8, "BoostingBoostsCountTitle", Integer.valueOf(i8)) : "";
                joVar.a();
                joVar.c(G, true, true);
                break;
            case 14:
                ((zo0) view).setGiveaway((TL_stories.PrepaidGiveaway) sn0Var.f);
                break;
            case 15:
                vqb vqbVar = (vqb) view;
                CharSequence charSequence2 = sn0Var.c;
                boolean z7 = sn0Var.b;
                boolean z8 = sn0Var.g;
                vqbVar.L = sn0Var.l;
                vqbVar.f(charSequence2, z7, z8);
                break;
            case 16:
                z64 z64Var = (z64) view;
                z64Var.setCount(sn0Var.i);
                z64Var.setAfterTextChangedListener(this.s);
                break;
            case 17:
                z4b z4bVar = (z4b) view;
                TLObject tLObject2 = sn0Var.m;
                TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption = tLObject2 != null ? (TL_stars.TL_starsGiveawayOption) tLObject2 : null;
                int i9 = sn0Var.i;
                long j2 = sn0Var.h;
                boolean z9 = sn0Var.b;
                TextView textView = z4bVar.f;
                jo joVar2 = z4bVar.e;
                boolean z10 = z4bVar.r == tL_starsGiveawayOption;
                z4bVar.a.a(z9, z10);
                z4bVar.r = tL_starsGiveawayOption;
                if (z10) {
                    joVar2.a();
                }
                jo joVar3 = z4bVar.d;
                if (tL_starsGiveawayOption == null) {
                    joVar3.c(z4bVar.h, false, true);
                    joVar2.c(z4bVar.n, z10, true);
                    textView.setText("");
                } else {
                    joVar3.c(ki6.H(' ', "GiveawayStars", (int) tL_starsGiveawayOption.stars), false, true);
                    joVar2.c(ki6.H(',', "BoostingStarOptionPerUser", (int) j2), z10, true);
                    textView.setText(mj0.h().e(tL_starsGiveawayOption.amount, tL_starsGiveawayOption.currency));
                }
                int i10 = i9 + 1;
                z4bVar.s = i10;
                if (!z10) {
                    z4bVar.w.e(true, i10);
                }
                z4bVar.invalidate();
                break;
        }
    }

    @Override // lg9
    public final hh9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = viewGroup.getContext();
        cyb cybVar = this.d;
        switch (i) {
            case 2:
                view = new yo0(context, cybVar);
                break;
            case 3:
                view = new View(context);
                break;
            case 4:
                int i2 = gyb.U6;
                View cmaVar = new cma(context, gyb.u0(i2, cybVar), 0);
                izb.h(i2, cybVar, cmaVar);
                view = cmaVar;
                break;
            case 5:
                view = new wwa(context, cybVar);
                break;
            case 6:
                View yl5Var = new yl5(context, gyb.F6, 21, 15, 3, false, false, this.d);
                izb.h(gyb.b5, cybVar, yl5Var);
                view = yl5Var;
                break;
            case 7:
                view = new pvb(context, cybVar);
                break;
            case 8:
                view = new ra(context, cybVar);
                break;
            case 9:
                view = new ha2(context, cybVar);
                break;
            case 10:
                view = new zb3(context, cybVar);
                break;
            case 11:
                b78 b78Var = new b78(context, cybVar);
                b78Var.c.setVisibility(8);
                view = b78Var;
                break;
            case 12:
                view = new dv3(context, cybVar);
                break;
            case 13:
                View apbVar = new apb(context, cybVar);
                izb.h(gyb.b5, cybVar, apbVar);
                view = apbVar;
                break;
            case 14:
                view = new zo0(context, cybVar);
                break;
            case 15:
                vqb vqbVar = new vqb(context, cybVar);
                vqbVar.setHeight(50);
                view = vqbVar;
                break;
            case 16:
                view = new z64(context, cybVar);
                break;
            case 17:
                view = new z4b(context, cybVar);
                break;
            case 18:
                v8b v8bVar = new v8b(context);
                String M0 = ki6.M0(2131747478, null);
                boolean z = v8bVar.c == -1;
                v8bVar.c = -1;
                jo joVar = v8bVar.a;
                joVar.c(M0, z, true);
                int i3 = gyb.i6;
                gyb.t0(i3);
                izb.U(joVar, i3, null);
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                ImageView imageView = v8bVar.b;
                izb.s(imageView, i3, null, mode);
                if (z) {
                    imageView.animate().rotation(0.0f).setDuration(340L).setInterpolator(f73.h);
                } else {
                    imageView.setRotation(0.0f);
                }
                v8bVar.d = false;
                v8bVar.setWillNotDraw(true);
                view = v8bVar;
                break;
            default:
                view = new xl5(context, cybVar);
                break;
        }
        return g37.h(view, view, -1, -2);
    }
}
