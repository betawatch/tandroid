// default package

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c45 implements ofc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ c45(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e2  */
    @Override // ofc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        xh3 xh3Var;
        pj3 pj3Var;
        e eVar;
        qm5 parentLayout;
        byte b = this.a;
        Object obj5 = this.c;
        Object obj6 = this.b;
        switch (b) {
            case 0:
                c cVar = (c) obj6;
                iwc iwcVar = (iwc) obj5;
                TL_wallet.sendTransfer sendtransfer = (TL_wallet.sendTransfer) obj;
                v45 v45Var = (v45) obj2;
                byte[] bArr = (byte[]) obj3;
                String str = (String) obj4;
                if (sendtransfer != null && v45Var != null && bArr != null) {
                    c.P("prepare disable backup: transfer ready, initing storage with new secret phrase!");
                    s45 s45Var = new s45();
                    s45Var.c = bArr;
                    s45Var.b = v45Var.b();
                    s45Var.a = sendtransfer;
                    cVar.c.q(aec.h(cVar.a).e(), bArr, v45Var, new ox1(cVar, s45Var, iwcVar));
                    break;
                } else {
                    c.m("prepare disable backup, failed to prepare transfer: ".concat(str == null ? "NULL_ERROR" : str));
                    if (str == null) {
                        str = "NULL_ERROR";
                    }
                    iwcVar.a(null, str);
                    break;
                }
            case 1:
                x88 x88Var = (x88) obj6;
                seb sebVar = (seb) obj5;
                Long l = (Long) obj;
                Runnable runnable = (Runnable) obj2;
                Boolean bool = (Boolean) obj3;
                Long l2 = (Long) obj4;
                lfb lfbVar = x88Var.z0;
                if (!bool.booleanValue()) {
                    long currentTimeMillis = System.currentTimeMillis();
                    c40 c40Var = x88Var.C2;
                    if (c40Var == null || ((kfb) c40Var.c) != null) {
                        kfb kfbVar = (kfb) c40Var.c;
                        kfbVar.firstFrameRendered = false;
                        c40Var.a = false;
                        kfbVar.setOnReadyListener(new i78(runnable, currentTimeMillis, null == true ? 1 : 0));
                        ((cfb) x88Var.G1).g(false);
                        t49 t49Var = x88Var.p0;
                        if (t49Var != null) {
                            t49Var.setAnimation(x88Var.n1.u);
                        }
                        if (x88Var.H2 > 0 && l.longValue() > x88Var.H2 - 1400) {
                            l = 0L;
                        }
                        x88Var.O0(l.longValue(), true);
                        x88Var.J3 = false;
                        hm.d3(runnable, 400L);
                        if (bool.booleanValue()) {
                            x88Var.c1(false);
                            break;
                        }
                    } else {
                        ((cfb) x88Var.G1).g(false);
                        x88Var.setActive(true);
                        x88Var.J3 = false;
                        x88Var.Y0 = new ju2(runnable, (byte) 5);
                        if (bool.booleanValue()) {
                            x88Var.c1(false);
                        }
                        hm.d3(runnable, 400L);
                        break;
                    }
                } else {
                    e eVar2 = lfbVar.f;
                    if (eVar2 != null && (parentLayout = eVar2.getParentLayout()) != null) {
                        List fragmentStack = parentLayout.getFragmentStack();
                        ArrayList arrayList = new ArrayList();
                        for (int size = fragmentStack.size() - 1; size >= 0; size--) {
                            e eVar3 = (e) fragmentStack.get(size);
                            if (eVar3 instanceof bl3) {
                                bl3 bl3Var = (bl3) eVar3;
                                bl3Var.g3();
                                pj3 pj3Var2 = bl3Var.F0;
                                xh3 e = pj3Var2 != null ? pj3Var2.e(l2.longValue()) : null;
                                for (int i = 0; i < arrayList.size(); i++) {
                                    ((ActionBarLayout) parentLayout).c0((e) arrayList.get(i), false);
                                }
                                xh3Var = e;
                                pj3Var = pj3Var2;
                                eVar = lfbVar.f;
                                if (eVar != null) {
                                    eVar.clearSheets();
                                }
                                lfbVar.z();
                                x88Var.J3 = false;
                                if (pj3Var != null || !pj3Var.k(l2.longValue())) {
                                    sebVar.Y(neb.c(xh3Var));
                                    hm.d3(runnable, 400L);
                                    break;
                                } else {
                                    pj3Var.c0.add(new hr7(xh3Var, pj3Var, l2, sebVar, runnable, (byte) 5));
                                    break;
                                }
                            } else {
                                arrayList.add(eVar3);
                            }
                        }
                    }
                    xh3Var = null;
                    pj3Var = null;
                    eVar = lfbVar.f;
                    if (eVar != null) {
                    }
                    lfbVar.z();
                    x88Var.J3 = false;
                    if (pj3Var != null) {
                    }
                    sebVar.Y(neb.c(xh3Var));
                    hm.d3(runnable, 400L);
                }
                break;
            default:
                lla llaVar = (lla) obj6;
                p59 p59Var = (p59) obj5;
                ArrayList arrayList2 = (ArrayList) obj;
                int i2 = llaVar.d;
                ye7.t1(i2).k4((ArrayList) obj2, true);
                ye7.t1(i2).d4((ArrayList) obj3, true);
                wm.g(i2).d((ArrayList) obj4);
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    s67 s67Var = (s67) arrayList2.get(i3);
                    if (s67Var.z2() && s67Var.k.reactions != null) {
                        s67Var.S2 = true;
                    }
                    s67Var.J5(llaVar.x, true);
                    llaVar.n.add(s67Var);
                }
                llaVar.G(true);
                hm.d3(p59Var, 540L);
                break;
        }
    }
}
