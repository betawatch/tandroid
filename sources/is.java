// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.LinkedHashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class is implements uf9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qv7 b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ is(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = (qv7) obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // uf9
    public final void c(int i, View view) {
        fca fcaVar;
        TLRPC.User user;
        TLRPC.WebPage webPage;
        byte b = this.a;
        byte b2 = 3;
        byte b3 = 2;
        Object obj = this.c;
        Object obj2 = this.d;
        qv7 qv7Var = this.b;
        boolean z = false;
        z = false;
        byte b4 = 1;
        switch (b) {
            case 0:
                os osVar = (os) qv7Var;
                e eVar = (e) obj;
                Context context = (Context) obj2;
                ns nsVar = (ns) view;
                y86 y86Var = (y86) osVar.g3.get(i);
                if (!y86Var.e || ilc.n()) {
                    if (!i3f.a(y86Var)) {
                        ls lsVar = new ls(context);
                        lsVar.a = i;
                        osVar.h3.v0(lsVar);
                        i3f.b(y86Var);
                        int i2 = ns.h;
                        nsVar.b(true, true);
                        for (int i3 = 0; i3 < osVar.getChildCount(); i3++) {
                            ns nsVar2 = (ns) osVar.getChildAt(i3);
                            if (nsVar2 != nsVar) {
                                nsVar2.b(false, true);
                            }
                        }
                        uv7.e().k(uv7.U4, 5, y86Var);
                        break;
                    }
                } else {
                    eVar.showDialog(new ut8(eVar, 10, true));
                    break;
                }
                break;
            case 1:
                w25 w25Var = (w25) qv7Var;
                LinkedHashMap linkedHashMap = w25Var.V1;
                u25 u25Var = (u25) obj;
                s25 s25Var = (s25) obj2;
                my0 my0Var = w25Var.c;
                kic G = w25Var.e2.G(i - 1);
                if (G != null) {
                    if (G.d != 1 || G.a != 3) {
                        if (u25Var != null) {
                            if (G.J(t25.class)) {
                                w25Var.c1(G.d);
                                break;
                            } else {
                                Object obj3 = G.H;
                                if (obj3 instanceof TLRPC.User) {
                                    w25Var.c1(((TLRPC.User) obj3).id);
                                    break;
                                } else if (obj3 instanceof TLRPC.Chat) {
                                    w25Var.c1(-((TLRPC.Chat) obj3).id);
                                    break;
                                }
                            }
                        } else {
                            Object obj4 = G.H;
                            if (obj4 instanceof TLRPC.User) {
                                if (s25Var != null) {
                                    TLRPC.User user2 = (TLRPC.User) obj4;
                                    gg9 gg9Var = w25Var.j1;
                                    if (linkedHashMap.remove(Long.valueOf(user2.id)) == null) {
                                        int size = linkedHashMap.size();
                                        w25Var.Q1.getClass();
                                        if (size >= 10) {
                                            new m41(my0Var, w25Var.H0).Q(R.raw.chats_infotip, 36, ki6.G(10, "BotMultiContactsSelectorLimit", new Object[0])).k(true);
                                            try {
                                                my0Var.performHapticFeedback(3, 2);
                                                break;
                                            } catch (Exception unused) {
                                                return;
                                            }
                                        } else {
                                            linkedHashMap.put(Long.valueOf(user2.id), user2);
                                        }
                                    }
                                    boolean containsKey = linkedHashMap.containsKey(Long.valueOf(user2.id));
                                    for (int i4 = 0; i4 < w25Var.e2.E.size(); i4++) {
                                        kic G2 = w25Var.e2.G(i4);
                                        if (G2 != null && (G2.H instanceof TLRPC.User) && G2.y == user2.id) {
                                            G2.e = containsKey;
                                        }
                                    }
                                    for (int i5 = 0; i5 < gg9Var.getChildCount(); i5++) {
                                        View childAt = gg9Var.getChildAt(i5);
                                        if ((childAt instanceof fca) && (user = (fcaVar = (fca) childAt).getUser()) != null && user.id == user2.id) {
                                            fcaVar.c(containsKey, true);
                                        }
                                    }
                                    o61 o61Var = w25Var.W1;
                                    if (o61Var != null) {
                                        o61Var.c(linkedHashMap.size(), true);
                                        o61Var.setEnabled(!linkedHashMap.isEmpty());
                                        break;
                                    }
                                } else {
                                    TLRPC.User user3 = (TLRPC.User) obj4;
                                    bm.w1(w25Var.l2);
                                    if (w25Var.O1) {
                                        x8b x8bVar = new x8b(w25Var.getContext(), w25Var.H0, user3, new l25(w25Var, b4));
                                        if (!bm.R1()) {
                                            x8bVar.U(w25Var.f1);
                                        }
                                        x8bVar.show();
                                        break;
                                    } else if (wlc.b(user3.id)) {
                                        o40.w(ki6.a0(null, null, 2131743300, si3.s(user3.id)), new m41(my0Var, w25Var.H0), R.raw.error, 36);
                                        break;
                                    } else {
                                        s35 s35Var = new s35(w25Var.getContext(), w25Var.a, user3.id, xo0.d(xo0.c(1, w25Var.d2)), new m25(w25Var, false ? (byte) 1 : (byte) 0));
                                        long j = user3.id;
                                        xk0 xk0Var = w25Var.P1;
                                        if (xk0Var != null && xk0Var.a(j)) {
                                            z = true;
                                        }
                                        s35Var.V0(z);
                                        s35Var.show();
                                        break;
                                    }
                                }
                            }
                        }
                    } else {
                        dk.l(w25Var.getContext(), ki6.M0(2131751197, null), ki6.M0(2131751202, null), null, new m25(w25Var, b3), new l25(w25Var, b2), false, false, w25Var.H0).O2();
                        break;
                    }
                }
                break;
            case 2:
                vd8 vd8Var = (vd8) qv7Var;
                dg6 dg6Var = (dg6) view;
                ig6 ig6Var = dg6Var.L;
                v06 I = v06.I((hmb) obj, new s83(), view);
                I.p(15, -1, ki6.a0(null, null, 2131748526, ki6.x(ig6Var.d, true)));
                I.k();
                I.b(R.drawable.msg_openprofile, ki6.M0(2131747428, null), new d86((smb) obj2, ig6Var, (byte) 10), false);
                I.l(R.drawable.msg_copy, ki6.M0(2131751726, null), new d86(vd8Var, dg6Var, (byte) 11), !ig6Var.e);
                I.l(R.drawable.msg_delete, ki6.M0(2131751557, null), new d86(vd8Var, ig6Var, (byte) 12), vd8Var.N == ilc.h(vd8Var.O).e() || vd8Var.e());
                I.c0();
                break;
            case 3:
                ((h49) qv7Var).p0((Context) obj2, (String) obj, view, i);
                break;
            case 4:
                taa taaVar = (taa) qv7Var;
                cnc cncVar = (cnc) obj;
                s83 s83Var = (s83) obj2;
                if (view instanceof hoa) {
                    db7 message = ((hoa) view).getMessage();
                    if (message != null) {
                        lt3.q(taaVar.a).v(taaVar);
                        if (taaVar.X1 != null) {
                            xf4.H(taaVar.a).g(taaVar.X1.F0());
                            taaVar.X1 = null;
                        }
                        if (!message.y0 && !message.z0) {
                            String T0 = message.T0();
                            if (!TextUtils.isEmpty(T0)) {
                                taaVar.X1 = message;
                                lt3.q(taaVar.a).a(T0, message, taaVar);
                                xf4.H(taaVar.a).Z(message.F0(), message, 1, 0);
                                break;
                            }
                        } else {
                            taaVar.W1.a(message);
                            taa taaVar2 = taaVar.R1;
                            if (taaVar2 != null) {
                                taaVar2.dismiss();
                            }
                            taaVar.dismiss();
                            break;
                        }
                    }
                } else {
                    kic G3 = taaVar.f2.G(i - 1);
                    if (G3 != null) {
                        int i6 = G3.d;
                        if (i6 == 1) {
                            new taa(taaVar.getContext(), true, taaVar, cncVar, s83Var).show();
                            break;
                        } else if (i6 == 2) {
                            taaVar.V1.b();
                            break;
                        } else if (i6 == 3) {
                            taaVar.X0();
                            break;
                        } else if (i6 == 4) {
                            taaVar.W0();
                            break;
                        }
                    }
                }
                break;
            default:
                xib xibVar = (xib) qv7Var;
                Context context2 = (Context) obj2;
                olb olbVar = (olb) obj;
                ax3 ax3Var = xibVar.Q1;
                ax3 ax3Var2 = xibVar.P1;
                kic G4 = xibVar.O1.G(i - 1);
                if (G4 != null) {
                    if (G4.J(vib.class) && (webPage = xibVar.X1) != null && !xib.W0(webPage)) {
                        rib ribVar = new rib(context2, xibVar.a);
                        zc6 zc6Var = new zc6();
                        zc6Var.c = ax3Var2.d.getText().toString();
                        zc6Var.b = xibVar.d2 ? ax3Var.d.getText().toString() : null;
                        TLRPC.WebPage webPage2 = xibVar.X1;
                        zc6Var.d = webPage2;
                        zc6Var.e = xibVar.f2;
                        zc6Var.f = xibVar.e2;
                        kp9 kp9Var = new kp9(xibVar, (byte) 18);
                        ribVar.H = zc6Var;
                        int i7 = (webPage2 == null || (webPage2.photo == null && !db7.M4(webPage2.document))) ? 8 : 0;
                        ec7 ec7Var = ribVar.y;
                        ec7Var.setVisibility(i7);
                        ribVar.f.b(ribVar.a, zc6Var, false);
                        ribVar.x.a(!zc6Var.f, false);
                        ec7Var.a(!zc6Var.e, false);
                        ribVar.I = kp9Var;
                        ribVar.e.setImageDrawable(new wm5(olbVar, (byte) 7));
                        ribVar.show();
                        break;
                    } else if (G4.d == 2 && (view instanceof evb)) {
                        boolean z2 = !xibVar.d2;
                        xibVar.d2 = z2;
                        ((evb) view).setChecked(z2);
                        xibVar.O1.O(true);
                        if (xibVar.d2) {
                            ax3Var.requestFocus();
                            break;
                        } else {
                            ax3Var2.requestFocus();
                            break;
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ is(qv7 qv7Var, Context context, Object obj, byte b) {
        this.a = b;
        this.b = qv7Var;
        this.d = context;
        this.c = obj;
    }
}
