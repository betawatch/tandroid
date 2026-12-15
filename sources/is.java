// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.LinkedHashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class is implements sf9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ov7 b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ is(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = (ov7) obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // sf9
    public final void c(int i, View view) {
        dca dcaVar;
        TLRPC.User user;
        TLRPC.WebPage webPage;
        byte b = this.a;
        byte b2 = 3;
        byte b3 = 2;
        Object obj = this.c;
        Object obj2 = this.d;
        ov7 ov7Var = this.b;
        boolean z = false;
        z = false;
        byte b4 = 1;
        switch (b) {
            case 0:
                os osVar = (os) ov7Var;
                e eVar = (e) obj;
                Context context = (Context) obj2;
                ns nsVar = (ns) view;
                w86 w86Var = (w86) osVar.g3.get(i);
                if (!w86Var.e || glc.n()) {
                    if (!g3f.a(w86Var)) {
                        ls lsVar = new ls(context);
                        lsVar.a = i;
                        osVar.h3.v0(lsVar);
                        g3f.b(w86Var);
                        int i2 = ns.h;
                        nsVar.b(true, true);
                        for (int i3 = 0; i3 < osVar.getChildCount(); i3++) {
                            ns nsVar2 = (ns) osVar.getChildAt(i3);
                            if (nsVar2 != nsVar) {
                                nsVar2.b(false, true);
                            }
                        }
                        sv7.e().k(sv7.U4, 5, w86Var);
                        break;
                    }
                } else {
                    eVar.showDialog(new st8(eVar, 10, true));
                    break;
                }
                break;
            case 1:
                u25 u25Var = (u25) ov7Var;
                LinkedHashMap linkedHashMap = u25Var.V1;
                s25 s25Var = (s25) obj;
                q25 q25Var = (q25) obj2;
                my0 my0Var = u25Var.c;
                iic G = u25Var.e2.G(i - 1);
                if (G != null) {
                    if (G.d != 1 || G.a != 3) {
                        if (s25Var != null) {
                            if (G.J(r25.class)) {
                                u25Var.c1(G.d);
                                break;
                            } else {
                                Object obj3 = G.H;
                                if (obj3 instanceof TLRPC.User) {
                                    u25Var.c1(((TLRPC.User) obj3).id);
                                    break;
                                } else if (obj3 instanceof TLRPC.Chat) {
                                    u25Var.c1(-((TLRPC.Chat) obj3).id);
                                    break;
                                }
                            }
                        } else {
                            Object obj4 = G.H;
                            if (obj4 instanceof TLRPC.User) {
                                if (q25Var != null) {
                                    TLRPC.User user2 = (TLRPC.User) obj4;
                                    eg9 eg9Var = u25Var.j1;
                                    if (linkedHashMap.remove(Long.valueOf(user2.id)) == null) {
                                        int size = linkedHashMap.size();
                                        u25Var.Q1.getClass();
                                        if (size >= 10) {
                                            new m41(my0Var, u25Var.H0).Q(R.raw.chats_infotip, 36, ii6.G(10, "BotMultiContactsSelectorLimit", new Object[0])).k(true);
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
                                    for (int i4 = 0; i4 < u25Var.e2.E.size(); i4++) {
                                        iic G2 = u25Var.e2.G(i4);
                                        if (G2 != null && (G2.H instanceof TLRPC.User) && G2.y == user2.id) {
                                            G2.e = containsKey;
                                        }
                                    }
                                    for (int i5 = 0; i5 < eg9Var.getChildCount(); i5++) {
                                        View childAt = eg9Var.getChildAt(i5);
                                        if ((childAt instanceof dca) && (user = (dcaVar = (dca) childAt).getUser()) != null && user.id == user2.id) {
                                            dcaVar.c(containsKey, true);
                                        }
                                    }
                                    o61 o61Var = u25Var.W1;
                                    if (o61Var != null) {
                                        o61Var.c(linkedHashMap.size(), true);
                                        o61Var.setEnabled(!linkedHashMap.isEmpty());
                                        break;
                                    }
                                } else {
                                    TLRPC.User user3 = (TLRPC.User) obj4;
                                    bm.w1(u25Var.l2);
                                    if (u25Var.O1) {
                                        u8b u8bVar = new u8b(u25Var.getContext(), u25Var.H0, user3, new j25(u25Var, b4));
                                        if (!bm.R1()) {
                                            u8bVar.U(u25Var.f1);
                                        }
                                        u8bVar.show();
                                        break;
                                    } else if (tlc.b(user3.id)) {
                                        o40.w(ii6.a0(null, null, 2131743300, si3.s(user3.id)), new m41(my0Var, u25Var.H0), R.raw.error, 36);
                                        break;
                                    } else {
                                        q35 q35Var = new q35(u25Var.getContext(), u25Var.a, user3.id, xo0.d(xo0.c(1, u25Var.d2)), new k25(u25Var, false ? (byte) 1 : (byte) 0));
                                        long j = user3.id;
                                        xk0 xk0Var = u25Var.P1;
                                        if (xk0Var != null && xk0Var.a(j)) {
                                            z = true;
                                        }
                                        q35Var.V0(z);
                                        q35Var.show();
                                        break;
                                    }
                                }
                            }
                        }
                    } else {
                        dk.l(u25Var.getContext(), ii6.M0(2131751197, null), ii6.M0(2131751202, null), null, new k25(u25Var, b3), new j25(u25Var, b2), false, false, u25Var.H0).O2();
                        break;
                    }
                }
                break;
            case 2:
                td8 td8Var = (td8) ov7Var;
                bg6 bg6Var = (bg6) view;
                gg6 gg6Var = bg6Var.L;
                t06 I = t06.I((fmb) obj, new s83(), view);
                I.p(15, -1, ii6.a0(null, null, 2131748526, ii6.x(gg6Var.d, true)));
                I.k();
                I.b(R.drawable.msg_openprofile, ii6.M0(2131747428, null), new a86((qmb) obj2, gg6Var, (byte) 10), false);
                I.l(R.drawable.msg_copy, ii6.M0(2131751726, null), new a86(td8Var, bg6Var, (byte) 11), !gg6Var.e);
                I.l(R.drawable.msg_delete, ii6.M0(2131751557, null), new a86(td8Var, gg6Var, (byte) 12), td8Var.N == glc.h(td8Var.O).e() || td8Var.e());
                I.c0();
                break;
            case 3:
                ((f49) ov7Var).p0((Context) obj2, (String) obj, view, i);
                break;
            case 4:
                raa raaVar = (raa) ov7Var;
                zmc zmcVar = (zmc) obj;
                s83 s83Var = (s83) obj2;
                if (view instanceof foa) {
                    bb7 message = ((foa) view).getMessage();
                    if (message != null) {
                        lt3.q(raaVar.a).v(raaVar);
                        if (raaVar.X1 != null) {
                            xf4.H(raaVar.a).g(raaVar.X1.F0());
                            raaVar.X1 = null;
                        }
                        if (!message.y0 && !message.z0) {
                            String T0 = message.T0();
                            if (!TextUtils.isEmpty(T0)) {
                                raaVar.X1 = message;
                                lt3.q(raaVar.a).a(T0, message, raaVar);
                                xf4.H(raaVar.a).Z(message.F0(), message, 1, 0);
                                break;
                            }
                        } else {
                            raaVar.W1.a(message);
                            raa raaVar2 = raaVar.R1;
                            if (raaVar2 != null) {
                                raaVar2.dismiss();
                            }
                            raaVar.dismiss();
                            break;
                        }
                    }
                } else {
                    iic G3 = raaVar.f2.G(i - 1);
                    if (G3 != null) {
                        int i6 = G3.d;
                        if (i6 == 1) {
                            new raa(raaVar.getContext(), true, raaVar, zmcVar, s83Var).show();
                            break;
                        } else if (i6 == 2) {
                            raaVar.V1.b();
                            break;
                        } else if (i6 == 3) {
                            raaVar.X0();
                            break;
                        } else if (i6 == 4) {
                            raaVar.W0();
                            break;
                        }
                    }
                }
                break;
            default:
                vib vibVar = (vib) ov7Var;
                Context context2 = (Context) obj2;
                mlb mlbVar = (mlb) obj;
                ax3 ax3Var = vibVar.Q1;
                ax3 ax3Var2 = vibVar.P1;
                iic G4 = vibVar.O1.G(i - 1);
                if (G4 != null) {
                    if (G4.J(tib.class) && (webPage = vibVar.X1) != null && !vib.W0(webPage)) {
                        pib pibVar = new pib(context2, vibVar.a);
                        xc6 xc6Var = new xc6();
                        xc6Var.c = ax3Var2.d.getText().toString();
                        xc6Var.b = vibVar.d2 ? ax3Var.d.getText().toString() : null;
                        TLRPC.WebPage webPage2 = vibVar.X1;
                        xc6Var.d = webPage2;
                        xc6Var.e = vibVar.f2;
                        xc6Var.f = vibVar.e2;
                        ip9 ip9Var = new ip9(vibVar, (byte) 18);
                        pibVar.H = xc6Var;
                        int i7 = (webPage2 == null || (webPage2.photo == null && !bb7.M4(webPage2.document))) ? 8 : 0;
                        cc7 cc7Var = pibVar.y;
                        cc7Var.setVisibility(i7);
                        pibVar.f.b(pibVar.a, xc6Var, false);
                        pibVar.x.a(!xc6Var.f, false);
                        cc7Var.a(!xc6Var.e, false);
                        pibVar.I = ip9Var;
                        pibVar.e.setImageDrawable(new um5(mlbVar, (byte) 7));
                        pibVar.show();
                        break;
                    } else if (G4.d == 2 && (view instanceof cvb)) {
                        boolean z2 = !vibVar.d2;
                        vibVar.d2 = z2;
                        ((cvb) view).setChecked(z2);
                        vibVar.O1.O(true);
                        if (vibVar.d2) {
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

    public /* synthetic */ is(ov7 ov7Var, Context context, Object obj, byte b) {
        this.a = b;
        this.b = ov7Var;
        this.d = context;
        this.c = obj;
    }
}
