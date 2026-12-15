// default package

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h85 implements umc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ h85(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e2  */
    @Override // umc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        kj3 kj3Var;
        dl3 dl3Var;
        e eVar;
        fr5 parentLayout;
        byte b = this.a;
        Object obj5 = this.c;
        Object obj6 = this.b;
        switch (b) {
            case 0:
                c cVar = (c) obj6;
                t3d t3dVar = (t3d) obj5;
                TL_wallet.sendTransfer sendtransfer = (TL_wallet.sendTransfer) obj;
                y85 y85Var = (y85) obj2;
                byte[] bArr = (byte[]) obj3;
                String str = (String) obj4;
                if (sendtransfer != null && y85Var != null && bArr != null) {
                    c.S("prepare disable backup: transfer ready, initing storage with new secret phrase!");
                    v85 v85Var = new v85();
                    v85Var.c = bArr;
                    v85Var.b = y85Var.b();
                    v85Var.a = sendtransfer;
                    cVar.c.q(dlc.h(cVar.a).e(), bArr, y85Var, new ux1(cVar, v85Var, t3dVar));
                    break;
                } else {
                    c.m("prepare disable backup, failed to prepare transfer: ".concat(str == null ? "NULL_ERROR" : str));
                    if (str == null) {
                        str = "NULL_ERROR";
                    }
                    t3dVar.a(null, str);
                    break;
                }
            case 1:
                ef8 ef8Var = (ef8) obj6;
                ulb ulbVar = (ulb) obj5;
                Long l = (Long) obj;
                Runnable runnable = (Runnable) obj2;
                Boolean bool = (Boolean) obj3;
                Long l2 = (Long) obj4;
                nmb nmbVar = ef8Var.k0;
                if (!bool.booleanValue()) {
                    long currentTimeMillis = System.currentTimeMillis();
                    k40 k40Var = ef8Var.n2;
                    if (k40Var == null || ((mmb) k40Var.c) != null) {
                        mmb mmbVar = (mmb) k40Var.c;
                        mmbVar.firstFrameRendered = false;
                        k40Var.a = false;
                        mmbVar.setOnReadyListener(new qd8(runnable, currentTimeMillis, null == true ? 1 : 0));
                        ((emb) ef8Var.r1).g(false);
                        gb9 gb9Var = ef8Var.a0;
                        if (gb9Var != null) {
                            gb9Var.setAnimation(ef8Var.Y0.u);
                        }
                        if (ef8Var.s2 > 0 && l.longValue() > ef8Var.s2 - 1400) {
                            l = 0L;
                        }
                        ef8Var.I0(l.longValue(), true);
                        ef8Var.u3 = false;
                        bm.g3(runnable, 400L);
                        if (bool.booleanValue()) {
                            ef8Var.W0(false);
                            break;
                        }
                    } else {
                        ((emb) ef8Var.r1).g(false);
                        ef8Var.setActive(true);
                        ef8Var.u3 = false;
                        ef8Var.J0 = new uv2(runnable, (byte) 4);
                        if (bool.booleanValue()) {
                            ef8Var.W0(false);
                        }
                        bm.g3(runnable, 400L);
                        break;
                    }
                } else {
                    e eVar2 = nmbVar.f;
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
                                eVar = nmbVar.f;
                                if (eVar != null) {
                                    eVar.clearSheets();
                                }
                                nmbVar.z();
                                ef8Var.u3 = false;
                                if (dl3Var != null || !dl3Var.k(l2.longValue())) {
                                    ulbVar.Y(plb.c(kj3Var));
                                    bm.g3(runnable, 400L);
                                    break;
                                } else {
                                    dl3Var.c0.add(new b98((Object) kj3Var, (Object) dl3Var, (Object) l2, (Object) ulbVar, (Object) runnable, (byte) 4));
                                    break;
                                }
                            } else {
                                arrayList.add(eVar3);
                            }
                        }
                    }
                    kj3Var = null;
                    dl3Var = null;
                    eVar = nmbVar.f;
                    if (eVar != null) {
                    }
                    nmbVar.z();
                    ef8Var.u3 = false;
                    if (dl3Var != null) {
                    }
                    ulbVar.Y(plb.c(kj3Var));
                    bm.g3(runnable, 400L);
                }
                break;
            default:
                csa csaVar = (csa) obj6;
                iy8 iy8Var = (iy8) obj5;
                ArrayList arrayList2 = (ArrayList) obj;
                int i2 = csaVar.d;
                lj7.s1(i2).k4((ArrayList) obj2, true);
                lj7.s1(i2).d4((ArrayList) obj3, true);
                qm.g(i2).d((ArrayList) obj4);
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    ab7 ab7Var = (ab7) arrayList2.get(i3);
                    if (ab7Var.B2() && ab7Var.k.reactions != null) {
                        ab7Var.T2 = true;
                    }
                    ab7Var.O5(csaVar.x, true);
                    csaVar.n.add(ab7Var);
                }
                csaVar.G(true);
                bm.g3(iy8Var, 540L);
                break;
        }
    }
}
