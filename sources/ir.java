// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.LinkedHashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ir implements z89 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ap7 b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ir(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = (ap7) obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // z89
    public final void e(int i, View view) {
        p5a p5aVar;
        TLRPC.User user;
        TLRPC.WebPage webPage;
        byte b = this.a;
        byte b2 = 5;
        byte b3 = 6;
        byte b4 = 3;
        byte b5 = 2;
        Object obj = this.c;
        Object obj2 = this.d;
        ap7 ap7Var = this.b;
        boolean z = false;
        z = false;
        byte b6 = 1;
        switch (b) {
            case 0:
                or orVar = (or) ap7Var;
                e eVar = (e) obj;
                Context context = (Context) obj2;
                nr nrVar = (nr) view;
                i36 i36Var = (i36) orVar.f3.get(i);
                if (!i36Var.e || pdc.n()) {
                    if (!bue.a(i36Var)) {
                        lr lrVar = new lr(context);
                        lrVar.a = i;
                        orVar.g3.v0(lrVar);
                        bue.b(i36Var);
                        int i2 = nr.h;
                        nrVar.b(true, true);
                        for (int i3 = 0; i3 < orVar.getChildCount(); i3++) {
                            nr nrVar2 = (nr) orVar.getChildAt(i3);
                            if (nrVar2 != nrVar) {
                                nrVar2.b(false, true);
                            }
                        }
                        ep7.e().k(ep7.S4, 5, i36Var);
                        break;
                    }
                } else {
                    eVar.showDialog(new an8(eVar, 10, true));
                    break;
                }
                break;
            case 1:
                yx4 yx4Var = (yx4) ap7Var;
                LinkedHashMap linkedHashMap = yx4Var.Z1;
                wx4 wx4Var = (wx4) obj;
                ux4 ux4Var = (ux4) obj2;
                ex0 ex0Var = yx4Var.c;
                tac G = yx4Var.i2.G(i - 1);
                if (G != null) {
                    if (G.d != 1 || G.a != 3) {
                        if (wx4Var != null) {
                            if (G.H(vx4.class)) {
                                yx4Var.i1(G.d);
                                break;
                            } else {
                                Object obj3 = G.H;
                                if (obj3 instanceof TLRPC.User) {
                                    yx4Var.i1(((TLRPC.User) obj3).id);
                                    break;
                                } else if (obj3 instanceof TLRPC.Chat) {
                                    yx4Var.i1(-((TLRPC.Chat) obj3).id);
                                    break;
                                }
                            }
                        } else {
                            Object obj4 = G.H;
                            if (obj4 instanceof TLRPC.User) {
                                if (ux4Var != null) {
                                    TLRPC.User user2 = (TLRPC.User) obj4;
                                    l99 l99Var = yx4Var.n1;
                                    if (linkedHashMap.remove(Long.valueOf(user2.id)) == null) {
                                        int size = linkedHashMap.size();
                                        yx4Var.U1.getClass();
                                        if (size >= 10) {
                                            new e31(ex0Var, yx4Var.J0).Q(R.raw.chats_infotip, 36, sc6.G(10, "BotMultiContactsSelectorLimit", new Object[0])).k(true);
                                            try {
                                                ex0Var.performHapticFeedback(3, 2);
                                                break;
                                            } catch (Exception unused) {
                                                return;
                                            }
                                        } else {
                                            linkedHashMap.put(Long.valueOf(user2.id), user2);
                                        }
                                    }
                                    boolean containsKey = linkedHashMap.containsKey(Long.valueOf(user2.id));
                                    for (int i4 = 0; i4 < yx4Var.i2.E.size(); i4++) {
                                        tac G2 = yx4Var.i2.G(i4);
                                        if (G2 != null && (G2.H instanceof TLRPC.User) && G2.y == user2.id) {
                                            G2.e = containsKey;
                                        }
                                    }
                                    for (int i5 = 0; i5 < l99Var.getChildCount(); i5++) {
                                        View childAt = l99Var.getChildAt(i5);
                                        if ((childAt instanceof p5a) && (user = (p5aVar = (p5a) childAt).getUser()) != null && user.id == user2.id) {
                                            p5aVar.c(containsKey, true);
                                        }
                                    }
                                    d51 d51Var = yx4Var.a2;
                                    if (d51Var != null) {
                                        d51Var.c(linkedHashMap.size(), true);
                                        d51Var.setEnabled(!linkedHashMap.isEmpty());
                                        break;
                                    }
                                } else {
                                    TLRPC.User user3 = (TLRPC.User) obj4;
                                    gl.u1(yx4Var.p2);
                                    if (yx4Var.S1) {
                                        n1b n1bVar = new n1b(yx4Var.getContext(), yx4Var.J0, user3, new nx4(yx4Var, b6));
                                        if (!gl.P1()) {
                                            n1bVar.X(yx4Var.i1);
                                        }
                                        n1bVar.show();
                                        break;
                                    } else if (cec.b(user3.id)) {
                                        b00.v(sc6.a0(null, null, 2131743389, fg3.s(user3.id)), new e31(ex0Var, yx4Var.J0), R.raw.error, 36);
                                        break;
                                    } else {
                                        vy4 vy4Var = new vy4(yx4Var.getContext(), yx4Var.a, user3.id, on0.d(on0.c(1, yx4Var.h2)), new ox4(yx4Var, false ? (byte) 1 : (byte) 0));
                                        long j = user3.id;
                                        nj0 nj0Var = yx4Var.T1;
                                        if (nj0Var != null && nj0Var.a(j)) {
                                            z = true;
                                        }
                                        vy4Var.b1(z);
                                        vy4Var.show();
                                        break;
                                    }
                                }
                            }
                        }
                    } else {
                        ij.l(yx4Var.getContext(), sc6.M0(2131751195, null), sc6.M0(2131751200, null), null, new ox4(yx4Var, b5), new nx4(yx4Var, b4), false, false, yx4Var.J0).o1();
                        break;
                    }
                }
                break;
            case 2:
                a78 a78Var = (a78) ap7Var;
                la6 la6Var = (la6) view;
                qa6 qa6Var = la6Var.L;
                gv5 I = gv5.I((reb) obj, new g63(), view);
                I.p(15, -1, sc6.a0(null, null, 2131748554, sc6.x(qa6Var.d, true)));
                I.k();
                I.b(R.drawable.msg_openprofile, sc6.M0(2131747505, null), new c76((cfb) obj2, qa6Var, b2), false);
                I.l(R.drawable.msg_copy, sc6.M0(2131751724, null), new c76(a78Var, la6Var, b3), !qa6Var.e);
                I.l(R.drawable.msg_delete, sc6.M0(2131751555, null), new c76(a78Var, qa6Var, (byte) 7), a78Var.N == pdc.h(a78Var.O).e() || a78Var.e());
                I.c0();
                break;
            case 3:
                ((fx8) ap7Var).m0((Context) obj2, (String) obj, view, i);
                break;
            case 4:
                c4a c4aVar = (c4a) ap7Var;
                gfc gfcVar = (gfc) obj;
                g63 g63Var = (g63) obj2;
                if (view instanceof iha) {
                    y57 message = ((iha) view).getMessage();
                    if (message != null) {
                        vq3.q(c4aVar.a).v(c4aVar);
                        if (c4aVar.b2 != null) {
                            tc4.H(c4aVar.a).g(c4aVar.b2.F0());
                            c4aVar.b2 = null;
                        }
                        if (!message.y0 && !message.z0) {
                            String S0 = message.S0();
                            if (!TextUtils.isEmpty(S0)) {
                                c4aVar.b2 = message;
                                vq3.q(c4aVar.a).a(S0, message, c4aVar);
                                tc4.H(c4aVar.a).Y(message.F0(), message, 1, 0);
                                break;
                            }
                        } else {
                            c4aVar.a2.a(message);
                            c4a c4aVar2 = c4aVar.V1;
                            if (c4aVar2 != null) {
                                c4aVar2.dismiss();
                            }
                            c4aVar.dismiss();
                            break;
                        }
                    }
                } else {
                    tac G3 = c4aVar.j2.G(i - 1);
                    if (G3 != null) {
                        int i6 = G3.d;
                        if (i6 == 1) {
                            new c4a(c4aVar.getContext(), true, c4aVar, gfcVar, g63Var).show();
                            break;
                        } else if (i6 == 2) {
                            c4aVar.Z1.b();
                            break;
                        } else if (i6 == 3) {
                            c4aVar.d1();
                            break;
                        } else if (i6 == 4) {
                            c4aVar.c1();
                            break;
                        }
                    }
                }
                break;
            default:
                hbb hbbVar = (hbb) ap7Var;
                Context context2 = (Context) obj2;
                ydb ydbVar = (ydb) obj;
                ju3 ju3Var = hbbVar.U1;
                ju3 ju3Var2 = hbbVar.T1;
                tac G4 = hbbVar.S1.G(i - 1);
                if (G4 != null) {
                    if (G4.H(fbb.class) && (webPage = hbbVar.b2) != null && !hbb.c1(webPage)) {
                        abb abbVar = new abb(context2, hbbVar.a);
                        j76 j76Var = new j76();
                        j76Var.c = ju3Var2.d.getText().toString();
                        j76Var.b = hbbVar.h2 ? ju3Var.d.getText().toString() : null;
                        TLRPC.WebPage webPage2 = hbbVar.b2;
                        j76Var.d = webPage2;
                        j76Var.e = hbbVar.j2;
                        j76Var.f = hbbVar.i2;
                        ak9 ak9Var = new ak9(hbbVar, (byte) 16);
                        abbVar.H = j76Var;
                        int i7 = (webPage2 == null || (webPage2.photo == null && !y57.J4(webPage2.document))) ? 8 : 0;
                        y67 y67Var = abbVar.y;
                        y67Var.setVisibility(i7);
                        abbVar.f.b(abbVar.a, j76Var, false);
                        abbVar.x.a(!j76Var.f, false);
                        y67Var.a(!j76Var.e, false);
                        abbVar.I = ak9Var;
                        abbVar.e.setImageDrawable(new ih5(ydbVar, b3));
                        abbVar.show();
                        break;
                    } else if (G4.d == 2 && (view instanceof lnb)) {
                        boolean z2 = !hbbVar.h2;
                        hbbVar.h2 = z2;
                        ((lnb) view).setChecked(z2);
                        hbbVar.S1.O(true);
                        if (hbbVar.h2) {
                            ju3Var.requestFocus();
                            break;
                        } else {
                            ju3Var2.requestFocus();
                            break;
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ ir(ap7 ap7Var, Context context, Object obj, byte b) {
        this.a = b;
        this.b = ap7Var;
        this.d = context;
        this.c = obj;
    }
}
