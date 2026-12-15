// default package

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i85 implements wmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ i85(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e2  */
    @Override // wmc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        kj3 kj3Var;
        dl3 dl3Var;
        e eVar;
        gr5 parentLayout;
        byte b = this.a;
        Object obj5 = this.c;
        Object obj6 = this.b;
        switch (b) {
            case 0:
                c cVar = (c) obj6;
                v3d v3dVar = (v3d) obj5;
                TL_wallet.sendTransfer sendtransfer = (TL_wallet.sendTransfer) obj;
                z85 z85Var = (z85) obj2;
                byte[] bArr = (byte[]) obj3;
                String str = (String) obj4;
                if (sendtransfer != null && z85Var != null && bArr != null) {
                    c.S("prepare disable backup: transfer ready, initing storage with new secret phrase!");
                    w85 w85Var = new w85();
                    w85Var.c = bArr;
                    w85Var.b = z85Var.b();
                    w85Var.a = sendtransfer;
                    cVar.c.q(glc.h(cVar.a).e(), bArr, z85Var, new ux1(cVar, w85Var, v3dVar));
                    break;
                } else {
                    c.m("prepare disable backup, failed to prepare transfer: ".concat(str == null ? "NULL_ERROR" : str));
                    if (str == null) {
                        str = "NULL_ERROR";
                    }
                    v3dVar.a(null, str);
                    break;
                }
            case 1:
                ff8 ff8Var = (ff8) obj6;
                xlb xlbVar = (xlb) obj5;
                Long l = (Long) obj;
                Runnable runnable = (Runnable) obj2;
                Boolean bool = (Boolean) obj3;
                Long l2 = (Long) obj4;
                qmb qmbVar = ff8Var.k0;
                if (!bool.booleanValue()) {
                    long currentTimeMillis = System.currentTimeMillis();
                    k40 k40Var = ff8Var.n2;
                    if (k40Var == null || ((pmb) k40Var.c) != null) {
                        pmb pmbVar = (pmb) k40Var.c;
                        pmbVar.firstFrameRendered = false;
                        k40Var.a = false;
                        pmbVar.setOnReadyListener(new rd8(runnable, currentTimeMillis, null == true ? 1 : 0));
                        ((hmb) ff8Var.r1).g(false);
                        hb9 hb9Var = ff8Var.a0;
                        if (hb9Var != null) {
                            hb9Var.setAnimation(ff8Var.Y0.u);
                        }
                        if (ff8Var.s2 > 0 && l.longValue() > ff8Var.s2 - 1400) {
                            l = 0L;
                        }
                        ff8Var.I0(l.longValue(), true);
                        ff8Var.u3 = false;
                        bm.g3(runnable, 400L);
                        if (bool.booleanValue()) {
                            ff8Var.W0(false);
                            break;
                        }
                    } else {
                        ((hmb) ff8Var.r1).g(false);
                        ff8Var.setActive(true);
                        ff8Var.u3 = false;
                        ff8Var.J0 = new uv2(runnable, (byte) 4);
                        if (bool.booleanValue()) {
                            ff8Var.W0(false);
                        }
                        bm.g3(runnable, 400L);
                        break;
                    }
                } else {
                    e eVar2 = qmbVar.f;
                    if (eVar2 != null && (parentLayout = eVar2.getParentLayout()) != null) {
                        List fragmentStack = parentLayout.getFragmentStack();
                        ArrayList arrayList = new ArrayList();
                        for (int size = fragmentStack.size() - 1; size >= 0; size--) {
                            e eVar3 = (e) fragmentStack.get(size);
                            if (eVar3 instanceof om3) {
                                om3 om3Var = (om3) eVar3;
                                om3Var.g3();
                                dl3 dl3Var2 = om3Var.F0;
                                kj3 e = dl3Var2 != null ? dl3Var2.e(l2.longValue()) : null;
                                for (int i = 0; i < arrayList.size(); i++) {
                                    ((ActionBarLayout) parentLayout).b0((e) arrayList.get(i), false);
                                }
                                kj3Var = e;
                                dl3Var = dl3Var2;
                                eVar = qmbVar.f;
                                if (eVar != null) {
                                    eVar.clearSheets();
                                }
                                qmbVar.z();
                                ff8Var.u3 = false;
                                if (dl3Var != null || !dl3Var.k(l2.longValue())) {
                                    xlbVar.Y(slb.c(kj3Var));
                                    bm.g3(runnable, 400L);
                                    break;
                                } else {
                                    dl3Var.c0.add(new c98((Object) kj3Var, (Object) dl3Var, (Object) l2, (Object) xlbVar, (Object) runnable, (byte) 4));
                                    break;
                                }
                            } else {
                                arrayList.add(eVar3);
                            }
                        }
                    }
                    kj3Var = null;
                    dl3Var = null;
                    eVar = qmbVar.f;
                    if (eVar != null) {
                    }
                    qmbVar.z();
                    ff8Var.u3 = false;
                    if (dl3Var != null) {
                    }
                    xlbVar.Y(slb.c(kj3Var));
                    bm.g3(runnable, 400L);
                }
                break;
            default:
                dsa dsaVar = (dsa) obj6;
                jy8 jy8Var = (jy8) obj5;
                ArrayList arrayList2 = (ArrayList) obj;
                int i2 = dsaVar.d;
                mj7.s1(i2).k4((ArrayList) obj2, true);
                mj7.s1(i2).d4((ArrayList) obj3, true);
                qm.g(i2).d((ArrayList) obj4);
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    bb7 bb7Var = (bb7) arrayList2.get(i3);
                    if (bb7Var.B2() && bb7Var.k.reactions != null) {
                        bb7Var.T2 = true;
                    }
                    bb7Var.O5(dsaVar.x, true);
                    dsaVar.n.add(bb7Var);
                }
                dsaVar.G(true);
                bm.g3(jy8Var, 540L);
                break;
        }
    }
}
