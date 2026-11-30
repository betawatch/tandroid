// default package

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h35 implements dfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ h35(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e2  */
    @Override // dfc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        xg3 xg3Var;
        ri3 ri3Var;
        e eVar;
        vl5 parentLayout;
        byte b = this.a;
        Object obj5 = this.c;
        Object obj6 = this.b;
        switch (b) {
            case 0:
                c cVar = (c) obj6;
                yvc yvcVar = (yvc) obj5;
                TL_wallet.sendTransfer sendtransfer = (TL_wallet.sendTransfer) obj;
                z35 z35Var = (z35) obj2;
                byte[] bArr = (byte[]) obj3;
                String str = (String) obj4;
                if (sendtransfer != null && z35Var != null && bArr != null) {
                    c.P("prepare disable backup: transfer ready, initing storage with new secret phrase!");
                    w35 w35Var = new w35();
                    w35Var.c = bArr;
                    w35Var.b = z35Var.b();
                    w35Var.a = sendtransfer;
                    cVar.c.q(pdc.h(cVar.a).e(), bArr, z35Var, new ux1(cVar, w35Var, yvcVar));
                    break;
                } else {
                    c.m("prepare disable backup, failed to prepare transfer: ".concat(str == null ? "NULL_ERROR" : str));
                    if (str == null) {
                        str = "NULL_ERROR";
                    }
                    yvcVar.a(null, str);
                    break;
                }
            case 1:
                m88 m88Var = (m88) obj6;
                jeb jebVar = (jeb) obj5;
                Long l = (Long) obj;
                Runnable runnable = (Runnable) obj2;
                Boolean bool = (Boolean) obj3;
                Long l2 = (Long) obj4;
                cfb cfbVar = m88Var.t0;
                if (!bool.booleanValue()) {
                    long currentTimeMillis = System.currentTimeMillis();
                    c30 c30Var = m88Var.w2;
                    if (c30Var == null || ((bfb) c30Var.c) != null) {
                        bfb bfbVar = (bfb) c30Var.c;
                        bfbVar.firstFrameRendered = false;
                        c30Var.a = false;
                        bfbVar.setOnReadyListener(new y68(runnable, currentTimeMillis, null == true ? 1 : 0));
                        ((teb) m88Var.A1).g(false);
                        m49 m49Var = m88Var.j0;
                        if (m49Var != null) {
                            m49Var.setAnimation(m88Var.h1.u);
                        }
                        if (m88Var.B2 > 0 && l.longValue() > m88Var.B2 - 1400) {
                            l = 0L;
                        }
                        m88Var.O0(l.longValue(), true);
                        m88Var.D3 = false;
                        gl.e3(runnable, 400L);
                        if (bool.booleanValue()) {
                            m88Var.c1(false);
                            break;
                        }
                    } else {
                        ((teb) m88Var.A1).g(false);
                        m88Var.setActive(true);
                        m88Var.D3 = false;
                        m88Var.S0 = new mt2(runnable, (byte) 5);
                        if (bool.booleanValue()) {
                            m88Var.c1(false);
                        }
                        gl.e3(runnable, 400L);
                        break;
                    }
                } else {
                    e eVar2 = cfbVar.f;
                    if (eVar2 != null && (parentLayout = eVar2.getParentLayout()) != null) {
                        List fragmentStack = parentLayout.getFragmentStack();
                        ArrayList arrayList = new ArrayList();
                        for (int size = fragmentStack.size() - 1; size >= 0; size--) {
                            e eVar3 = (e) fragmentStack.get(size);
                            if (eVar3 instanceof dk3) {
                                dk3 dk3Var = (dk3) eVar3;
                                dk3Var.f3();
                                ri3 ri3Var2 = dk3Var.F0;
                                xg3 e = ri3Var2 != null ? ri3Var2.e(l2.longValue()) : null;
                                for (int i = 0; i < arrayList.size(); i++) {
                                    ((ActionBarLayout) parentLayout).c0((e) arrayList.get(i), false);
                                }
                                xg3Var = e;
                                ri3Var = ri3Var2;
                                eVar = cfbVar.f;
                                if (eVar != null) {
                                    eVar.clearSheets();
                                }
                                cfbVar.y();
                                m88Var.D3 = false;
                                if (ri3Var != null || !ri3Var.k(l2.longValue())) {
                                    jebVar.Y(eeb.c(xg3Var));
                                    gl.e3(runnable, 400L);
                                    break;
                                } else {
                                    ri3Var.c0.add(new xq7((Object) xg3Var, (Object) ri3Var, (Object) l2, (Object) jebVar, (Object) runnable, (byte) 5));
                                    break;
                                }
                            } else {
                                arrayList.add(eVar3);
                            }
                        }
                    }
                    xg3Var = null;
                    ri3Var = null;
                    eVar = cfbVar.f;
                    if (eVar != null) {
                    }
                    cfbVar.y();
                    m88Var.D3 = false;
                    if (ri3Var != null) {
                    }
                    jebVar.Y(eeb.c(xg3Var));
                    gl.e3(runnable, 400L);
                }
                break;
            default:
                ela elaVar = (ela) obj6;
                i59 i59Var = (i59) obj5;
                ArrayList arrayList2 = (ArrayList) obj;
                int i2 = elaVar.d;
                ce7.s1(i2).j4((ArrayList) obj2, true);
                ce7.s1(i2).c4((ArrayList) obj3, true);
                vl.g(i2).d((ArrayList) obj4);
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    y57 y57Var = (y57) arrayList2.get(i3);
                    if (y57Var.z2() && y57Var.k.reactions != null) {
                        y57Var.S2 = true;
                    }
                    y57Var.J5(elaVar.x, true);
                    elaVar.n.add(y57Var);
                }
                elaVar.G(true);
                gl.e3(i59Var, 540L);
                break;
        }
    }
}
