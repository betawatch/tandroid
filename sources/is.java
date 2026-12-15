// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.LinkedHashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class is implements rf9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nv7 b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ is(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = (nv7) obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // rf9
    public final void c(int i, View view) {
        cca ccaVar;
        TLRPC.User user;
        TLRPC.WebPage webPage;
        byte b = this.a;
        byte b2 = 3;
        byte b3 = 2;
        Object obj = this.c;
        Object obj2 = this.d;
        nv7 nv7Var = this.b;
        boolean z = false;
        z = false;
        byte b4 = 1;
        switch (b) {
            case 0:
                os osVar = (os) nv7Var;
                e eVar = (e) obj;
                Context context = (Context) obj2;
                ns nsVar = (ns) view;
                v86 v86Var = (v86) osVar.g3.get(i);
                if (!v86Var.e || dlc.n()) {
                    if (!e3f.a(v86Var)) {
                        ls lsVar = new ls(context);
                        lsVar.a = i;
                        osVar.h3.v0(lsVar);
                        e3f.b(v86Var);
                        int i2 = ns.h;
                        nsVar.b(true, true);
                        for (int i3 = 0; i3 < osVar.getChildCount(); i3++) {
                            ns nsVar2 = (ns) osVar.getChildAt(i3);
                            if (nsVar2 != nsVar) {
                                nsVar2.b(false, true);
                            }
                        }
                        rv7.e().k(rv7.U4, 5, v86Var);
                        break;
                    }
                } else {
                    eVar.showDialog(new rt8(eVar, 10, true));
                    break;
                }
                break;
            case 1:
                t25 t25Var = (t25) nv7Var;
                LinkedHashMap linkedHashMap = t25Var.V1;
                r25 r25Var = (r25) obj;
                p25 p25Var = (p25) obj2;
                my0 my0Var = t25Var.c;
                gic G = t25Var.e2.G(i - 1);
                if (G != null) {
                    if (G.d != 1 || G.a != 3) {
                        if (r25Var != null) {
                            if (G.J(q25.class)) {
                                t25Var.c1(G.d);
                                break;
                            } else {
                                Object obj3 = G.H;
                                if (obj3 instanceof TLRPC.User) {
                                    t25Var.c1(((TLRPC.User) obj3).id);
                                    break;
                                } else if (obj3 instanceof TLRPC.Chat) {
                                    t25Var.c1(-((TLRPC.Chat) obj3).id);
                                    break;
                                }
                            }
                        } else {
                            Object obj4 = G.H;
                            if (obj4 instanceof TLRPC.User) {
                                if (p25Var != null) {
                                    TLRPC.User user2 = (TLRPC.User) obj4;
                                    dg9 dg9Var = t25Var.j1;
                                    if (linkedHashMap.remove(Long.valueOf(user2.id)) == null) {
                                        int size = linkedHashMap.size();
                                        t25Var.Q1.getClass();
                                        if (size >= 10) {
                                            new m41(my0Var, t25Var.H0).Q(R.raw.chats_infotip, 36, hi6.G(10, "BotMultiContactsSelectorLimit", new Object[0])).k(true);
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
                                    for (int i4 = 0; i4 < t25Var.e2.E.size(); i4++) {
                                        gic G2 = t25Var.e2.G(i4);
                                        if (G2 != null && (G2.H instanceof TLRPC.User) && G2.y == user2.id) {
                                            G2.e = containsKey;
                                        }
                                    }
                                    for (int i5 = 0; i5 < dg9Var.getChildCount(); i5++) {
                                        View childAt = dg9Var.getChildAt(i5);
                                        if ((childAt instanceof cca) && (user = (ccaVar = (cca) childAt).getUser()) != null && user.id == user2.id) {
                                            ccaVar.c(containsKey, true);
                                        }
                                    }
                                    o61 o61Var = t25Var.W1;
                                    if (o61Var != null) {
                                        o61Var.c(linkedHashMap.size(), true);
                                        o61Var.setEnabled(!linkedHashMap.isEmpty());
                                        break;
                                    }
                                } else {
                                    TLRPC.User user3 = (TLRPC.User) obj4;
                                    bm.w1(t25Var.l2);
                                    if (t25Var.O1) {
                                        t8b t8bVar = new t8b(t25Var.getContext(), t25Var.H0, user3, new i25(t25Var, b4));
                                        if (!bm.R1()) {
                                            t8bVar.U(t25Var.f1);
                                        }
                                        t8bVar.show();
                                        break;
                                    } else if (rlc.b(user3.id)) {
                                        o40.w(hi6.a0(null, null, 2131743300, si3.s(user3.id)), new m41(my0Var, t25Var.H0), R.raw.error, 36);
                                        break;
                                    } else {
                                        p35 p35Var = new p35(t25Var.getContext(), t25Var.a, user3.id, xo0.d(xo0.c(1, t25Var.d2)), new j25(t25Var, false ? (byte) 1 : (byte) 0));
                                        long j = user3.id;
                                        xk0 xk0Var = t25Var.P1;
                                        if (xk0Var != null && xk0Var.a(j)) {
                                            z = true;
                                        }
                                        p35Var.V0(z);
                                        p35Var.show();
                                        break;
                                    }
                                }
                            }
                        }
                    } else {
                        dk.l(t25Var.getContext(), hi6.M0(2131751197, null), hi6.M0(2131751202, null), null, new j25(t25Var, b3), new i25(t25Var, b2), false, false, t25Var.H0).O2();
                        break;
                    }
                }
                break;
            case 2:
                sd8 sd8Var = (sd8) nv7Var;
                ag6 ag6Var = (ag6) view;
                fg6 fg6Var = ag6Var.L;
                s06 I = s06.I((cmb) obj, new s83(), view);
                I.p(15, -1, hi6.a0(null, null, 2131748526, hi6.x(fg6Var.d, true)));
                I.k();
                I.b(R.drawable.msg_openprofile, hi6.M0(2131747428, null), new z76((nmb) obj2, fg6Var, (byte) 10), false);
                I.l(R.drawable.msg_copy, hi6.M0(2131751726, null), new z76(sd8Var, ag6Var, (byte) 11), !fg6Var.e);
                I.l(R.drawable.msg_delete, hi6.M0(2131751557, null), new z76(sd8Var, fg6Var, (byte) 12), sd8Var.N == dlc.h(sd8Var.O).e() || sd8Var.e());
                I.c0();
                break;
            case 3:
                ((e49) nv7Var).p0((Context) obj2, (String) obj, view, i);
                break;
            case 4:
                qaa qaaVar = (qaa) nv7Var;
                xmc xmcVar = (xmc) obj;
                s83 s83Var = (s83) obj2;
                if (view instanceof eoa) {
                    ab7 message = ((eoa) view).getMessage();
                    if (message != null) {
                        kt3.q(qaaVar.a).v(qaaVar);
                        if (qaaVar.X1 != null) {
                            wf4.H(qaaVar.a).g(qaaVar.X1.F0());
                            qaaVar.X1 = null;
                        }
                        if (!message.y0 && !message.z0) {
                            String T0 = message.T0();
                            if (!TextUtils.isEmpty(T0)) {
                                qaaVar.X1 = message;
                                kt3.q(qaaVar.a).a(T0, message, qaaVar);
                                wf4.H(qaaVar.a).Z(message.F0(), message, 1, 0);
                                break;
                            }
                        } else {
                            qaaVar.W1.a(message);
                            qaa qaaVar2 = qaaVar.R1;
                            if (qaaVar2 != null) {
                                qaaVar2.dismiss();
                            }
                            qaaVar.dismiss();
                            break;
                        }
                    }
                } else {
                    gic G3 = qaaVar.f2.G(i - 1);
                    if (G3 != null) {
                        int i6 = G3.d;
                        if (i6 == 1) {
                            new qaa(qaaVar.getContext(), true, qaaVar, xmcVar, s83Var).show();
                            break;
                        } else if (i6 == 2) {
                            qaaVar.V1.b();
                            break;
                        } else if (i6 == 3) {
                            qaaVar.X0();
                            break;
                        } else if (i6 == 4) {
                            qaaVar.W0();
                            break;
                        }
                    }
                }
                break;
            default:
                sib sibVar = (sib) nv7Var;
                Context context2 = (Context) obj2;
                jlb jlbVar = (jlb) obj;
                zw3 zw3Var = sibVar.Q1;
                zw3 zw3Var2 = sibVar.P1;
                gic G4 = sibVar.O1.G(i - 1);
                if (G4 != null) {
                    if (G4.J(qib.class) && (webPage = sibVar.X1) != null && !sib.W0(webPage)) {
                        mib mibVar = new mib(context2, sibVar.a);
                        wc6 wc6Var = new wc6();
                        wc6Var.c = zw3Var2.d.getText().toString();
                        wc6Var.b = sibVar.d2 ? zw3Var.d.getText().toString() : null;
                        TLRPC.WebPage webPage2 = sibVar.X1;
                        wc6Var.d = webPage2;
                        wc6Var.e = sibVar.f2;
                        wc6Var.f = sibVar.e2;
                        hp9 hp9Var = new hp9(sibVar, (byte) 18);
                        mibVar.H = wc6Var;
                        int i7 = (webPage2 == null || (webPage2.photo == null && !ab7.M4(webPage2.document))) ? 8 : 0;
                        bc7 bc7Var = mibVar.y;
                        bc7Var.setVisibility(i7);
                        mibVar.f.b(mibVar.a, wc6Var, false);
                        mibVar.x.a(!wc6Var.f, false);
                        bc7Var.a(!wc6Var.e, false);
                        mibVar.I = hp9Var;
                        mibVar.e.setImageDrawable(new tm5(jlbVar, (byte) 7));
                        mibVar.show();
                        break;
                    } else if (G4.d == 2 && (view instanceof avb)) {
                        boolean z2 = !sibVar.d2;
                        sibVar.d2 = z2;
                        ((avb) view).setChecked(z2);
                        sibVar.O1.O(true);
                        if (sibVar.d2) {
                            zw3Var.requestFocus();
                            break;
                        } else {
                            zw3Var2.requestFocus();
                            break;
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ is(nv7 nv7Var, Context context, Object obj, byte b) {
        this.a = b;
        this.b = nv7Var;
        this.d = context;
        this.c = obj;
    }
}
