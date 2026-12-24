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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class kp0 extends oa {
    public final h8c d;
    public uo9 f;
    public rq0 h;
    public rq0 n;
    public wr5 r;
    public rq0 s;
    public TLRPC.Chat w;
    public ArrayList e = new ArrayList();
    public final HashMap x = new HashMap();

    public kp0(h8c h8cVar) {
        this.d = h8cVar;
        hj2 hj2Var = new hj2(this, (byte) 4);
        et7 a0 = et7.a0(hwc.w0);
        a0.a.b(new a30(a0, hj2Var, (byte) 11));
    }

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        int i = vp9Var.f;
        return i == 2 || i == 11 || i == 8 || i == 10 || i == 15 || i == 12 || i == 17 || i == 18;
    }

    public final int F(TLRPC.Chat chat) {
        Integer num;
        int i;
        TLRPC.ChatFull O0 = pq7.v1(hwc.w0).O0(chat.id);
        if (O0 != null && (i = O0.participants_count) > 0) {
            return i;
        }
        HashMap hashMap = this.x;
        return (hashMap.isEmpty() || (num = (Integer) hashMap.get(Long.valueOf(chat.id))) == null) ? chat.participants_count : num.intValue();
    }

    public final void G() {
        for (int i = 0; i < this.e.size(); i++) {
            if (((jp0) this.e.get(i)).a == 7) {
                g(i);
            }
        }
    }

    @Override // zo9
    public final int b() {
        return this.e.size();
    }

    @Override // zo9
    public final int d(int i) {
        return ((jp0) this.e.get(i)).a;
    }

    @Override // zo9
    public final void t(vp9 vp9Var, int i) {
        int i2 = vp9Var.f;
        View view = vp9Var.a;
        jp0 jp0Var = (jp0) this.e.get(i);
        if (i2 == 0) {
            wr5 wr5Var = (wr5) view;
            this.r = wr5Var;
            wr5Var.setBoostViaGifsText(this.w);
            this.r.setStars(jp0Var.g);
            return;
        }
        if (i2 == 2) {
            oq0 oq0Var = (oq0) view;
            byte b = jp0Var.l;
            int i3 = jp0Var.i;
            TLRPC.User user = (TLRPC.User) jp0Var.f;
            boolean z = jp0Var.b;
            yg0 yg0Var = oq0Var.c;
            h8c h8cVar = oq0Var.a;
            ai0 ai0Var = oq0Var.d;
            p5b p5bVar = oq0Var.e;
            le0 le0Var = oq0Var.b;
            boolean z2 = oq0Var.s == b;
            oq0Var.s = b;
            if (b == 0) {
                ai0Var.k(xo6.M0(2131753496, null));
                oq0Var.setSubtitle(xo6.M0(2131753122, null));
                n9c.W(p5bVar, l8c.l5, h8cVar);
                le0Var.f(16);
                le0Var.h(-15292942, -15630089);
                oq0Var.setDivider(true);
                n9c.Z(oq0Var, oq0Var.getContext(), R.drawable.greydivider_bottom, l8c.V6);
            } else if (b == 1) {
                ai0Var.k(xo6.M0(2131753548, null));
                if (i3 == 1 && user != null) {
                    oq0Var.setSubtitle(oq0Var.e(y50.f(p5bVar, uwc.r(user), false, null, 0)));
                } else if (i3 > 0) {
                    oq0Var.setSubtitle(oq0Var.e(xo6.G(i3, "Recipient", new Object[0])));
                } else {
                    oq0Var.setSubtitle(oq0Var.e(xo6.M0(2131753240, null)));
                }
                n9c.W(p5bVar, l8c.h5, h8cVar);
                le0Var.f(6);
                le0Var.h(-3905294, -6923014);
                oq0Var.setDivider(false);
                n9c.Z(oq0Var, oq0Var.getContext(), R.drawable.greydivider_top, l8c.V6);
            } else if (b == 2) {
                ai0Var.k(xo6.M0(2131753287, null));
                if (i3 == 1 && user != null) {
                    oq0Var.setSubtitle(oq0Var.e(y50.f(p5bVar, uwc.r(user), false, null, 0)));
                } else if (i3 > 0) {
                    oq0Var.setSubtitle(oq0Var.e(xo6.G(i3, "Recipient", new Object[0])));
                } else {
                    oq0Var.setSubtitle(oq0Var.e(xo6.M0(2131753122, null)));
                }
                n9c.W(p5bVar, l8c.h5, h8cVar);
                le0Var.f(25);
                le0Var.h(-3905294, -6923014);
                oq0Var.setDivider(true);
                n9c.Z(oq0Var, oq0Var.getContext(), R.drawable.greydivider_bottom, l8c.V6);
            } else if (b == 3) {
                ai0Var.k(c5c.b(xo6.M0(2131753212, null)));
                oq0Var.setSubtitle(xo6.M0(2131753122, null));
                n9c.W(p5bVar, l8c.l5, h8cVar);
                le0Var.f(26);
                le0Var.h(-146917, -625593);
                oq0Var.setDivider(false);
                n9c.Z(oq0Var, oq0Var.getContext(), R.drawable.greydivider_top, l8c.V6);
            }
            oq0Var.f.a(z, z2);
            yg0Var.setImageDrawable(le0Var);
            yg0Var.setRoundRadius(cn.M(20.0f));
            return;
        }
        if (i2 == 5) {
            p6b p6bVar = (p6b) view;
            List list = jp0Var.k;
            int i4 = jp0Var.i;
            p6bVar.getClass();
            String[] strArr = new String[list.size()];
            for (int i5 = 0; i5 < list.size(); i5++) {
                strArr[i5] = String.valueOf((Integer) list.get(i5));
            }
            p6bVar.a.b(i4, null, strArr);
            p6bVar.setCallBack(this.h);
            return;
        }
        if (i2 == 6) {
            ((xr5) view).setText(jp0Var.c);
            return;
        }
        if (i2 == 7) {
            r5c r5cVar = (r5c) view;
            r5cVar.setText(jp0Var.c);
            r5cVar.setBackground(jp0Var.g);
            return;
        }
        switch (i2) {
            case 9:
                lc2 lc2Var = (lc2) view;
                TLRPC.InputPeer inputPeer = jp0Var.d;
                if (inputPeer == null) {
                    TLRPC.Chat chat = jp0Var.e;
                    lc2Var.f(chat, jp0Var.i, jp0Var.g, F(chat));
                } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                    TLRPC.Chat N0 = pq7.v1(hwc.w0).N0(Long.valueOf(inputPeer.chat_id));
                    lc2Var.f(N0, jp0Var.i, jp0Var.g, F(N0));
                } else if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                    TLRPC.Chat N02 = pq7.v1(hwc.w0).N0(Long.valueOf(inputPeer.channel_id));
                    lc2Var.f(N02, jp0Var.i, jp0Var.g, F(N02));
                }
                lc2Var.setChatDeleteListener(this.n);
                break;
            case 10:
                ((je3) view).setDate(jp0Var.h);
                break;
            case 11:
                ef8 ef8Var = (ef8) view;
                byte b2 = jp0Var.l;
                boolean z3 = jp0Var.b;
                boolean z4 = jp0Var.g;
                List list2 = (List) jp0Var.f;
                TLRPC.Chat chat2 = this.w;
                ai0 ai0Var2 = ef8Var.d;
                ef8Var.s = b2;
                boolean V = hh2.V(chat2);
                if (b2 == 0) {
                    ai0Var2.k(xo6.a0(null, null, V ? 2131753553 : 2131753554, new Object[0]));
                } else if (b2 == 1) {
                    ai0Var2.k(xo6.a0(null, null, V ? 2131753291 : 2131753292, new Object[0]));
                }
                ef8Var.f.a(z3, false);
                ef8Var.setDivider(z4);
                n9c.W(ef8Var.e, l8c.h5, ef8Var.a);
                if (list2.size() == 0) {
                    ef8Var.setSubtitle(ef8Var.e(xo6.M0(2131753477, null)));
                    break;
                } else if (list2.size() <= 3) {
                    if (list2.size() == 1) {
                        ef8Var.setSubtitle(ef8Var.e(xo6.a0("BoostingFromAllCountries1", null, 2131753476, ((TLRPC.TL_help_country) list2.get(0)).default_name)));
                        break;
                    } else if (list2.size() == 2) {
                        ef8Var.setSubtitle(ef8Var.e(xo6.a0("BoostingFromAllCountries2", null, 2131753475, ((TLRPC.TL_help_country) list2.get(0)).default_name, ((TLRPC.TL_help_country) list2.get(1)).default_name)));
                        break;
                    } else {
                        ef8Var.setSubtitle(ef8Var.e(xo6.a0("BoostingFromAllCountries3", null, 2131753474, ((TLRPC.TL_help_country) list2.get(0)).default_name, ((TLRPC.TL_help_country) list2.get(1)).default_name, ((TLRPC.TL_help_country) list2.get(2)).default_name)));
                        break;
                    }
                } else {
                    ef8Var.setSubtitle(ef8Var.e(xo6.G(list2.size(), "BoostingFromCountriesCount", new Object[0])));
                    break;
                }
            case 12:
                yy3 yy3Var = (yy3) view;
                TLObject tLObject = jp0Var.m;
                int i6 = jp0Var.i;
                int i7 = jp0Var.j;
                long j = jp0Var.h;
                CharSequence charSequence = jp0Var.c;
                boolean z5 = jp0Var.g;
                boolean z6 = jp0Var.b;
                yy3Var.w = tLObject;
                ai0 ai0Var3 = yy3Var.d;
                if (i6 >= 12) {
                    ai0Var3.k(xo6.G(1, "Years", new Object[0]));
                } else {
                    ai0Var3.k(xo6.G(i6, "Months", new Object[0]));
                }
                StringBuilder sb = new StringBuilder();
                sb.append(yk0.h().e(i7 > 0 ? j / i7 : j, charSequence.toString()));
                sb.append(" x ");
                sb.append(i7);
                yy3Var.setSubtitle(sb.toString());
                p5b p5bVar2 = yy3Var.s;
                yk0 h = yk0.h();
                if (i7 <= 0) {
                    j = 0;
                }
                p5bVar2.l(h.e(j, charSequence.toString()), false);
                yy3Var.setDivider(z5);
                yy3Var.f.a(z6, false);
                break;
            case 13:
                czb czbVar = (czb) view;
                czbVar.setText(jp0Var.c);
                int i8 = jp0Var.i;
                kp kpVar = czbVar.r;
                String G = i8 > 0 ? xo6.G(i8, "BoostingBoostsCountTitle", Integer.valueOf(i8)) : "";
                kpVar.a();
                kpVar.c(G, true, true);
                break;
            case 14:
                ((pq0) view).setGiveaway((TL_stories.PrepaidGiveaway) jp0Var.f);
                break;
            case 15:
                y0c y0cVar = (y0c) view;
                CharSequence charSequence2 = jp0Var.c;
                boolean z7 = jp0Var.b;
                boolean z8 = jp0Var.g;
                y0cVar.O = jp0Var.l;
                y0cVar.f(charSequence2, z7, z8);
                break;
            case 16:
                ab4 ab4Var = (ab4) view;
                ab4Var.setCount(jp0Var.i);
                ab4Var.setAfterTextChangedListener(this.s);
                break;
            case 17:
                qeb qebVar = (qeb) view;
                TLObject tLObject2 = jp0Var.m;
                TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption = tLObject2 != null ? (TL_stars.TL_starsGiveawayOption) tLObject2 : null;
                int i9 = jp0Var.i;
                long j2 = jp0Var.h;
                boolean z9 = jp0Var.b;
                TextView textView = qebVar.f;
                kp kpVar2 = qebVar.e;
                boolean z10 = qebVar.r == tL_starsGiveawayOption;
                qebVar.a.a(z9, z10);
                qebVar.r = tL_starsGiveawayOption;
                if (z10) {
                    kpVar2.a();
                }
                kp kpVar3 = qebVar.d;
                if (tL_starsGiveawayOption == null) {
                    kpVar3.c(qebVar.h, false, true);
                    kpVar2.c(qebVar.n, z10, true);
                    textView.setText("");
                } else {
                    kpVar3.c(xo6.H(' ', "GiveawayStars", (int) tL_starsGiveawayOption.stars), false, true);
                    kpVar2.c(xo6.H(',', "BoostingStarOptionPerUser", (int) j2), z10, true);
                    textView.setText(yk0.h().e(tL_starsGiveawayOption.amount, tL_starsGiveawayOption.currency));
                }
                int i10 = i9 + 1;
                qebVar.s = i10;
                if (!z10) {
                    qebVar.w.f(true, i10);
                }
                qebVar.invalidate();
                break;
        }
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = viewGroup.getContext();
        h8c h8cVar = this.d;
        switch (i) {
            case 2:
                view = new oq0(context, h8cVar);
                break;
            case 3:
                view = new View(context);
                break;
            case 4:
                int i2 = l8c.U6;
                View qvaVar = new qva(context, l8c.u0(i2, h8cVar), 0);
                n9c.h(i2, h8cVar, qvaVar);
                view = qvaVar;
                break;
            case 5:
                view = new p6b(context, h8cVar);
                break;
            case 6:
                View xr5Var = new xr5(context, l8c.F6, 21, 15, 3, false, false, this.d);
                n9c.h(l8c.b5, h8cVar, xr5Var);
                view = xr5Var;
                break;
            case 7:
                view = new r5c(context, h8cVar);
                break;
            case 8:
                view = new ra(context, h8cVar);
                break;
            case 9:
                view = new lc2(context, h8cVar);
                break;
            case 10:
                view = new je3(context, h8cVar);
                break;
            case 11:
                ef8 ef8Var = new ef8(context, h8cVar);
                ef8Var.c.setVisibility(8);
                view = ef8Var;
                break;
            case 12:
                view = new yy3(context, h8cVar);
                break;
            case 13:
                View czbVar = new czb(context, h8cVar);
                n9c.h(l8c.b5, h8cVar, czbVar);
                view = czbVar;
                break;
            case 14:
                view = new pq0(context, h8cVar);
                break;
            case 15:
                y0c y0cVar = new y0c(context, h8cVar);
                y0cVar.setHeight(50);
                view = y0cVar;
                break;
            case 16:
                view = new ab4(context, h8cVar);
                break;
            case 17:
                view = new qeb(context, h8cVar);
                break;
            case 18:
                lib libVar = new lib(context);
                String M0 = xo6.M0(2131747398, null);
                boolean z = libVar.c == -1;
                libVar.c = -1;
                kp kpVar = libVar.a;
                kpVar.c(M0, z, true);
                int i3 = l8c.i6;
                l8c.t0(i3);
                n9c.U(kpVar, i3, null);
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                ImageView imageView = libVar.b;
                n9c.s(imageView, i3, null, mode);
                if (z) {
                    imageView.animate().rotation(0.0f).setDuration(340L).setInterpolator(m93.h);
                } else {
                    imageView.setRotation(0.0f);
                }
                libVar.d = false;
                libVar.setWillNotDraw(true);
                view = libVar;
                break;
            default:
                view = new wr5(context, h8cVar);
                break;
        }
        return yz6.g(view, view, -1, -2);
    }
}
