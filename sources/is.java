// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.LinkedHashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class is implements ph9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tw7 b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ is(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = (tw7) obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // ph9
    public final void e(int i, View view) {
        aea aeaVar;
        TLRPC.User user;
        TLRPC.WebPage webPage;
        byte b = this.a;
        byte b2 = 3;
        byte b3 = 2;
        Object obj = this.c;
        Object obj2 = this.d;
        tw7 tw7Var = this.b;
        boolean z = false;
        z = false;
        byte b4 = 1;
        switch (b) {
            case 0:
                os osVar = (os) tw7Var;
                e eVar = (e) obj;
                Context context = (Context) obj2;
                ns nsVar = (ns) view;
                k96 k96Var = (k96) osVar.f3.get(i);
                if (!k96Var.e || znc.n()) {
                    if (!n6f.a(k96Var)) {
                        ls lsVar = new ls(context);
                        lsVar.a = i;
                        osVar.g3.v0(lsVar);
                        n6f.b(k96Var);
                        int i2 = ns.h;
                        nsVar.b(true, true);
                        for (int i3 = 0; i3 < osVar.getChildCount(); i3++) {
                            ns nsVar2 = (ns) osVar.getChildAt(i3);
                            if (nsVar2 != nsVar) {
                                nsVar2.b(false, true);
                            }
                        }
                        xw7.e().k(xw7.X4, 5, k96Var);
                        break;
                    }
                } else {
                    eVar.showDialog(new lv8(eVar, 10, true));
                    break;
                }
                break;
            case 1:
                e35 e35Var = (e35) tw7Var;
                LinkedHashMap linkedHashMap = e35Var.V1;
                c35 c35Var = (c35) obj;
                a35 a35Var = (a35) obj2;
                iy0 iy0Var = e35Var.c;
                ykc G = e35Var.e2.G(i - 1);
                if (G != null) {
                    if (G.d != 1 || G.a != 3) {
                        if (c35Var != null) {
                            if (G.J(b35.class)) {
                                e35Var.e1(G.d);
                                break;
                            } else {
                                Object obj3 = G.H;
                                if (obj3 instanceof TLRPC.User) {
                                    e35Var.e1(((TLRPC.User) obj3).id);
                                    break;
                                } else if (obj3 instanceof TLRPC.Chat) {
                                    e35Var.e1(-((TLRPC.Chat) obj3).id);
                                    break;
                                }
                            }
                        } else {
                            Object obj4 = G.H;
                            if (obj4 instanceof TLRPC.User) {
                                if (a35Var != null) {
                                    TLRPC.User user2 = (TLRPC.User) obj4;
                                    bi9 bi9Var = e35Var.j1;
                                    if (linkedHashMap.remove(Long.valueOf(user2.id)) == null) {
                                        int size = linkedHashMap.size();
                                        e35Var.Q1.getClass();
                                        if (size >= 10) {
                                            new j41(iy0Var, e35Var.H0).Q(R.raw.chats_infotip, 36, wi6.G(10, "BotMultiContactsSelectorLimit", new Object[0])).k(true);
                                            try {
                                                iy0Var.performHapticFeedback(3, 2);
                                                break;
                                            } catch (Exception unused) {
                                                return;
                                            }
                                        } else {
                                            linkedHashMap.put(Long.valueOf(user2.id), user2);
                                        }
                                    }
                                    boolean containsKey = linkedHashMap.containsKey(Long.valueOf(user2.id));
                                    for (int i4 = 0; i4 < e35Var.e2.E.size(); i4++) {
                                        ykc G2 = e35Var.e2.G(i4);
                                        if (G2 != null && (G2.H instanceof TLRPC.User) && G2.y == user2.id) {
                                            G2.e = containsKey;
                                        }
                                    }
                                    for (int i5 = 0; i5 < bi9Var.getChildCount(); i5++) {
                                        View childAt = bi9Var.getChildAt(i5);
                                        if ((childAt instanceof aea) && (user = (aeaVar = (aea) childAt).getUser()) != null && user.id == user2.id) {
                                            aeaVar.c(containsKey, true);
                                        }
                                    }
                                    l61 l61Var = e35Var.W1;
                                    if (l61Var != null) {
                                        l61Var.c(linkedHashMap.size(), true);
                                        l61Var.setEnabled(!linkedHashMap.isEmpty());
                                        break;
                                    }
                                } else {
                                    TLRPC.User user3 = (TLRPC.User) obj4;
                                    bm.x1(e35Var.l2);
                                    if (e35Var.O1) {
                                        qab qabVar = new qab(e35Var.getContext(), e35Var.H0, user3, new u25(e35Var, b4));
                                        if (!bm.S1()) {
                                            qabVar.U(e35Var.f1);
                                        }
                                        qabVar.show();
                                        break;
                                    } else if (moc.b(user3.id)) {
                                        o40.w(wi6.a0(null, null, 2131743219, qi3.s(user3.id)), new j41(iy0Var, e35Var.H0), R.raw.error, 36);
                                        break;
                                    } else {
                                        a45 a45Var = new a45(e35Var.getContext(), e35Var.a, user3.id, vo0.d(vo0.c(1, e35Var.d2)), new v25(e35Var, false ? (byte) 1 : (byte) 0));
                                        long j = user3.id;
                                        wk0 wk0Var = e35Var.P1;
                                        if (wk0Var != null && wk0Var.a(j)) {
                                            z = true;
                                        }
                                        a45Var.W0(z);
                                        a45Var.show();
                                        break;
                                    }
                                }
                            }
                        }
                    } else {
                        dk.l(e35Var.getContext(), wi6.M0(2131751194, null), wi6.M0(2131751199, null), null, new v25(e35Var, b3), new u25(e35Var, b2), false, false, e35Var.H0).i1();
                        break;
                    }
                }
                break;
            case 2:
                kf8 kf8Var = (kf8) tw7Var;
                pg6 pg6Var = (pg6) view;
                ug6 ug6Var = pg6Var.L;
                g16 I = g16.I((fob) obj, new n83(), view);
                I.p(15, -1, wi6.a0(null, null, 2131748477, wi6.x(ug6Var.d, true)));
                I.k();
                I.b(R.drawable.msg_openprofile, wi6.M0(2131747379, null), new n86((qob) obj2, ug6Var, (byte) 11), false);
                I.l(R.drawable.msg_copy, wi6.M0(2131751723, null), new n86(kf8Var, pg6Var, (byte) 12), !ug6Var.e);
                I.l(R.drawable.msg_delete, wi6.M0(2131751554, null), new n86(kf8Var, ug6Var, (byte) 13), kf8Var.N == znc.h(kf8Var.O).e() || kf8Var.e());
                I.c0();
                break;
            case 3:
                ((b69) tw7Var).p0((Context) obj2, (String) obj, view, i);
                break;
            case 4:
                oca ocaVar = (oca) tw7Var;
                cqc cqcVar = (cqc) obj;
                n83 n83Var = (n83) obj2;
                if (view instanceof fqa) {
                    fc7 message = ((fqa) view).getMessage();
                    if (message != null) {
                        ot3.q(ocaVar.a).v(ocaVar);
                        if (ocaVar.X1 != null) {
                            uf4.I(ocaVar.a).g(ocaVar.X1.I0());
                            ocaVar.X1 = null;
                        }
                        if (!message.y0 && !message.z0) {
                            String W0 = message.W0();
                            if (!TextUtils.isEmpty(W0)) {
                                ocaVar.X1 = message;
                                ot3.q(ocaVar.a).a(W0, message, ocaVar);
                                uf4.I(ocaVar.a).a0(message.I0(), message, 1, 0);
                                break;
                            }
                        } else {
                            ocaVar.W1.a(message);
                            oca ocaVar2 = ocaVar.R1;
                            if (ocaVar2 != null) {
                                ocaVar2.dismiss();
                            }
                            ocaVar.dismiss();
                            break;
                        }
                    }
                } else {
                    ykc G3 = ocaVar.f2.G(i - 1);
                    if (G3 != null) {
                        int i6 = G3.d;
                        if (i6 == 1) {
                            new oca(ocaVar.getContext(), true, ocaVar, cqcVar, n83Var).show();
                            break;
                        } else if (i6 == 2) {
                            ocaVar.V1.b();
                            break;
                        } else if (i6 == 3) {
                            ocaVar.Y0();
                            break;
                        } else if (i6 == 4) {
                            ocaVar.X0();
                            break;
                        }
                    }
                }
                break;
            default:
                vkb vkbVar = (vkb) tw7Var;
                Context context2 = (Context) obj2;
                nnb nnbVar = (nnb) obj;
                bx3 bx3Var = vkbVar.Q1;
                bx3 bx3Var2 = vkbVar.P1;
                ykc G4 = vkbVar.O1.G(i - 1);
                if (G4 != null) {
                    if (G4.J(tkb.class) && (webPage = vkbVar.X1) != null && !vkb.X0(webPage)) {
                        pkb pkbVar = new pkb(context2, vkbVar.a);
                        ld6 ld6Var = new ld6();
                        ld6Var.c = bx3Var2.d.getText().toString();
                        ld6Var.b = vkbVar.d2 ? bx3Var.d.getText().toString() : null;
                        TLRPC.WebPage webPage2 = vkbVar.X1;
                        ld6Var.d = webPage2;
                        ld6Var.e = vkbVar.f2;
                        ld6Var.f = vkbVar.e2;
                        gr9 gr9Var = new gr9(vkbVar, (byte) 21);
                        pkbVar.H = ld6Var;
                        int i7 = (webPage2 == null || (webPage2.photo == null && !fc7.U4(webPage2.document))) ? 8 : 0;
                        gd7 gd7Var = pkbVar.y;
                        gd7Var.setVisibility(i7);
                        pkbVar.f.b(pkbVar.a, ld6Var, false);
                        pkbVar.x.a(!ld6Var.f, false);
                        gd7Var.a(!ld6Var.e, false);
                        pkbVar.I = gr9Var;
                        pkbVar.e.setImageDrawable(new hn5(nnbVar, (byte) 7));
                        pkbVar.show();
                        break;
                    } else if (G4.d == 2 && (view instanceof kxb)) {
                        boolean z2 = !vkbVar.d2;
                        vkbVar.d2 = z2;
                        ((kxb) view).setChecked(z2);
                        vkbVar.O1.O(true);
                        if (vkbVar.d2) {
                            bx3Var.requestFocus();
                            break;
                        } else {
                            bx3Var2.requestFocus();
                            break;
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ is(tw7 tw7Var, Context context, Object obj, byte b) {
        this.a = b;
        this.b = tw7Var;
        this.d = context;
        this.c = obj;
    }
}
