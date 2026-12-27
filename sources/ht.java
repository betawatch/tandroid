// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.LinkedHashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ht implements co9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a38 b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ht(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = (a38) obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // co9
    public final void e(int i, View view) {
        jla jlaVar;
        TLRPC.User user;
        TLRPC.WebPage webPage;
        byte b = this.a;
        byte b2 = 20;
        byte b3 = 3;
        byte b4 = 2;
        Object obj = this.c;
        Object obj2 = this.d;
        a38 a38Var = this.b;
        boolean z = false;
        z = false;
        byte b5 = 1;
        switch (b) {
            case 0:
                ot otVar = (ot) a38Var;
                e eVar = (e) obj;
                Context context = (Context) obj2;
                nt ntVar = (nt) view;
                df6 df6Var = (df6) otVar.i3.get(i);
                if (!df6Var.e || mfe.n()) {
                    if (!szg.a(df6Var)) {
                        lt ltVar = new lt(context);
                        ltVar.a = i;
                        otVar.j3.v0(ltVar);
                        szg.b(df6Var);
                        int i2 = nt.h;
                        ntVar.b(true, true);
                        for (int i3 = 0; i3 < otVar.getChildCount(); i3++) {
                            nt ntVar2 = (nt) otVar.getChildAt(i3);
                            if (ntVar2 != ntVar) {
                                ntVar2.b(false, true);
                            }
                        }
                        e38.e().k(e38.Y4, 5, df6Var);
                        break;
                    }
                } else {
                    eVar.showDialog(new w19(eVar, 10, true));
                    break;
                }
                break;
            case 1:
                b85 b85Var = (b85) a38Var;
                LinkedHashMap linkedHashMap = b85Var.Y1;
                z75 z75Var = (z75) obj;
                x75 x75Var = (x75) obj2;
                uz0 uz0Var = b85Var.c;
                lce G = b85Var.h2.G(i - 1);
                if (G != null) {
                    if (G.d != 1 || G.a != 3) {
                        if (z75Var != null) {
                            if (G.J(y75.class)) {
                                b85Var.e1(G.d);
                                break;
                            } else {
                                Object obj3 = G.H;
                                if (obj3 instanceof TLRPC.User) {
                                    b85Var.e1(((TLRPC.User) obj3).id);
                                    break;
                                } else if (obj3 instanceof TLRPC.Chat) {
                                    b85Var.e1(-((TLRPC.Chat) obj3).id);
                                    break;
                                }
                            }
                        } else {
                            Object obj4 = G.H;
                            if (obj4 instanceof TLRPC.User) {
                                if (x75Var != null) {
                                    TLRPC.User user2 = (TLRPC.User) obj4;
                                    oo9 oo9Var = b85Var.m1;
                                    if (linkedHashMap.remove(Long.valueOf(user2.id)) == null) {
                                        int size = linkedHashMap.size();
                                        b85Var.T1.getClass();
                                        if (size >= 10) {
                                            new x51(uz0Var, b85Var.K0).Q(R.raw.chats_infotip, 36, qo6.G(10, "BotMultiContactsSelectorLimit", new Object[0])).k(true);
                                            try {
                                                uz0Var.performHapticFeedback(3, 2);
                                                break;
                                            } catch (Exception unused) {
                                                return;
                                            }
                                        } else {
                                            linkedHashMap.put(Long.valueOf(user2.id), user2);
                                        }
                                    }
                                    boolean containsKey = linkedHashMap.containsKey(Long.valueOf(user2.id));
                                    for (int i4 = 0; i4 < b85Var.h2.H.size(); i4++) {
                                        lce G2 = b85Var.h2.G(i4);
                                        if (G2 != null && (G2.H instanceof TLRPC.User) && G2.y == user2.id) {
                                            G2.e = containsKey;
                                        }
                                    }
                                    for (int i5 = 0; i5 < oo9Var.getChildCount(); i5++) {
                                        View childAt = oo9Var.getChildAt(i5);
                                        if ((childAt instanceof jla) && (user = (jlaVar = (jla) childAt).getUser()) != null && user.id == user2.id) {
                                            jlaVar.c(containsKey, true);
                                        }
                                    }
                                    z71 z71Var = b85Var.Z1;
                                    if (z71Var != null) {
                                        z71Var.c(linkedHashMap.size(), true);
                                        z71Var.setEnabled(!linkedHashMap.isEmpty());
                                        break;
                                    }
                                } else {
                                    TLRPC.User user3 = (TLRPC.User) obj4;
                                    an.x1(b85Var.o2);
                                    if (b85Var.R1) {
                                        hib hibVar = new hib(b85Var.getContext(), b85Var.K0, user3, new q75(b85Var, b5));
                                        if (!an.S1()) {
                                            hibVar.U(b85Var.i1);
                                        }
                                        hibVar.show();
                                        break;
                                    } else if (zfe.b(user3.id)) {
                                        w50.w(qo6.a0(null, null, 2131743191, dm3.s(user3.id)), new x51(uz0Var, b85Var.K0), R.raw.error, 36);
                                        break;
                                    } else {
                                        x85 x85Var = new x85(b85Var.getContext(), b85Var.a, user3.id, jq0.d(jq0.c(1, b85Var.g2)), new r75(b85Var, false ? (byte) 1 : (byte) 0));
                                        long j = user3.id;
                                        fm0 fm0Var = b85Var.S1;
                                        if (fm0Var != null && fm0Var.a(j)) {
                                            z = true;
                                        }
                                        x85Var.W0(z);
                                        x85Var.show();
                                        break;
                                    }
                                }
                            }
                        }
                    } else {
                        dl.l(b85Var.getContext(), qo6.M0(2131751161, null), qo6.M0(2131751166, null), null, new r75(b85Var, b4), new q75(b85Var, b3), false, false, b85Var.K0).c1();
                        break;
                    }
                }
                break;
            case 2:
                tl8 tl8Var = (tl8) a38Var;
                jm6 jm6Var = (jm6) view;
                om6 om6Var = jm6Var.O;
                y66 I = y66.I((tvb) obj, new ua3(), view);
                I.p(15, -1, qo6.a0(null, null, 2131748447, qo6.x(om6Var.d, true)));
                I.k();
                I.b(R.drawable.msg_openprofile, qo6.M0(2131747351, null), new hc6((ewb) obj2, om6Var, (byte) 19), false);
                I.l(R.drawable.msg_copy, qo6.M0(2131751690, null), new hc6(tl8Var, jm6Var, (byte) 20), !om6Var.e);
                I.l(R.drawable.msg_delete, qo6.M0(2131751521, null), new hc6(tl8Var, om6Var, (byte) 21), tl8Var.Q == mfe.h(tl8Var.R).e() || tl8Var.e());
                I.c0();
                break;
            case 3:
                ((nc9) a38Var).w0((Context) obj2, (String) obj, view, i);
                break;
            case 4:
                vja vjaVar = (vja) a38Var;
                qhe qheVar = (qhe) obj;
                ua3 ua3Var = (ua3) obj2;
                if (view instanceof nxa) {
                    vh7 message = ((nxa) view).getMessage();
                    if (message != null) {
                        cx3.q(vjaVar.a).v(vjaVar);
                        if (vjaVar.a2 != null) {
                            hk4.I(vjaVar.a).g(vjaVar.a2.I0());
                            vjaVar.a2 = null;
                        }
                        if (!message.y0 && !message.z0) {
                            String W0 = message.W0();
                            if (!TextUtils.isEmpty(W0)) {
                                vjaVar.a2 = message;
                                cx3.q(vjaVar.a).a(W0, message, vjaVar);
                                hk4.I(vjaVar.a).a0(message.I0(), message, 1, 0);
                                break;
                            }
                        } else {
                            vjaVar.Z1.a(message);
                            vja vjaVar2 = vjaVar.U1;
                            if (vjaVar2 != null) {
                                vjaVar2.dismiss();
                            }
                            vjaVar.dismiss();
                            break;
                        }
                    }
                } else {
                    lce G3 = vjaVar.i2.G(i - 1);
                    if (G3 != null) {
                        int i6 = G3.d;
                        if (i6 == 1) {
                            new vja(vjaVar.getContext(), true, vjaVar, qheVar, ua3Var).show();
                            break;
                        } else if (i6 == 2) {
                            vjaVar.Y1.b();
                            break;
                        } else if (i6 == 3) {
                            vjaVar.Y0();
                            break;
                        } else if (i6 == 4) {
                            vjaVar.X0();
                            break;
                        }
                    }
                }
                break;
            default:
                ksb ksbVar = (ksb) a38Var;
                Context context2 = (Context) obj2;
                bvb bvbVar = (bvb) obj;
                q04 q04Var = ksbVar.T1;
                q04 q04Var2 = ksbVar.S1;
                lce G4 = ksbVar.R1.G(i - 1);
                if (G4 != null) {
                    if (G4.J(isb.class) && (webPage = ksbVar.a2) != null && !ksb.X0(webPage)) {
                        esb esbVar = new esb(context2, ksbVar.a);
                        gj6 gj6Var = new gj6();
                        gj6Var.c = q04Var2.d.getText().toString();
                        gj6Var.b = ksbVar.g2 ? q04Var.d.getText().toString() : null;
                        TLRPC.WebPage webPage2 = ksbVar.a2;
                        gj6Var.d = webPage2;
                        gj6Var.e = ksbVar.i2;
                        gj6Var.f = ksbVar.h2;
                        rx9 rx9Var = new rx9(ksbVar, b2);
                        esbVar.K = gj6Var;
                        int i7 = (webPage2 == null || (webPage2.photo == null && !vh7.W4(webPage2.document))) ? 8 : 0;
                        wi7 wi7Var = esbVar.y;
                        wi7Var.setVisibility(i7);
                        esbVar.f.b(esbVar.a, gj6Var, false);
                        esbVar.x.a(!gj6Var.f, false);
                        wi7Var.a(!gj6Var.e, false);
                        esbVar.L = rx9Var;
                        esbVar.e.setImageDrawable(new ms5(bvbVar, (byte) 7));
                        esbVar.show();
                        break;
                    } else if (G4.d == 2 && (view instanceof lod)) {
                        boolean z2 = !ksbVar.g2;
                        ksbVar.g2 = z2;
                        ((lod) view).setChecked(z2);
                        ksbVar.R1.O(true);
                        if (ksbVar.g2) {
                            q04Var.requestFocus();
                            break;
                        } else {
                            q04Var2.requestFocus();
                            break;
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ ht(a38 a38Var, Context context, Object obj, byte b) {
        this.a = b;
        this.b = a38Var;
        this.d = context;
        this.c = obj;
    }
}
