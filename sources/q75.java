// default package

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q75 implements dlc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ q75(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e2  */
    @Override // dlc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        yi3 yi3Var;
        qk3 qk3Var;
        e eVar;
        jq5 parentLayout;
        byte b = this.a;
        Object obj5 = this.c;
        Object obj6 = this.b;
        switch (b) {
            case 0:
                c cVar = (c) obj6;
                y1d y1dVar = (y1d) obj5;
                TL_wallet.sendTransfer sendtransfer = (TL_wallet.sendTransfer) obj;
                h85 h85Var = (h85) obj2;
                byte[] bArr = (byte[]) obj3;
                String str = (String) obj4;
                if (sendtransfer != null && h85Var != null && bArr != null) {
                    c.S("prepare disable backup: transfer ready, initing storage with new secret phrase!");
                    e85 e85Var = new e85();
                    e85Var.c = bArr;
                    e85Var.b = h85Var.b();
                    e85Var.a = sendtransfer;
                    cVar.c.q(njc.h(cVar.a).e(), bArr, h85Var, new xx1(cVar, e85Var, y1dVar));
                    break;
                } else {
                    c.m("prepare disable backup, failed to prepare transfer: ".concat(str == null ? "NULL_ERROR" : str));
                    if (str == null) {
                        str = "NULL_ERROR";
                    }
                    y1dVar.a(null, str);
                    break;
                }
            case 1:
                ie8 ie8Var = (ie8) obj6;
                gkb gkbVar = (gkb) obj5;
                Long l = (Long) obj;
                Runnable runnable = (Runnable) obj2;
                Boolean bool = (Boolean) obj3;
                Long l2 = (Long) obj4;
                zkb zkbVar = ie8Var.j0;
                if (!bool.booleanValue()) {
                    long currentTimeMillis = System.currentTimeMillis();
                    k40 k40Var = ie8Var.m2;
                    if (k40Var == null || ((ykb) k40Var.c) != null) {
                        ykb ykbVar = (ykb) k40Var.c;
                        ykbVar.firstFrameRendered = false;
                        k40Var.a = false;
                        ykbVar.setOnReadyListener(new uc8(runnable, currentTimeMillis, null == true ? 1 : 0));
                        ((qkb) ie8Var.q1).g(false);
                        la9 la9Var = ie8Var.W;
                        if (la9Var != null) {
                            la9Var.setAnimation(ie8Var.X0.u);
                        }
                        if (ie8Var.r2 > 0 && l.longValue() > ie8Var.r2 - 1400) {
                            l = 0L;
                        }
                        ie8Var.I0(l.longValue(), true);
                        ie8Var.t3 = false;
                        bm.g3(runnable, 400L);
                        if (bool.booleanValue()) {
                            ie8Var.W0(false);
                            break;
                        }
                    } else {
                        ((qkb) ie8Var.q1).g(false);
                        ie8Var.setActive(true);
                        ie8Var.t3 = false;
                        ie8Var.I0 = new jv2(runnable, (byte) 4);
                        if (bool.booleanValue()) {
                            ie8Var.W0(false);
                        }
                        bm.g3(runnable, 400L);
                        break;
                    }
                } else {
                    e eVar2 = zkbVar.f;
                    if (eVar2 != null && (parentLayout = eVar2.getParentLayout()) != null) {
                        List fragmentStack = parentLayout.getFragmentStack();
                        ArrayList arrayList = new ArrayList();
                        for (int size = fragmentStack.size() - 1; size >= 0; size--) {
                            e eVar3 = (e) fragmentStack.get(size);
                            if (eVar3 instanceof bm3) {
                                bm3 bm3Var = (bm3) eVar3;
                                bm3Var.f3();
                                qk3 qk3Var2 = bm3Var.F0;
                                yi3 e = qk3Var2 != null ? qk3Var2.e(l2.longValue()) : null;
                                for (int i = 0; i < arrayList.size(); i++) {
                                    ((ActionBarLayout) parentLayout).c0((e) arrayList.get(i), false);
                                }
                                yi3Var = e;
                                qk3Var = qk3Var2;
                                eVar = zkbVar.f;
                                if (eVar != null) {
                                    eVar.clearSheets();
                                }
                                zkbVar.z();
                                ie8Var.t3 = false;
                                if (qk3Var != null || !qk3Var.k(l2.longValue())) {
                                    gkbVar.Y(bkb.c(yi3Var));
                                    bm.g3(runnable, 400L);
                                    break;
                                } else {
                                    qk3Var.c0.add(new ww7(yi3Var, qk3Var, l2, gkbVar, runnable, (byte) 5));
                                    break;
                                }
                            } else {
                                arrayList.add(eVar3);
                            }
                        }
                    }
                    yi3Var = null;
                    qk3Var = null;
                    eVar = zkbVar.f;
                    if (eVar != null) {
                    }
                    zkbVar.z();
                    ie8Var.t3 = false;
                    if (qk3Var != null) {
                    }
                    gkbVar.Y(bkb.c(yi3Var));
                    bm.g3(runnable, 400L);
                }
                break;
            default:
                wqa wqaVar = (wqa) obj6;
                qz8 qz8Var = (qz8) obj5;
                ArrayList arrayList2 = (ArrayList) obj;
                int i2 = wqaVar.d;
                xi7.s1(i2).k4((ArrayList) obj2, true);
                xi7.s1(i2).d4((ArrayList) obj3, true);
                qm.g(i2).d((ArrayList) obj4);
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    pa7 pa7Var = (pa7) arrayList2.get(i3);
                    if (pa7Var.A2() && pa7Var.k.reactions != null) {
                        pa7Var.S2 = true;
                    }
                    pa7Var.L5(wqaVar.x, true);
                    wqaVar.n.add(pa7Var);
                }
                wqaVar.G(true);
                bm.g3(qz8Var, 540L);
                break;
        }
    }
}
