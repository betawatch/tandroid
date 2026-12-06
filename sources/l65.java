// default package

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class l65 implements jkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ l65(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e2  */
    @Override // jkc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        si3 si3Var;
        mk3 mk3Var;
        e eVar;
        fp5 parentLayout;
        byte b = this.a;
        Object obj5 = this.c;
        Object obj6 = this.b;
        switch (b) {
            case 0:
                c cVar = (c) obj6;
                f1d f1dVar = (f1d) obj5;
                TL_wallet.sendTransfer sendtransfer = (TL_wallet.sendTransfer) obj;
                b75 b75Var = (b75) obj2;
                byte[] bArr = (byte[]) obj3;
                String str = (String) obj4;
                if (sendtransfer != null && b75Var != null && bArr != null) {
                    c.S("prepare disable backup: transfer ready, initing storage with new secret phrase!");
                    y65 y65Var = new y65();
                    y65Var.c = bArr;
                    y65Var.b = b75Var.b();
                    y65Var.a = sendtransfer;
                    cVar.c.q(uic.h(cVar.a).e(), bArr, b75Var, new yy1(cVar, y65Var, f1dVar));
                    break;
                } else {
                    c.m("prepare disable backup, failed to prepare transfer: ".concat(str == null ? "NULL_ERROR" : str));
                    if (str == null) {
                        str = "NULL_ERROR";
                    }
                    f1dVar.a(null, str);
                    break;
                }
            case 1:
                dd8 dd8Var = (dd8) obj6;
                kjb kjbVar = (kjb) obj5;
                Long l = (Long) obj;
                Runnable runnable = (Runnable) obj2;
                Boolean bool = (Boolean) obj3;
                Long l2 = (Long) obj4;
                dkb dkbVar = dd8Var.j0;
                if (!bool.booleanValue()) {
                    long currentTimeMillis = System.currentTimeMillis();
                    f40 f40Var = dd8Var.m2;
                    if (f40Var == null || ((ckb) f40Var.c) != null) {
                        ckb ckbVar = (ckb) f40Var.c;
                        ckbVar.firstFrameRendered = false;
                        f40Var.a = false;
                        ckbVar.setOnReadyListener(new pb8(runnable, currentTimeMillis, null == true ? 1 : 0));
                        ((ujb) dd8Var.q1).g(false);
                        g99 g99Var = dd8Var.W;
                        if (g99Var != null) {
                            g99Var.setAnimation(dd8Var.X0.u);
                        }
                        if (dd8Var.r2 > 0 && l.longValue() > dd8Var.r2 - 1400) {
                            l = 0L;
                        }
                        dd8Var.I0(l.longValue(), true);
                        dd8Var.t3 = false;
                        ul.f3(runnable, 400L);
                        if (bool.booleanValue()) {
                            dd8Var.W0(false);
                            break;
                        }
                    } else {
                        ((ujb) dd8Var.q1).g(false);
                        dd8Var.setActive(true);
                        dd8Var.t3 = false;
                        dd8Var.I0 = new ev2(runnable, (byte) 4);
                        if (bool.booleanValue()) {
                            dd8Var.W0(false);
                        }
                        ul.f3(runnable, 400L);
                        break;
                    }
                } else {
                    e eVar2 = dkbVar.f;
                    if (eVar2 != null && (parentLayout = eVar2.getParentLayout()) != null) {
                        List fragmentStack = parentLayout.getFragmentStack();
                        ArrayList arrayList = new ArrayList();
                        for (int size = fragmentStack.size() - 1; size >= 0; size--) {
                            e eVar3 = (e) fragmentStack.get(size);
                            if (eVar3 instanceof xl3) {
                                xl3 xl3Var = (xl3) eVar3;
                                xl3Var.f3();
                                mk3 mk3Var2 = xl3Var.F0;
                                si3 e = mk3Var2 != null ? mk3Var2.e(l2.longValue()) : null;
                                for (int i = 0; i < arrayList.size(); i++) {
                                    ((ActionBarLayout) parentLayout).c0((e) arrayList.get(i), false);
                                }
                                si3Var = e;
                                mk3Var = mk3Var2;
                                eVar = dkbVar.f;
                                if (eVar != null) {
                                    eVar.clearSheets();
                                }
                                dkbVar.z();
                                dd8Var.t3 = false;
                                if (mk3Var != null || !mk3Var.k(l2.longValue())) {
                                    kjbVar.Y(fjb.c(si3Var));
                                    ul.f3(runnable, 400L);
                                    break;
                                } else {
                                    mk3Var.c0.add(new rv7(si3Var, mk3Var, l2, kjbVar, runnable, (byte) 5));
                                    break;
                                }
                            } else {
                                arrayList.add(eVar3);
                            }
                        }
                    }
                    si3Var = null;
                    mk3Var = null;
                    eVar = dkbVar.f;
                    if (eVar != null) {
                    }
                    dkbVar.z();
                    dd8Var.t3 = false;
                    if (mk3Var != null) {
                    }
                    kjbVar.Y(fjb.c(si3Var));
                    ul.f3(runnable, 400L);
                }
                break;
            default:
                aqa aqaVar = (aqa) obj6;
                j69 j69Var = (j69) obj5;
                ArrayList arrayList2 = (ArrayList) obj;
                int i2 = aqaVar.d;
                qh7.s1(i2).k4((ArrayList) obj2, true);
                qh7.s1(i2).d4((ArrayList) obj3, true);
                jm.g(i2).d((ArrayList) obj4);
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    k97 k97Var = (k97) arrayList2.get(i3);
                    if (k97Var.A2() && k97Var.k.reactions != null) {
                        k97Var.S2 = true;
                    }
                    k97Var.L5(aqaVar.x, true);
                    aqaVar.n.add(k97Var);
                }
                aqaVar.G(true);
                ul.f3(j69Var, 540L);
                break;
        }
    }
}
