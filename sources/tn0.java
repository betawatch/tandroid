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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class tn0 extends oa {
    public final ayb d;
    public eg9 f;
    public bp0 h;
    public bp0 n;
    public vl5 r;
    public bp0 s;
    public TLRPC.Chat w;
    public ArrayList e = new ArrayList();
    public final HashMap x = new HashMap();

    public tn0(ayb aybVar) {
        this.d = aybVar;
        ah2 ah2Var = new ah2(this, (byte) 5);
        am7 a0 = am7.a0(glc.t0);
        a0.a.b(new d40(a0, ah2Var, (byte) 9));
    }

    @Override // dg9
    public final boolean D(fh9 fh9Var) {
        int i = fh9Var.f;
        return i == 2 || i == 11 || i == 8 || i == 10 || i == 15 || i == 12 || i == 17 || i == 18;
    }

    public final int F(TLRPC.Chat chat) {
        Integer num;
        int i;
        TLRPC.ChatFull N0 = mj7.s1(glc.t0).N0(chat.id);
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

    @Override // jg9
    public final int b() {
        return this.e.size();
    }

    @Override // jg9
    public final int d(int i) {
        return ((sn0) this.e.get(i)).a;
    }

    @Override // jg9
    public final void t(fh9 fh9Var, int i) {
        int i2 = fh9Var.f;
        View view = fh9Var.a;
        sn0 sn0Var = (sn0) this.e.get(i);
        if (i2 == 0) {
            vl5 vl5Var = (vl5) view;
            this.r = vl5Var;
            vl5Var.setBoostViaGifsText(this.w);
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
            ayb aybVar = yo0Var.a;
            og0 og0Var = yo0Var.d;
            wva wvaVar = yo0Var.e;
            ad0 ad0Var = yo0Var.b;
            boolean z2 = yo0Var.s == b;
            yo0Var.s = b;
            if (b == 0) {
                og0Var.k(ii6.M0(2131753528, null));
                yo0Var.setSubtitle(ii6.M0(2131753154, null));
                gzb.W(wvaVar, eyb.l5, aybVar);
                ad0Var.f(16);
                ad0Var.h(-15292942, -15630089);
                yo0Var.setDivider(true);
                gzb.Z(yo0Var, yo0Var.getContext(), R.drawable.greydivider_bottom, eyb.V6);
            } else if (b == 1) {
                og0Var.k(ii6.M0(2131753580, null));
                if (i3 == 1 && user != null) {
                    yo0Var.setSubtitle(yo0Var.e(o40.f(wvaVar, tlc.r(user), false, null, 0)));
                } else if (i3 > 0) {
                    yo0Var.setSubtitle(yo0Var.e(ii6.G(i3, "Recipient", new Object[0])));
                } else {
                    yo0Var.setSubtitle(yo0Var.e(ii6.M0(2131753272, null)));
                }
                gzb.W(wvaVar, eyb.h5, aybVar);
                ad0Var.f(6);
                ad0Var.h(-3905294, -6923014);
                yo0Var.setDivider(false);
                gzb.Z(yo0Var, yo0Var.getContext(), R.drawable.greydivider_top, eyb.V6);
            } else if (b == 2) {
                og0Var.k(ii6.M0(2131753319, null));
                if (i3 == 1 && user != null) {
                    yo0Var.setSubtitle(yo0Var.e(o40.f(wvaVar, tlc.r(user), false, null, 0)));
                } else if (i3 > 0) {
                    yo0Var.setSubtitle(yo0Var.e(ii6.G(i3, "Recipient", new Object[0])));
                } else {
                    yo0Var.setSubtitle(yo0Var.e(ii6.M0(2131753154, null)));
                }
                gzb.W(wvaVar, eyb.h5, aybVar);
                ad0Var.f(25);
                ad0Var.h(-3905294, -6923014);
                yo0Var.setDivider(true);
                gzb.Z(yo0Var, yo0Var.getContext(), R.drawable.greydivider_bottom, eyb.V6);
            } else if (b == 3) {
                og0Var.k(yub.b(ii6.M0(2131753244, null)));
                yo0Var.setSubtitle(ii6.M0(2131753154, null));
                gzb.W(wvaVar, eyb.l5, aybVar);
                ad0Var.f(26);
                ad0Var.h(-146917, -625593);
                yo0Var.setDivider(false);
                gzb.Z(yo0Var, yo0Var.getContext(), R.drawable.greydivider_top, eyb.V6);
            }
            yo0Var.f.a(z, z2);
            mf0Var.setImageDrawable(ad0Var);
            mf0Var.setRoundRadius(bm.M(20.0f));
            return;
        }
        if (i2 == 5) {
            uwa uwaVar = (uwa) view;
            List list = sn0Var.k;
            int i4 = sn0Var.i;
            uwaVar.getClass();
            String[] strArr = new String[list.size()];
            for (int i5 = 0; i5 < list.size(); i5++) {
                strArr[i5] = String.valueOf((Integer) list.get(i5));
            }
            uwaVar.a.b(i4, null, strArr);
            uwaVar.setCallBack(this.h);
            return;
        }
        if (i2 == 6) {
            ((wl5) view).setText(sn0Var.c);
            return;
        }
        if (i2 == 7) {
            nvb nvbVar = (nvb) view;
            nvbVar.setText(sn0Var.c);
            nvbVar.setBackground(sn0Var.g);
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
                    TLRPC.Chat M0 = mj7.s1(glc.t0).M0(Long.valueOf(inputPeer.chat_id));
                    ha2Var.f(M0, sn0Var.i, sn0Var.g, F(M0));
                } else if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                    TLRPC.Chat M02 = mj7.s1(glc.t0).M0(Long.valueOf(inputPeer.channel_id));
                    ha2Var.f(M02, sn0Var.i, sn0Var.g, F(M02));
                }
                ha2Var.setChatDeleteListener(this.n);
                break;
            case 10:
                ((zb3) view).setDate(sn0Var.h);
                break;
            case 11:
                z68 z68Var = (z68) view;
                byte b2 = sn0Var.l;
                boolean z3 = sn0Var.b;
                boolean z4 = sn0Var.g;
                List list2 = (List) sn0Var.f;
                TLRPC.Chat chat2 = this.w;
                og0 og0Var2 = z68Var.d;
                z68Var.s = b2;
                boolean V = bf2.V(chat2);
                if (b2 == 0) {
                    og0Var2.k(ii6.a0(null, null, V ? 2131753585 : 2131753586, new Object[0]));
                } else if (b2 == 1) {
                    og0Var2.k(ii6.a0(null, null, V ? 2131753323 : 2131753324, new Object[0]));
                }
                z68Var.f.a(z3, false);
                z68Var.setDivider(z4);
                gzb.W(z68Var.e, eyb.h5, z68Var.a);
                if (list2.size() == 0) {
                    z68Var.setSubtitle(z68Var.e(ii6.M0(2131753509, null)));
                    break;
                } else if (list2.size() <= 3) {
                    if (list2.size() == 1) {
                        z68Var.setSubtitle(z68Var.e(ii6.a0("BoostingFromAllCountries1", null, 2131753508, ((TLRPC.TL_help_country) list2.get(0)).default_name)));
                        break;
                    } else if (list2.size() == 2) {
                        z68Var.setSubtitle(z68Var.e(ii6.a0("BoostingFromAllCountries2", null, 2131753507, ((TLRPC.TL_help_country) list2.get(0)).default_name, ((TLRPC.TL_help_country) list2.get(1)).default_name)));
                        break;
                    } else {
                        z68Var.setSubtitle(z68Var.e(ii6.a0("BoostingFromAllCountries3", null, 2131753506, ((TLRPC.TL_help_country) list2.get(0)).default_name, ((TLRPC.TL_help_country) list2.get(1)).default_name, ((TLRPC.TL_help_country) list2.get(2)).default_name)));
                        break;
                    }
                } else {
                    z68Var.setSubtitle(z68Var.e(ii6.G(list2.size(), "BoostingFromCountriesCount", new Object[0])));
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
                    og0Var3.k(ii6.G(1, "Years", new Object[0]));
                } else {
                    og0Var3.k(ii6.G(i6, "Months", new Object[0]));
                }
                StringBuilder sb = new StringBuilder();
                sb.append(mj0.h().e(i7 > 0 ? j / i7 : j, charSequence.toString()));
                sb.append(" x ");
                sb.append(i7);
                dv3Var.setSubtitle(sb.toString());
                wva wvaVar2 = dv3Var.s;
                mj0 h = mj0.h();
                if (i7 <= 0) {
                    j = 0;
                }
                wvaVar2.l(h.e(j, charSequence.toString()), false);
                dv3Var.setDivider(z5);
                dv3Var.f.a(z6, false);
                break;
            case 13:
                yob yobVar = (yob) view;
                yobVar.setText(sn0Var.c);
                int i8 = sn0Var.i;
                jo joVar = yobVar.r;
                String G = i8 > 0 ? ii6.G(i8, "BoostingBoostsCountTitle", Integer.valueOf(i8)) : "";
                joVar.a();
                joVar.c(G, true, true);
                break;
            case 14:
                ((zo0) view).setGiveaway((TL_stories.PrepaidGiveaway) sn0Var.f);
                break;
            case 15:
                tqb tqbVar = (tqb) view;
                CharSequence charSequence2 = sn0Var.c;
                boolean z7 = sn0Var.b;
                boolean z8 = sn0Var.g;
                tqbVar.L = sn0Var.l;
                tqbVar.f(charSequence2, z7, z8);
                break;
            case 16:
                z64 z64Var = (z64) view;
                z64Var.setCount(sn0Var.i);
                z64Var.setAfterTextChangedListener(this.s);
                break;
            case 17:
                x4b x4bVar = (x4b) view;
                TLObject tLObject2 = sn0Var.m;
                TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption = tLObject2 != null ? (TL_stars.TL_starsGiveawayOption) tLObject2 : null;
                int i9 = sn0Var.i;
                long j2 = sn0Var.h;
                boolean z9 = sn0Var.b;
                TextView textView = x4bVar.f;
                jo joVar2 = x4bVar.e;
                boolean z10 = x4bVar.r == tL_starsGiveawayOption;
                x4bVar.a.a(z9, z10);
                x4bVar.r = tL_starsGiveawayOption;
                if (z10) {
                    joVar2.a();
                }
                jo joVar3 = x4bVar.d;
                if (tL_starsGiveawayOption == null) {
                    joVar3.c(x4bVar.h, false, true);
                    joVar2.c(x4bVar.n, z10, true);
                    textView.setText("");
                } else {
                    joVar3.c(ii6.H(' ', "GiveawayStars", (int) tL_starsGiveawayOption.stars), false, true);
                    joVar2.c(ii6.H(',', "BoostingStarOptionPerUser", (int) j2), z10, true);
                    textView.setText(mj0.h().e(tL_starsGiveawayOption.amount, tL_starsGiveawayOption.currency));
                }
                int i10 = i9 + 1;
                x4bVar.s = i10;
                if (!z10) {
                    x4bVar.w.e(true, i10);
                }
                x4bVar.invalidate();
                break;
        }
    }

    @Override // jg9
    public final fh9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = viewGroup.getContext();
        ayb aybVar = this.d;
        switch (i) {
            case 2:
                view = new yo0(context, aybVar);
                break;
            case 3:
                view = new View(context);
                break;
            case 4:
                int i2 = eyb.U6;
                View amaVar = new ama(context, eyb.u0(i2, aybVar), 0);
                gzb.h(i2, aybVar, amaVar);
                view = amaVar;
                break;
            case 5:
                view = new uwa(context, aybVar);
                break;
            case 6:
                View wl5Var = new wl5(context, eyb.F6, 21, 15, 3, false, false, this.d);
                gzb.h(eyb.b5, aybVar, wl5Var);
                view = wl5Var;
                break;
            case 7:
                view = new nvb(context, aybVar);
                break;
            case 8:
                view = new ra(context, aybVar);
                break;
            case 9:
                view = new ha2(context, aybVar);
                break;
            case 10:
                view = new zb3(context, aybVar);
                break;
            case 11:
                z68 z68Var = new z68(context, aybVar);
                z68Var.c.setVisibility(8);
                view = z68Var;
                break;
            case 12:
                view = new dv3(context, aybVar);
                break;
            case 13:
                View yobVar = new yob(context, aybVar);
                gzb.h(eyb.b5, aybVar, yobVar);
                view = yobVar;
                break;
            case 14:
                view = new zo0(context, aybVar);
                break;
            case 15:
                tqb tqbVar = new tqb(context, aybVar);
                tqbVar.setHeight(50);
                view = tqbVar;
                break;
            case 16:
                view = new z64(context, aybVar);
                break;
            case 17:
                view = new x4b(context, aybVar);
                break;
            case 18:
                s8b s8bVar = new s8b(context);
                String M0 = ii6.M0(2131747478, null);
                boolean z = s8bVar.c == -1;
                s8bVar.c = -1;
                jo joVar = s8bVar.a;
                joVar.c(M0, z, true);
                int i3 = eyb.i6;
                eyb.t0(i3);
                gzb.U(joVar, i3, null);
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                ImageView imageView = s8bVar.b;
                gzb.s(imageView, i3, null, mode);
                if (z) {
                    imageView.animate().rotation(0.0f).setDuration(340L).setInterpolator(f73.h);
                } else {
                    imageView.setRotation(0.0f);
                }
                s8bVar.d = false;
                s8bVar.setWillNotDraw(true);
                view = s8bVar;
                break;
            default:
                view = new vl5(context, aybVar);
                break;
        }
        return e37.h(view, view, -1, -2);
    }
}
