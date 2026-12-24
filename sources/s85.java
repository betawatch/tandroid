// default package

import java.util.ArrayList;
import java.util.List;
import org.telegram.tlgen.TLMethod_wallet_sendTransfer;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class s85 implements zpc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ s85(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e2  */
    @Override // zpc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        jj3 jj3Var;
        cl3 cl3Var;
        e eVar;
        tr5 parentLayout;
        byte b = this.a;
        Object obj5 = this.c;
        Object obj6 = this.b;
        switch (b) {
            case 0:
                c cVar = (c) obj6;
                d7d d7dVar = (d7d) obj5;
                TLMethod_wallet_sendTransfer tLMethod_wallet_sendTransfer = (TLMethod_wallet_sendTransfer) obj;
                j95 j95Var = (j95) obj2;
                byte[] bArr = (byte[]) obj3;
                String str = (String) obj4;
                if (tLMethod_wallet_sendTransfer != null && j95Var != null && bArr != null) {
                    c.V("prepare disable backup: transfer ready, initing storage with new secret phrase!");
                    g95 g95Var = new g95();
                    g95Var.c = bArr;
                    g95Var.b = j95Var.b();
                    g95Var.a = tLMethod_wallet_sendTransfer;
                    cVar.c.q(znc.h(cVar.a).e(), bArr, j95Var, new w85(cVar, g95Var, d7dVar));
                    break;
                } else {
                    c.o("prepare disable backup, failed to prepare transfer: ".concat(str == null ? "NULL_ERROR" : str));
                    if (str == null) {
                        str = "NULL_ERROR";
                    }
                    d7dVar.a(null, str);
                    break;
                }
            case 1:
                vg8 vg8Var = (vg8) obj6;
                xnb xnbVar = (xnb) obj5;
                Long l = (Long) obj;
                Runnable runnable = (Runnable) obj2;
                Boolean bool = (Boolean) obj3;
                Long l2 = (Long) obj4;
                qob qobVar = vg8Var.k0;
                if (!bool.booleanValue()) {
                    long currentTimeMillis = System.currentTimeMillis();
                    k40 k40Var = vg8Var.n2;
                    if (k40Var == null || ((pob) k40Var.c) != null) {
                        pob pobVar = (pob) k40Var.c;
                        pobVar.firstFrameRendered = false;
                        k40Var.a = false;
                        pobVar.setOnReadyListener(new hf8(runnable, currentTimeMillis, null == true ? 1 : 0));
                        ((hob) vg8Var.r1).g(false);
                        fd9 fd9Var = vg8Var.a0;
                        if (fd9Var != null) {
                            fd9Var.setAnimation(vg8Var.Y0.u);
                        }
                        if (vg8Var.s2 > 0 && l.longValue() > vg8Var.s2 - 1400) {
                            l = 0L;
                        }
                        vg8Var.I0(l.longValue(), true);
                        vg8Var.u3 = false;
                        bm.h3(runnable, 400L);
                        if (bool.booleanValue()) {
                            vg8Var.W0(false);
                            break;
                        }
                    } else {
                        ((hob) vg8Var.r1).g(false);
                        vg8Var.setActive(true);
                        vg8Var.u3 = false;
                        vg8Var.J0 = new vv2(runnable, (byte) 4);
                        if (bool.booleanValue()) {
                            vg8Var.W0(false);
                        }
                        bm.h3(runnable, 400L);
                        break;
                    }
                } else {
                    e eVar2 = qobVar.f;
                    if (eVar2 != null && (parentLayout = eVar2.getParentLayout()) != null) {
                        List fragmentStack = parentLayout.getFragmentStack();
                        ArrayList arrayList = new ArrayList();
                        for (int size = fragmentStack.size() - 1; size >= 0; size--) {
                            e eVar3 = (e) fragmentStack.get(size);
                            if (eVar3 instanceof om3) {
                                om3 om3Var = (om3) eVar3;
                                om3Var.g3();
                                cl3 cl3Var2 = om3Var.F0;
                                jj3 e = cl3Var2 != null ? cl3Var2.e(l2.longValue()) : null;
                                for (int i = 0; i < arrayList.size(); i++) {
                                    ((ActionBarLayout) parentLayout).b0((e) arrayList.get(i), false);
                                }
                                jj3Var = e;
                                cl3Var = cl3Var2;
                                eVar = qobVar.f;
                                if (eVar != null) {
                                    eVar.clearSheets();
                                }
                                qobVar.z();
                                vg8Var.u3 = false;
                                if (cl3Var != null || !cl3Var.k(l2.longValue())) {
                                    xnbVar.Y(tnb.c(jj3Var));
                                    bm.h3(runnable, 400L);
                                    break;
                                } else {
                                    cl3Var.c0.add(new ht7((Object) jj3Var, (Object) cl3Var, (Object) l2, (Object) xnbVar, (Object) runnable, (byte) 6));
                                    break;
                                }
                            } else {
                                arrayList.add(eVar3);
                            }
                        }
                    }
                    jj3Var = null;
                    cl3Var = null;
                    eVar = qobVar.f;
                    if (eVar != null) {
                    }
                    qobVar.z();
                    vg8Var.u3 = false;
                    if (cl3Var != null) {
                    }
                    xnbVar.Y(tnb.c(jj3Var));
                    bm.h3(runnable, 400L);
                }
                break;
            default:
                wta wtaVar = (wta) obj6;
                b29 b29Var = (b29) obj5;
                ArrayList arrayList2 = (ArrayList) obj;
                int i2 = wtaVar.d;
                pk7.u1(i2).m4((ArrayList) obj2, true);
                pk7.u1(i2).f4((ArrayList) obj3, true);
                qm.g(i2).d((ArrayList) obj4);
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    fc7 fc7Var = (fc7) arrayList2.get(i3);
                    if (fc7Var.F2() && fc7Var.k.reactions != null) {
                        fc7Var.V2 = true;
                    }
                    fc7Var.W5(wtaVar.x, true);
                    wtaVar.n.add(fc7Var);
                }
                wtaVar.G(true);
                bm.h3(b29Var, 540L);
                break;
        }
    }
}
