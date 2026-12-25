// default package

import java.util.ArrayList;
import java.util.List;
import org.telegram.tlgen.TLMethod_wallet_sendTransfer;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class de5 implements zwc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ de5(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e2  */
    @Override // zwc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        bn3 bn3Var;
        to3 to3Var;
        e eVar;
        dx5 parentLayout;
        byte b = this.a;
        Object obj5 = this.c;
        Object obj6 = this.b;
        switch (b) {
            case 0:
                c cVar = (c) obj6;
                kfd kfdVar = (kfd) obj5;
                TLMethod_wallet_sendTransfer tLMethod_wallet_sendTransfer = (TLMethod_wallet_sendTransfer) obj;
                ue5 ue5Var = (ue5) obj2;
                byte[] bArr = (byte[]) obj3;
                String str = (String) obj4;
                if (tLMethod_wallet_sendTransfer != null && ue5Var != null && bArr != null) {
                    c.V("prepare disable backup: transfer ready, initing storage with new secret phrase!");
                    re5 re5Var = new re5();
                    re5Var.c = bArr;
                    re5Var.b = ue5Var.b();
                    re5Var.a = tLMethod_wallet_sendTransfer;
                    cVar.c.q(yuc.h(cVar.a).e(), bArr, ue5Var, new fe5(cVar, re5Var, kfdVar));
                    break;
                } else {
                    c.o("prepare disable backup, failed to prepare transfer: ".concat(str == null ? "NULL_ERROR" : str));
                    if (str == null) {
                        str = "NULL_ERROR";
                    }
                    kfdVar.a(null, str);
                    break;
                }
            case 1:
                jm8 jm8Var = (jm8) obj6;
                uub uubVar = (uub) obj5;
                Long l = (Long) obj;
                Runnable runnable = (Runnable) obj2;
                Boolean bool = (Boolean) obj3;
                Long l2 = (Long) obj4;
                nvb nvbVar = jm8Var.n0;
                if (!bool.booleanValue()) {
                    long currentTimeMillis = System.currentTimeMillis();
                    u50 u50Var = jm8Var.q2;
                    if (u50Var == null || ((mvb) u50Var.c) != null) {
                        mvb mvbVar = (mvb) u50Var.c;
                        mvbVar.firstFrameRendered = false;
                        u50Var.a = false;
                        mvbVar.setOnReadyListener(new wk8(runnable, currentTimeMillis, null == true ? 1 : 0));
                        ((evb) jm8Var.u1).g(false);
                        yi9 yi9Var = jm8Var.d0;
                        if (yi9Var != null) {
                            yi9Var.setAnimation(jm8Var.b1.u);
                        }
                        if (jm8Var.v2 > 0 && l.longValue() > jm8Var.v2 - 1400) {
                            l = 0L;
                        }
                        jm8Var.I0(l.longValue(), true);
                        jm8Var.x3 = false;
                        cn.h3(runnable, 400L);
                        if (bool.booleanValue()) {
                            jm8Var.W0(false);
                            break;
                        }
                    } else {
                        ((evb) jm8Var.u1).g(false);
                        jm8Var.setActive(true);
                        jm8Var.x3 = false;
                        jm8Var.M0 = new dy2(runnable, (byte) 4);
                        if (bool.booleanValue()) {
                            jm8Var.W0(false);
                        }
                        cn.h3(runnable, 400L);
                        break;
                    }
                } else {
                    e eVar2 = nvbVar.f;
                    if (eVar2 != null && (parentLayout = eVar2.getParentLayout()) != null) {
                        List fragmentStack = parentLayout.getFragmentStack();
                        ArrayList arrayList = new ArrayList();
                        for (int size = fragmentStack.size() - 1; size >= 0; size--) {
                            e eVar3 = (e) fragmentStack.get(size);
                            if (eVar3 instanceof eq3) {
                                eq3 eq3Var = (eq3) eVar3;
                                eq3Var.n3();
                                to3 to3Var2 = eq3Var.I0;
                                bn3 e = to3Var2 != null ? to3Var2.e(l2.longValue()) : null;
                                for (int i = 0; i < arrayList.size(); i++) {
                                    ((ActionBarLayout) parentLayout).c0((e) arrayList.get(i), false);
                                }
                                bn3Var = e;
                                to3Var = to3Var2;
                                eVar = nvbVar.f;
                                if (eVar != null) {
                                    eVar.clearSheets();
                                }
                                nvbVar.z();
                                jm8Var.x3 = false;
                                if (to3Var != null || !to3Var.k(l2.longValue())) {
                                    uubVar.Y(pub.c(bn3Var));
                                    cn.h3(runnable, 400L);
                                    break;
                                } else {
                                    to3Var.f0.add(new fz7((Object) bn3Var, (Object) to3Var, (Object) l2, (Object) uubVar, (Object) runnable, (byte) 6));
                                    break;
                                }
                            } else {
                                arrayList.add(eVar3);
                            }
                        }
                    }
                    bn3Var = null;
                    to3Var = null;
                    eVar = nvbVar.f;
                    if (eVar != null) {
                    }
                    nvbVar.z();
                    jm8Var.x3 = false;
                    if (to3Var != null) {
                    }
                    uubVar.Y(pub.c(bn3Var));
                    cn.h3(runnable, 400L);
                }
                break;
            default:
                m0b m0bVar = (m0b) obj6;
                v79 v79Var = (v79) obj5;
                ArrayList arrayList2 = (ArrayList) obj;
                int i2 = m0bVar.d;
                cq7.w1(i2).p4((ArrayList) obj2, true);
                cq7.w1(i2).i4((ArrayList) obj3, true);
                rn.g(i2).d((ArrayList) obj4);
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    qh7 qh7Var = (qh7) arrayList2.get(i3);
                    if (qh7Var.J2() && qh7Var.k.reactions != null) {
                        qh7Var.V2 = true;
                    }
                    qh7Var.Y5(m0bVar.x, true);
                    m0bVar.n.add(qh7Var);
                }
                m0bVar.G(true);
                cn.h3(v79Var, 540L);
                break;
        }
    }
}
