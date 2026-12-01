// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.LinkedHashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hr implements hb9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jr7 b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ hr(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = (jr7) obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // hb9
    public final void c(int i, View view) {
        z7a z7aVar;
        TLRPC.User user;
        TLRPC.WebPage webPage;
        byte b = this.a;
        byte b2 = 5;
        byte b3 = 6;
        byte b4 = 3;
        byte b5 = 2;
        Object obj = this.c;
        Object obj2 = this.d;
        jr7 jr7Var = this.b;
        boolean z = false;
        z = false;
        byte b6 = 1;
        switch (b) {
            case 0:
                nr nrVar = (nr) jr7Var;
                e eVar = (e) obj;
                Context context = (Context) obj2;
                mr mrVar = (mr) view;
                j56 j56Var = (j56) nrVar.f3.get(i);
                if (!j56Var.e || bgc.n()) {
                    if (!txe.a(j56Var)) {
                        kr krVar = new kr(context);
                        krVar.a = i;
                        nrVar.g3.v0(krVar);
                        txe.b(j56Var);
                        int i2 = mr.h;
                        mrVar.b(true, true);
                        for (int i3 = 0; i3 < nrVar.getChildCount(); i3++) {
                            mr mrVar2 = (mr) nrVar.getChildAt(i3);
                            if (mrVar2 != mrVar) {
                                mrVar2.b(false, true);
                            }
                        }
                        nr7.e().k(nr7.S4, 5, j56Var);
                        break;
                    }
                } else {
                    eVar.showDialog(new np8(eVar, 10, true));
                    break;
                }
                break;
            case 1:
                qz4 qz4Var = (qz4) jr7Var;
                LinkedHashMap linkedHashMap = qz4Var.V1;
                oz4 oz4Var = (oz4) obj;
                mz4 mz4Var = (mz4) obj2;
                px0 px0Var = qz4Var.c;
                fdc G = qz4Var.e2.G(i - 1);
                if (G != null) {
                    if (G.d != 1 || G.a != 3) {
                        if (oz4Var != null) {
                            if (G.I(nz4.class)) {
                                qz4Var.c1(G.d);
                                break;
                            } else {
                                Object obj3 = G.H;
                                if (obj3 instanceof TLRPC.User) {
                                    qz4Var.c1(((TLRPC.User) obj3).id);
                                    break;
                                } else if (obj3 instanceof TLRPC.Chat) {
                                    qz4Var.c1(-((TLRPC.Chat) obj3).id);
                                    break;
                                }
                            }
                        } else {
                            Object obj4 = G.H;
                            if (obj4 instanceof TLRPC.User) {
                                if (mz4Var != null) {
                                    TLRPC.User user2 = (TLRPC.User) obj4;
                                    tb9 tb9Var = qz4Var.j1;
                                    if (linkedHashMap.remove(Long.valueOf(user2.id)) == null) {
                                        int size = linkedHashMap.size();
                                        qz4Var.Q1.getClass();
                                        if (size >= 10) {
                                            new p31(px0Var, qz4Var.H0).Q(R.raw.chats_infotip, 36, ve6.G(10, "BotMultiContactsSelectorLimit", new Object[0])).k(true);
                                            try {
                                                px0Var.performHapticFeedback(3, 2);
                                                break;
                                            } catch (Exception unused) {
                                                return;
                                            }
                                        } else {
                                            linkedHashMap.put(Long.valueOf(user2.id), user2);
                                        }
                                    }
                                    boolean containsKey = linkedHashMap.containsKey(Long.valueOf(user2.id));
                                    for (int i4 = 0; i4 < qz4Var.e2.E.size(); i4++) {
                                        fdc G2 = qz4Var.e2.G(i4);
                                        if (G2 != null && (G2.H instanceof TLRPC.User) && G2.y == user2.id) {
                                            G2.e = containsKey;
                                        }
                                    }
                                    for (int i5 = 0; i5 < tb9Var.getChildCount(); i5++) {
                                        View childAt = tb9Var.getChildAt(i5);
                                        if ((childAt instanceof z7a) && (user = (z7aVar = (z7a) childAt).getUser()) != null && user.id == user2.id) {
                                            z7aVar.c(containsKey, true);
                                        }
                                    }
                                    o51 o51Var = qz4Var.W1;
                                    if (o51Var != null) {
                                        o51Var.c(linkedHashMap.size(), true);
                                        o51Var.setEnabled(!linkedHashMap.isEmpty());
                                        break;
                                    }
                                } else {
                                    TLRPC.User user3 = (TLRPC.User) obj4;
                                    gl.u1(qz4Var.l2);
                                    if (qz4Var.O1) {
                                        x3b x3bVar = new x3b(qz4Var.getContext(), qz4Var.H0, user3, new fz4(qz4Var, b6));
                                        if (!gl.P1()) {
                                            x3bVar.U(qz4Var.f1);
                                        }
                                        x3bVar.show();
                                        break;
                                    } else if (ogc.b(user3.id)) {
                                        m00.v(ve6.a0(null, null, 2131743389, bh3.s(user3.id)), new p31(px0Var, qz4Var.H0), R.raw.error, 36);
                                        break;
                                    } else {
                                        n05 n05Var = new n05(qz4Var.getContext(), qz4Var.a, user3.id, zn0.d(zn0.c(1, qz4Var.d2)), new gz4(qz4Var, false ? (byte) 1 : (byte) 0));
                                        long j = user3.id;
                                        yj0 yj0Var = qz4Var.P1;
                                        if (yj0Var != null && yj0Var.a(j)) {
                                            z = true;
                                        }
                                        n05Var.V0(z);
                                        n05Var.show();
                                        break;
                                    }
                                }
                            }
                        }
                    } else {
                        ij.l(qz4Var.getContext(), ve6.M0(2131751195, null), ve6.M0(2131751200, null), null, new gz4(qz4Var, b5), new fz4(qz4Var, b4), false, false, qz4Var.H0).W0();
                        break;
                    }
                }
                break;
            case 2:
                k98 k98Var = (k98) jr7Var;
                oc6 oc6Var = (oc6) view;
                tc6 tc6Var = oc6Var.L;
                ix5 I = ix5.I((chb) obj, new d73(), view);
                I.p(15, -1, ve6.a0(null, null, 2131748554, ve6.x(tc6Var.d, true)));
                I.k();
                I.b(R.drawable.msg_openprofile, ve6.M0(2131747505, null), new d96((nhb) obj2, tc6Var, b2), false);
                I.l(R.drawable.msg_copy, ve6.M0(2131751724, null), new d96(k98Var, oc6Var, b3), !tc6Var.e);
                I.l(R.drawable.msg_delete, ve6.M0(2131751555, null), new d96(k98Var, tc6Var, (byte) 7), k98Var.N == bgc.h(k98Var.O).e() || k98Var.e());
                I.c0();
                break;
            case 3:
                ((rz8) jr7Var).n0((Context) obj2, (String) obj, view, i);
                break;
            case 4:
                l6a l6aVar = (l6a) jr7Var;
                shc shcVar = (shc) obj;
                d73 d73Var = (d73) obj2;
                if (view instanceof tja) {
                    a87 message = ((tja) view).getMessage();
                    if (message != null) {
                        tr3.q(l6aVar.a).v(l6aVar);
                        if (l6aVar.X1 != null) {
                            vd4.H(l6aVar.a).g(l6aVar.X1.F0());
                            l6aVar.X1 = null;
                        }
                        if (!message.y0 && !message.z0) {
                            String S0 = message.S0();
                            if (!TextUtils.isEmpty(S0)) {
                                l6aVar.X1 = message;
                                tr3.q(l6aVar.a).a(S0, message, l6aVar);
                                vd4.H(l6aVar.a).Z(message.F0(), message, 1, 0);
                                break;
                            }
                        } else {
                            l6aVar.W1.a(message);
                            l6a l6aVar2 = l6aVar.R1;
                            if (l6aVar2 != null) {
                                l6aVar2.dismiss();
                            }
                            l6aVar.dismiss();
                            break;
                        }
                    }
                } else {
                    fdc G3 = l6aVar.f2.G(i - 1);
                    if (G3 != null) {
                        int i6 = G3.d;
                        if (i6 == 1) {
                            new l6a(l6aVar.getContext(), true, l6aVar, shcVar, d73Var).show();
                            break;
                        } else if (i6 == 2) {
                            l6aVar.V1.b();
                            break;
                        } else if (i6 == 3) {
                            l6aVar.X0();
                            break;
                        } else if (i6 == 4) {
                            l6aVar.W0();
                            break;
                        }
                    }
                }
                break;
            default:
                rdb rdbVar = (rdb) jr7Var;
                Context context2 = (Context) obj2;
                jgb jgbVar = (jgb) obj;
                iv3 iv3Var = rdbVar.Q1;
                iv3 iv3Var2 = rdbVar.P1;
                fdc G4 = rdbVar.O1.G(i - 1);
                if (G4 != null) {
                    if (G4.I(pdb.class) && (webPage = rdbVar.X1) != null && !rdb.W0(webPage)) {
                        ldb ldbVar = new ldb(context2, rdbVar.a);
                        k96 k96Var = new k96();
                        k96Var.c = iv3Var2.d.getText().toString();
                        k96Var.b = rdbVar.d2 ? iv3Var.d.getText().toString() : null;
                        TLRPC.WebPage webPage2 = rdbVar.X1;
                        k96Var.d = webPage2;
                        k96Var.e = rdbVar.f2;
                        k96Var.f = rdbVar.e2;
                        km9 km9Var = new km9(rdbVar, (byte) 16);
                        ldbVar.H = k96Var;
                        int i7 = (webPage2 == null || (webPage2.photo == null && !a87.J4(webPage2.document))) ? 8 : 0;
                        b97 b97Var = ldbVar.y;
                        b97Var.setVisibility(i7);
                        ldbVar.f.b(ldbVar.a, k96Var, false);
                        ldbVar.x.a(!k96Var.f, false);
                        b97Var.a(!k96Var.e, false);
                        ldbVar.I = km9Var;
                        ldbVar.e.setImageDrawable(new kj5(jgbVar, b3));
                        ldbVar.show();
                        break;
                    } else if (G4.d == 2 && (view instanceof zpb)) {
                        boolean z2 = !rdbVar.d2;
                        rdbVar.d2 = z2;
                        ((zpb) view).setChecked(z2);
                        rdbVar.O1.O(true);
                        if (rdbVar.d2) {
                            iv3Var.requestFocus();
                            break;
                        } else {
                            iv3Var2.requestFocus();
                            break;
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ hr(jr7 jr7Var, Context context, Object obj, byte b) {
        this.a = b;
        this.b = jr7Var;
        this.d = context;
        this.c = obj;
    }
}
