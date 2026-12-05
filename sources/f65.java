// default package

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f65 implements ckc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ f65(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e2  */
    @Override // ckc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        mi3 mi3Var;
        gk3 gk3Var;
        e eVar;
        zo5 parentLayout;
        byte b = this.a;
        Object obj5 = this.c;
        Object obj6 = this.b;
        switch (b) {
            case 0:
                c cVar = (c) obj6;
                y0d y0dVar = (y0d) obj5;
                TL_wallet.sendTransfer sendtransfer = (TL_wallet.sendTransfer) obj;
                v65 v65Var = (v65) obj2;
                byte[] bArr = (byte[]) obj3;
                String str = (String) obj4;
                if (sendtransfer != null && v65Var != null && bArr != null) {
                    c.S("prepare disable backup: transfer ready, initing storage with new secret phrase!");
                    s65 s65Var = new s65();
                    s65Var.c = bArr;
                    s65Var.b = v65Var.b();
                    s65Var.a = sendtransfer;
                    cVar.c.q(nic.h(cVar.a).e(), bArr, v65Var, new ty1(cVar, s65Var, y0dVar));
                    break;
                } else {
                    c.m("prepare disable backup, failed to prepare transfer: ".concat(str == null ? "NULL_ERROR" : str));
                    if (str == null) {
                        str = "NULL_ERROR";
                    }
                    y0dVar.a(null, str);
                    break;
                }
            case 1:
                wc8 wc8Var = (wc8) obj6;
                bjb bjbVar = (bjb) obj5;
                Long l = (Long) obj;
                Runnable runnable = (Runnable) obj2;
                Boolean bool = (Boolean) obj3;
                Long l2 = (Long) obj4;
                ujb ujbVar = wc8Var.D0;
                if (!bool.booleanValue()) {
                    long currentTimeMillis = System.currentTimeMillis();
                    a40 a40Var = wc8Var.G2;
                    if (a40Var == null || ((tjb) a40Var.c) != null) {
                        tjb tjbVar = (tjb) a40Var.c;
                        tjbVar.firstFrameRendered = false;
                        a40Var.a = false;
                        tjbVar.setOnReadyListener(new ib8(runnable, currentTimeMillis, null == true ? 1 : 0));
                        ((ljb) wc8Var.K1).g(false);
                        x89 x89Var = wc8Var.t0;
                        if (x89Var != null) {
                            x89Var.setAnimation(wc8Var.r1.u);
                        }
                        if (wc8Var.L2 > 0 && l.longValue() > wc8Var.L2 - 1400) {
                            l = 0L;
                        }
                        wc8Var.Q0(l.longValue(), true);
                        wc8Var.N3 = false;
                        pl.f3(runnable, 400L);
                        if (bool.booleanValue()) {
                            wc8Var.e1(false);
                            break;
                        }
                    } else {
                        ((ljb) wc8Var.K1).g(false);
                        wc8Var.setActive(true);
                        wc8Var.N3 = false;
                        wc8Var.c1 = new zu2(runnable, (byte) 4);
                        if (bool.booleanValue()) {
                            wc8Var.e1(false);
                        }
                        pl.f3(runnable, 400L);
                        break;
                    }
                } else {
                    e eVar2 = ujbVar.f;
                    if (eVar2 != null && (parentLayout = eVar2.getParentLayout()) != null) {
                        List fragmentStack = parentLayout.getFragmentStack();
                        ArrayList arrayList = new ArrayList();
                        for (int size = fragmentStack.size() - 1; size >= 0; size--) {
                            e eVar3 = (e) fragmentStack.get(size);
                            if (eVar3 instanceof rl3) {
                                rl3 rl3Var = (rl3) eVar3;
                                rl3Var.g3();
                                gk3 gk3Var2 = rl3Var.F0;
                                mi3 e = gk3Var2 != null ? gk3Var2.e(l2.longValue()) : null;
                                for (int i = 0; i < arrayList.size(); i++) {
                                    ((ActionBarLayout) parentLayout).c0((e) arrayList.get(i), false);
                                }
                                mi3Var = e;
                                gk3Var = gk3Var2;
                                eVar = ujbVar.f;
                                if (eVar != null) {
                                    eVar.clearSheets();
                                }
                                ujbVar.z();
                                wc8Var.N3 = false;
                                if (gk3Var != null || !gk3Var.k(l2.longValue())) {
                                    bjbVar.Y(wib.c(mi3Var));
                                    pl.f3(runnable, 400L);
                                    break;
                                } else {
                                    gk3Var.c0.add(new kv7(mi3Var, gk3Var, l2, bjbVar, runnable, (byte) 5));
                                    break;
                                }
                            } else {
                                arrayList.add(eVar3);
                            }
                        }
                    }
                    mi3Var = null;
                    gk3Var = null;
                    eVar = ujbVar.f;
                    if (eVar != null) {
                    }
                    ujbVar.z();
                    wc8Var.N3 = false;
                    if (gk3Var != null) {
                    }
                    bjbVar.Y(wib.c(mi3Var));
                    pl.f3(runnable, 400L);
                }
                break;
            default:
                npa npaVar = (npa) obj6;
                a69 a69Var = (a69) obj5;
                ArrayList arrayList2 = (ArrayList) obj;
                int i2 = npaVar.d;
                kh7.s1(i2).k4((ArrayList) obj2, true);
                kh7.s1(i2).d4((ArrayList) obj3, true);
                em.g(i2).d((ArrayList) obj4);
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    e97 e97Var = (e97) arrayList2.get(i3);
                    if (e97Var.A2() && e97Var.k.reactions != null) {
                        e97Var.S2 = true;
                    }
                    e97Var.L5(npaVar.x, true);
                    npaVar.n.add(e97Var);
                }
                npaVar.G(true);
                pl.f3(a69Var, 540L);
                break;
        }
    }
}
