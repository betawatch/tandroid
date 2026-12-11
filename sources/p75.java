// default package

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class p75 implements ukc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ p75(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e2  */
    @Override // ukc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        xi3 xi3Var;
        pk3 pk3Var;
        e eVar;
        iq5 parentLayout;
        byte b = this.a;
        Object obj5 = this.c;
        Object obj6 = this.b;
        switch (b) {
            case 0:
                c cVar = (c) obj6;
                p1d p1dVar = (p1d) obj5;
                TL_wallet.sendTransfer sendtransfer = (TL_wallet.sendTransfer) obj;
                g85 g85Var = (g85) obj2;
                byte[] bArr = (byte[]) obj3;
                String str = (String) obj4;
                if (sendtransfer != null && g85Var != null && bArr != null) {
                    c.S("prepare disable backup: transfer ready, initing storage with new secret phrase!");
                    d85 d85Var = new d85();
                    d85Var.c = bArr;
                    d85Var.b = g85Var.b();
                    d85Var.a = sendtransfer;
                    cVar.c.q(djc.h(cVar.a).e(), bArr, g85Var, new tx1(cVar, d85Var, p1dVar));
                    break;
                } else {
                    c.m("prepare disable backup, failed to prepare transfer: ".concat(str == null ? "NULL_ERROR" : str));
                    if (str == null) {
                        str = "NULL_ERROR";
                    }
                    p1dVar.a(null, str);
                    break;
                }
            case 1:
                zd8 zd8Var = (zd8) obj6;
                bkb bkbVar = (bkb) obj5;
                Long l = (Long) obj;
                Runnable runnable = (Runnable) obj2;
                Boolean bool = (Boolean) obj3;
                Long l2 = (Long) obj4;
                ukb ukbVar = zd8Var.j0;
                if (!bool.booleanValue()) {
                    long currentTimeMillis = System.currentTimeMillis();
                    k40 k40Var = zd8Var.m2;
                    if (k40Var == null || ((tkb) k40Var.c) != null) {
                        tkb tkbVar = (tkb) k40Var.c;
                        tkbVar.firstFrameRendered = false;
                        k40Var.a = false;
                        tkbVar.setOnReadyListener(new lc8(runnable, currentTimeMillis, null == true ? 1 : 0));
                        ((lkb) zd8Var.q1).g(false);
                        ca9 ca9Var = zd8Var.W;
                        if (ca9Var != null) {
                            ca9Var.setAnimation(zd8Var.X0.u);
                        }
                        if (zd8Var.r2 > 0 && l.longValue() > zd8Var.r2 - 1400) {
                            l = 0L;
                        }
                        zd8Var.I0(l.longValue(), true);
                        zd8Var.t3 = false;
                        am.g3(runnable, 400L);
                        if (bool.booleanValue()) {
                            zd8Var.W0(false);
                            break;
                        }
                    } else {
                        ((lkb) zd8Var.q1).g(false);
                        zd8Var.setActive(true);
                        zd8Var.t3 = false;
                        zd8Var.I0 = new hv2(runnable, (byte) 4);
                        if (bool.booleanValue()) {
                            zd8Var.W0(false);
                        }
                        am.g3(runnable, 400L);
                        break;
                    }
                } else {
                    e eVar2 = ukbVar.f;
                    if (eVar2 != null && (parentLayout = eVar2.getParentLayout()) != null) {
                        List fragmentStack = parentLayout.getFragmentStack();
                        ArrayList arrayList = new ArrayList();
                        for (int size = fragmentStack.size() - 1; size >= 0; size--) {
                            e eVar3 = (e) fragmentStack.get(size);
                            if (eVar3 instanceof am3) {
                                am3 am3Var = (am3) eVar3;
                                am3Var.g3();
                                pk3 pk3Var2 = am3Var.F0;
                                xi3 e = pk3Var2 != null ? pk3Var2.e(l2.longValue()) : null;
                                for (int i = 0; i < arrayList.size(); i++) {
                                    ((ActionBarLayout) parentLayout).b0((e) arrayList.get(i), false);
                                }
                                xi3Var = e;
                                pk3Var = pk3Var2;
                                eVar = ukbVar.f;
                                if (eVar != null) {
                                    eVar.clearSheets();
                                }
                                ukbVar.z();
                                zd8Var.t3 = false;
                                if (pk3Var != null || !pk3Var.k(l2.longValue())) {
                                    bkbVar.Y(wjb.c(xi3Var));
                                    am.g3(runnable, 400L);
                                    break;
                                } else {
                                    pk3Var.c0.add(new w78((Object) xi3Var, (Object) pk3Var, (Object) l2, (Object) bkbVar, (Object) runnable, (byte) 4));
                                    break;
                                }
                            } else {
                                arrayList.add(eVar3);
                            }
                        }
                    }
                    xi3Var = null;
                    pk3Var = null;
                    eVar = ukbVar.f;
                    if (eVar != null) {
                    }
                    ukbVar.z();
                    zd8Var.t3 = false;
                    if (pk3Var != null) {
                    }
                    bkbVar.Y(wjb.c(xi3Var));
                    am.g3(runnable, 400L);
                }
                break;
            default:
                qqa qqaVar = (qqa) obj6;
                hz8 hz8Var = (hz8) obj5;
                ArrayList arrayList2 = (ArrayList) obj;
                int i2 = qqaVar.d;
                li7.s1(i2).k4((ArrayList) obj2, true);
                li7.s1(i2).d4((ArrayList) obj3, true);
                pm.g(i2).d((ArrayList) obj4);
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    ca7 ca7Var = (ca7) arrayList2.get(i3);
                    if (ca7Var.A2() && ca7Var.k.reactions != null) {
                        ca7Var.S2 = true;
                    }
                    ca7Var.M5(qqaVar.x, true);
                    qqaVar.n.add(ca7Var);
                }
                qqaVar.G(true);
                am.g3(hz8Var, 540L);
                break;
        }
    }
}
