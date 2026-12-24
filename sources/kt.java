// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.LinkedHashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kt implements io9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f38 b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ kt(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = (f38) obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // io9
    public final void d(int i, View view) {
        rla rlaVar;
        TLRPC.User user;
        TLRPC.WebPage webPage;
        byte b = this.a;
        byte b2 = 20;
        byte b3 = 3;
        byte b4 = 2;
        Object obj = this.c;
        Object obj2 = this.d;
        f38 f38Var = this.b;
        boolean z = false;
        z = false;
        byte b5 = 1;
        switch (b) {
            case 0:
                qt qtVar = (qt) f38Var;
                e eVar = (e) obj;
                Context context = (Context) obj2;
                pt ptVar = (pt) view;
                lf6 lf6Var = (lf6) qtVar.i3.get(i);
                if (!lf6Var.e || hwc.n()) {
                    if (!lgf.a(lf6Var)) {
                        nt ntVar = new nt(context);
                        ntVar.a = i;
                        qtVar.j3.v0(ntVar);
                        lgf.b(lf6Var);
                        int i2 = pt.h;
                        ptVar.b(true, true);
                        for (int i3 = 0; i3 < qtVar.getChildCount(); i3++) {
                            pt ptVar2 = (pt) qtVar.getChildAt(i3);
                            if (ptVar2 != ptVar) {
                                ptVar2.b(false, true);
                            }
                        }
                        j38.e().k(j38.Y4, 5, lf6Var);
                        break;
                    }
                } else {
                    eVar.showDialog(new z19(eVar, 10, true));
                    break;
                }
                break;
            case 1:
                g85 g85Var = (g85) f38Var;
                LinkedHashMap linkedHashMap = g85Var.Y1;
                e85 e85Var = (e85) obj;
                c85 c85Var = (c85) obj2;
                zz0 zz0Var = g85Var.c;
                htc G = g85Var.h2.G(i - 1);
                if (G != null) {
                    if (G.d != 1 || G.a != 3) {
                        if (e85Var != null) {
                            if (G.J(d85.class)) {
                                g85Var.e1(G.d);
                                break;
                            } else {
                                Object obj3 = G.H;
                                if (obj3 instanceof TLRPC.User) {
                                    g85Var.e1(((TLRPC.User) obj3).id);
                                    break;
                                } else if (obj3 instanceof TLRPC.Chat) {
                                    g85Var.e1(-((TLRPC.Chat) obj3).id);
                                    break;
                                }
                            }
                        } else {
                            Object obj4 = G.H;
                            if (obj4 instanceof TLRPC.User) {
                                if (c85Var != null) {
                                    TLRPC.User user2 = (TLRPC.User) obj4;
                                    uo9 uo9Var = g85Var.m1;
                                    if (linkedHashMap.remove(Long.valueOf(user2.id)) == null) {
                                        int size = linkedHashMap.size();
                                        g85Var.T1.getClass();
                                        if (size >= 10) {
                                            new d61(zz0Var, g85Var.K0).Q(R.raw.chats_infotip, 36, xo6.G(10, "BotMultiContactsSelectorLimit", new Object[0])).k(true);
                                            try {
                                                zz0Var.performHapticFeedback(3, 2);
                                                break;
                                            } catch (Exception unused) {
                                                return;
                                            }
                                        } else {
                                            linkedHashMap.put(Long.valueOf(user2.id), user2);
                                        }
                                    }
                                    boolean containsKey = linkedHashMap.containsKey(Long.valueOf(user2.id));
                                    for (int i4 = 0; i4 < g85Var.h2.H.size(); i4++) {
                                        htc G2 = g85Var.h2.G(i4);
                                        if (G2 != null && (G2.H instanceof TLRPC.User) && G2.y == user2.id) {
                                            G2.e = containsKey;
                                        }
                                    }
                                    for (int i5 = 0; i5 < uo9Var.getChildCount(); i5++) {
                                        View childAt = uo9Var.getChildAt(i5);
                                        if ((childAt instanceof rla) && (user = (rlaVar = (rla) childAt).getUser()) != null && user.id == user2.id) {
                                            rlaVar.c(containsKey, true);
                                        }
                                    }
                                    f81 f81Var = g85Var.Z1;
                                    if (f81Var != null) {
                                        f81Var.c(linkedHashMap.size(), true);
                                        f81Var.setEnabled(!linkedHashMap.isEmpty());
                                        break;
                                    }
                                } else {
                                    TLRPC.User user3 = (TLRPC.User) obj4;
                                    cn.x1(g85Var.o2);
                                    if (g85Var.R1) {
                                        nib nibVar = new nib(g85Var.getContext(), g85Var.K0, user3, new w75(g85Var, b5));
                                        if (!cn.S1()) {
                                            nibVar.U(g85Var.i1);
                                        }
                                        nibVar.show();
                                        break;
                                    } else if (uwc.b(user3.id)) {
                                        y50.w(xo6.a0(null, null, 2131743188, km3.s(user3.id)), new d61(zz0Var, g85Var.K0), R.raw.error, 36);
                                        break;
                                    } else {
                                        c95 c95Var = new c95(g85Var.getContext(), g85Var.a, user3.id, nq0.d(nq0.c(1, g85Var.g2)), new x75(g85Var, false ? (byte) 1 : (byte) 0));
                                        long j = user3.id;
                                        im0 im0Var = g85Var.S1;
                                        if (im0Var != null && im0Var.a(j)) {
                                            z = true;
                                        }
                                        c95Var.W0(z);
                                        c95Var.show();
                                        break;
                                    }
                                }
                            }
                        }
                    } else {
                        el.l(g85Var.getContext(), xo6.M0(2131751161, null), xo6.M0(2131751166, null), null, new x75(g85Var, b4), new w75(g85Var, b3), false, false, g85Var.K0).w1();
                        break;
                    }
                }
                break;
            case 2:
                yl8 yl8Var = (yl8) f38Var;
                qm6 qm6Var = (qm6) view;
                vm6 vm6Var = qm6Var.O;
                g76 I = g76.I((awb) obj, new cb3(), view);
                I.p(15, -1, xo6.a0(null, null, 2131748444, xo6.x(vm6Var.d, true)));
                I.k();
                I.b(R.drawable.msg_openprofile, xo6.M0(2131747348, null), new pc6((lwb) obj2, vm6Var, (byte) 19), false);
                I.l(R.drawable.msg_copy, xo6.M0(2131751690, null), new pc6(yl8Var, qm6Var, (byte) 20), !vm6Var.e);
                I.l(R.drawable.msg_delete, xo6.M0(2131751521, null), new pc6(yl8Var, vm6Var, (byte) 21), yl8Var.Q == hwc.h(yl8Var.R).e() || yl8Var.e());
                I.c0();
                break;
            case 3:
                ((rc9) f38Var).w0((Context) obj2, (String) obj, view, i);
                break;
            case 4:
                cka ckaVar = (cka) f38Var;
                kyc kycVar = (kyc) obj;
                cb3 cb3Var = (cb3) obj2;
                if (view instanceof wxa) {
                    fi7 message = ((wxa) view).getMessage();
                    if (message != null) {
                        ix3.q(ckaVar.a).v(ckaVar);
                        if (ckaVar.a2 != null) {
                            ok4.I(ckaVar.a).g(ckaVar.a2.I0());
                            ckaVar.a2 = null;
                        }
                        if (!message.y0 && !message.z0) {
                            String W0 = message.W0();
                            if (!TextUtils.isEmpty(W0)) {
                                ckaVar.a2 = message;
                                ix3.q(ckaVar.a).a(W0, message, ckaVar);
                                ok4.I(ckaVar.a).a0(message.I0(), message, 1, 0);
                                break;
                            }
                        } else {
                            ckaVar.Z1.a(message);
                            cka ckaVar2 = ckaVar.U1;
                            if (ckaVar2 != null) {
                                ckaVar2.dismiss();
                            }
                            ckaVar.dismiss();
                            break;
                        }
                    }
                } else {
                    htc G3 = ckaVar.i2.G(i - 1);
                    if (G3 != null) {
                        int i6 = G3.d;
                        if (i6 == 1) {
                            new cka(ckaVar.getContext(), true, ckaVar, kycVar, cb3Var).show();
                            break;
                        } else if (i6 == 2) {
                            ckaVar.Y1.b();
                            break;
                        } else if (i6 == 3) {
                            ckaVar.Y0();
                            break;
                        } else if (i6 == 4) {
                            ckaVar.X0();
                            break;
                        }
                    }
                }
                break;
            default:
                qsb qsbVar = (qsb) f38Var;
                Context context2 = (Context) obj2;
                ivb ivbVar = (ivb) obj;
                v04 v04Var = qsbVar.T1;
                v04 v04Var2 = qsbVar.S1;
                htc G4 = qsbVar.R1.G(i - 1);
                if (G4 != null) {
                    if (G4.J(osb.class) && (webPage = qsbVar.a2) != null && !qsb.X0(webPage)) {
                        ksb ksbVar = new ksb(context2, qsbVar.a);
                        mj6 mj6Var = new mj6();
                        mj6Var.c = v04Var2.d.getText().toString();
                        mj6Var.b = qsbVar.g2 ? v04Var.d.getText().toString() : null;
                        TLRPC.WebPage webPage2 = qsbVar.a2;
                        mj6Var.d = webPage2;
                        mj6Var.e = qsbVar.i2;
                        mj6Var.f = qsbVar.h2;
                        fz9 fz9Var = new fz9(qsbVar, b2);
                        ksbVar.K = mj6Var;
                        int i7 = (webPage2 == null || (webPage2.photo == null && !fi7.W4(webPage2.document))) ? 8 : 0;
                        fj7 fj7Var = ksbVar.y;
                        fj7Var.setVisibility(i7);
                        ksbVar.f.b(ksbVar.a, mj6Var, false);
                        ksbVar.x.a(!mj6Var.f, false);
                        fj7Var.a(!mj6Var.e, false);
                        ksbVar.L = fz9Var;
                        ksbVar.e.setImageDrawable(new vs5(ivbVar, (byte) 7));
                        ksbVar.show();
                        break;
                    } else if (G4.d == 2 && (view instanceof g5c)) {
                        boolean z2 = !qsbVar.g2;
                        qsbVar.g2 = z2;
                        ((g5c) view).setChecked(z2);
                        qsbVar.R1.O(true);
                        if (qsbVar.g2) {
                            v04Var.requestFocus();
                            break;
                        } else {
                            v04Var2.requestFocus();
                            break;
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ kt(f38 f38Var, Context context, Object obj, byte b) {
        this.a = b;
        this.b = f38Var;
        this.d = context;
        this.c = obj;
    }
}
