// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.LinkedHashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class as implements qd9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ut7 b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ as(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = (ut7) obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // qd9
    public final void d(int i, View view) {
        haa haaVar;
        TLRPC.User user;
        TLRPC.WebPage webPage;
        byte b = this.a;
        byte b2 = 8;
        byte b3 = 15;
        byte b4 = 3;
        byte b5 = 2;
        Object obj = this.c;
        Object obj2 = this.d;
        ut7 ut7Var = this.b;
        boolean z = false;
        z = false;
        byte b6 = 1;
        switch (b) {
            case 0:
                gs gsVar = (gs) ut7Var;
                e eVar = (e) obj;
                Context context = (Context) obj2;
                fs fsVar = (fs) view;
                s66 s66Var = (s66) gsVar.g3.get(i);
                if (!s66Var.e || uic.n()) {
                    if (!m0f.a(s66Var)) {
                        ds dsVar = new ds(context);
                        dsVar.a = i;
                        gsVar.h3.v0(dsVar);
                        m0f.b(s66Var);
                        int i2 = fs.h;
                        fsVar.b(true, true);
                        for (int i3 = 0; i3 < gsVar.getChildCount(); i3++) {
                            fs fsVar2 = (fs) gsVar.getChildAt(i3);
                            if (fsVar2 != fsVar) {
                                fsVar2.b(false, true);
                            }
                        }
                        yt7.e().k(yt7.U4, 5, s66Var);
                        break;
                    }
                } else {
                    eVar.showDialog(new tr8(eVar, 10, true));
                    break;
                }
                break;
            case 1:
                z05 z05Var = (z05) ut7Var;
                LinkedHashMap linkedHashMap = z05Var.V1;
                x05 x05Var = (x05) obj;
                v05 v05Var = (v05) obj2;
                hy0 hy0Var = z05Var.c;
                yfc G = z05Var.e2.G(i - 1);
                if (G != null) {
                    if (G.d != 1 || G.a != 3) {
                        if (x05Var != null) {
                            if (G.I(w05.class)) {
                                z05Var.c1(G.d);
                                break;
                            } else {
                                Object obj3 = G.H;
                                if (obj3 instanceof TLRPC.User) {
                                    z05Var.c1(((TLRPC.User) obj3).id);
                                    break;
                                } else if (obj3 instanceof TLRPC.Chat) {
                                    z05Var.c1(-((TLRPC.Chat) obj3).id);
                                    break;
                                }
                            }
                        } else {
                            Object obj4 = G.H;
                            if (obj4 instanceof TLRPC.User) {
                                if (v05Var != null) {
                                    TLRPC.User user2 = (TLRPC.User) obj4;
                                    ce9 ce9Var = z05Var.j1;
                                    if (linkedHashMap.remove(Long.valueOf(user2.id)) == null) {
                                        int size = linkedHashMap.size();
                                        z05Var.Q1.getClass();
                                        if (size >= 10) {
                                            new h41(hy0Var, z05Var.H0).Q(R.raw.chats_infotip, 36, fg6.G(10, "BotMultiContactsSelectorLimit", new Object[0])).k(true);
                                            try {
                                                hy0Var.performHapticFeedback(3, 2);
                                                break;
                                            } catch (Exception unused) {
                                                return;
                                            }
                                        } else {
                                            linkedHashMap.put(Long.valueOf(user2.id), user2);
                                        }
                                    }
                                    boolean containsKey = linkedHashMap.containsKey(Long.valueOf(user2.id));
                                    for (int i4 = 0; i4 < z05Var.e2.E.size(); i4++) {
                                        yfc G2 = z05Var.e2.G(i4);
                                        if (G2 != null && (G2.H instanceof TLRPC.User) && G2.y == user2.id) {
                                            G2.e = containsKey;
                                        }
                                    }
                                    for (int i5 = 0; i5 < ce9Var.getChildCount(); i5++) {
                                        View childAt = ce9Var.getChildAt(i5);
                                        if ((childAt instanceof haa) && (user = (haaVar = (haa) childAt).getUser()) != null && user.id == user2.id) {
                                            haaVar.c(containsKey, true);
                                        }
                                    }
                                    g61 g61Var = z05Var.W1;
                                    if (g61Var != null) {
                                        g61Var.c(linkedHashMap.size(), true);
                                        g61Var.setEnabled(!linkedHashMap.isEmpty());
                                        break;
                                    }
                                } else {
                                    TLRPC.User user3 = (TLRPC.User) obj4;
                                    ul.v1(z05Var.l2);
                                    if (z05Var.O1) {
                                        m6b m6bVar = new m6b(z05Var.getContext(), z05Var.H0, user3, new o05(z05Var, b6));
                                        if (!ul.Q1()) {
                                            m6bVar.U(z05Var.f1);
                                        }
                                        m6bVar.show();
                                        break;
                                    } else if (ijc.b(user3.id)) {
                                        f10.v(fg6.a0(null, null, 2131743339, ai3.s(user3.id)), new h41(hy0Var, z05Var.H0), R.raw.error, 36);
                                        break;
                                    } else {
                                        w15 w15Var = new w15(z05Var.getContext(), z05Var.a, user3.id, ro0.d(ro0.c(1, z05Var.d2)), new p05(z05Var, false ? (byte) 1 : (byte) 0));
                                        long j = user3.id;
                                        rk0 rk0Var = z05Var.P1;
                                        if (rk0Var != null && rk0Var.a(j)) {
                                            z = true;
                                        }
                                        w15Var.V0(z);
                                        w15Var.show();
                                        break;
                                    }
                                }
                            }
                        }
                    } else {
                        xj.l(z05Var.getContext(), fg6.M0(2131751196, null), fg6.M0(2131751201, null), null, new p05(z05Var, b5), new o05(z05Var, b4), false, false, z05Var.H0).P0();
                        break;
                    }
                }
                break;
            case 2:
                rb8 rb8Var = (rb8) ut7Var;
                yd6 yd6Var = (yd6) view;
                de6 de6Var = yd6Var.L;
                sy5 I = sy5.I((sjb) obj, new b83(), view);
                I.p(15, -1, fg6.a0(null, null, 2131748552, fg6.x(de6Var.d, true)));
                I.k();
                I.b(R.drawable.msg_openprofile, fg6.M0(2131747461, null), new j86((dkb) obj2, de6Var, (byte) 7), false);
                I.l(R.drawable.msg_copy, fg6.M0(2131751725, null), new j86(rb8Var, yd6Var, b2), !de6Var.e);
                I.l(R.drawable.msg_delete, fg6.M0(2131751556, null), new j86(rb8Var, de6Var, (byte) 9), rb8Var.N == uic.h(rb8Var.O).e() || rb8Var.e());
                I.c0();
                break;
            case 3:
                ((a29) ut7Var).o0((Context) obj2, (String) obj, view, i);
                break;
            case 4:
                v8a v8aVar = (v8a) ut7Var;
                mkc mkcVar = (mkc) obj;
                b83 b83Var = (b83) obj2;
                if (view instanceof cma) {
                    k97 message = ((cma) view).getMessage();
                    if (message != null) {
                        ss3.q(v8aVar.a).v(v8aVar);
                        if (v8aVar.X1 != null) {
                            df4.H(v8aVar.a).g(v8aVar.X1.F0());
                            v8aVar.X1 = null;
                        }
                        if (!message.y0 && !message.z0) {
                            String T0 = message.T0();
                            if (!TextUtils.isEmpty(T0)) {
                                v8aVar.X1 = message;
                                ss3.q(v8aVar.a).a(T0, message, v8aVar);
                                df4.H(v8aVar.a).Z(message.F0(), message, 1, 0);
                                break;
                            }
                        } else {
                            v8aVar.W1.a(message);
                            v8a v8aVar2 = v8aVar.R1;
                            if (v8aVar2 != null) {
                                v8aVar2.dismiss();
                            }
                            v8aVar.dismiss();
                            break;
                        }
                    }
                } else {
                    yfc G3 = v8aVar.f2.G(i - 1);
                    if (G3 != null) {
                        int i6 = G3.d;
                        if (i6 == 1) {
                            new v8a(v8aVar.getContext(), true, v8aVar, mkcVar, b83Var).show();
                            break;
                        } else if (i6 == 2) {
                            v8aVar.V1.b();
                            break;
                        } else if (i6 == 3) {
                            v8aVar.X0();
                            break;
                        } else if (i6 == 4) {
                            v8aVar.W0();
                            break;
                        }
                    }
                }
                break;
            default:
                jgb jgbVar = (jgb) ut7Var;
                Context context2 = (Context) obj2;
                zib zibVar = (zib) obj;
                hw3 hw3Var = jgbVar.Q1;
                hw3 hw3Var2 = jgbVar.P1;
                yfc G4 = jgbVar.O1.G(i - 1);
                if (G4 != null) {
                    if (G4.I(hgb.class) && (webPage = jgbVar.X1) != null && !jgb.W0(webPage)) {
                        dgb dgbVar = new dgb(context2, jgbVar.a);
                        ua6 ua6Var = new ua6();
                        ua6Var.c = hw3Var2.d.getText().toString();
                        ua6Var.b = jgbVar.d2 ? hw3Var.d.getText().toString() : null;
                        TLRPC.WebPage webPage2 = jgbVar.X1;
                        ua6Var.d = webPage2;
                        ua6Var.e = jgbVar.f2;
                        ua6Var.f = jgbVar.e2;
                        ax9 ax9Var = new ax9(jgbVar, b3);
                        dgbVar.H = ua6Var;
                        if (webPage2 != null && (webPage2.photo != null || k97.K4(webPage2.document))) {
                            b2 = 0;
                        }
                        la7 la7Var = dgbVar.y;
                        la7Var.setVisibility(b2);
                        dgbVar.f.b(dgbVar.a, ua6Var, false);
                        dgbVar.x.a(!ua6Var.f, false);
                        la7Var.a(!ua6Var.e, false);
                        dgbVar.I = ax9Var;
                        dgbVar.e.setImageDrawable(new tk5(zibVar, (byte) 6));
                        dgbVar.show();
                        break;
                    } else if (G4.d == 2 && (view instanceof osb)) {
                        boolean z2 = !jgbVar.d2;
                        jgbVar.d2 = z2;
                        ((osb) view).setChecked(z2);
                        jgbVar.O1.O(true);
                        if (jgbVar.d2) {
                            hw3Var.requestFocus();
                            break;
                        } else {
                            hw3Var2.requestFocus();
                            break;
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ as(ut7 ut7Var, Context context, Object obj, byte b) {
        this.a = b;
        this.b = ut7Var;
        this.d = context;
        this.c = obj;
    }
}
