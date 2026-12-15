// default package

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f85 implements nmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ f85(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e2  */
    @Override // nmc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        jj3 jj3Var;
        cl3 cl3Var;
        e eVar;
        dr5 parentLayout;
        byte b = this.a;
        Object obj5 = this.c;
        Object obj6 = this.b;
        switch (b) {
            case 0:
                c cVar = (c) obj6;
                j3d j3dVar = (j3d) obj5;
                TL_wallet.sendTransfer sendtransfer = (TL_wallet.sendTransfer) obj;
                w85 w85Var = (w85) obj2;
                byte[] bArr = (byte[]) obj3;
                String str = (String) obj4;
                if (sendtransfer != null && w85Var != null && bArr != null) {
                    c.S("prepare disable backup: transfer ready, initing storage with new secret phrase!");
                    t85 t85Var = new t85();
                    t85Var.c = bArr;
                    t85Var.b = w85Var.b();
                    t85Var.a = sendtransfer;
                    cVar.c.q(wkc.h(cVar.a).e(), bArr, w85Var, new tx1(cVar, t85Var, j3dVar));
                    break;
                } else {
                    c.m("prepare disable backup, failed to prepare transfer: ".concat(str == null ? "NULL_ERROR" : str));
                    if (str == null) {
                        str = "NULL_ERROR";
                    }
                    j3dVar.a(null, str);
                    break;
                }
            case 1:
                bf8 bf8Var = (bf8) obj6;
                nlb nlbVar = (nlb) obj5;
                Long l = (Long) obj;
                Runnable runnable = (Runnable) obj2;
                Boolean bool = (Boolean) obj3;
                Long l2 = (Long) obj4;
                gmb gmbVar = bf8Var.k0;
                if (!bool.booleanValue()) {
                    long currentTimeMillis = System.currentTimeMillis();
                    k40 k40Var = bf8Var.n2;
                    if (k40Var == null || ((fmb) k40Var.c) != null) {
                        fmb fmbVar = (fmb) k40Var.c;
                        fmbVar.firstFrameRendered = false;
                        k40Var.a = false;
                        fmbVar.setOnReadyListener(new nd8(runnable, currentTimeMillis, null == true ? 1 : 0));
                        ((xlb) bf8Var.r1).g(false);
                        db9 db9Var = bf8Var.a0;
                        if (db9Var != null) {
                            db9Var.setAnimation(bf8Var.Y0.u);
                        }
                        if (bf8Var.s2 > 0 && l.longValue() > bf8Var.s2 - 1400) {
                            l = 0L;
                        }
                        bf8Var.I0(l.longValue(), true);
                        bf8Var.u3 = false;
                        bm.g3(runnable, 400L);
                        if (bool.booleanValue()) {
                            bf8Var.W0(false);
                            break;
                        }
                    } else {
                        ((xlb) bf8Var.r1).g(false);
                        bf8Var.setActive(true);
                        bf8Var.u3 = false;
                        bf8Var.J0 = new uv2(runnable, (byte) 4);
                        if (bool.booleanValue()) {
                            bf8Var.W0(false);
                        }
                        bm.g3(runnable, 400L);
                        break;
                    }
                } else {
                    e eVar2 = gmbVar.f;
                    if (eVar2 != null && (parentLayout = eVar2.getParentLayout()) != null) {
                        List fragmentStack = parentLayout.getFragmentStack();
                        ArrayList arrayList = new ArrayList();
                        for (int size = fragmentStack.size() - 1; size >= 0; size--) {
                            e eVar3 = (e) fragmentStack.get(size);
                            if (eVar3 instanceof nm3) {
                                nm3 nm3Var = (nm3) eVar3;
                                nm3Var.g3();
                                cl3 cl3Var2 = nm3Var.F0;
                                jj3 e = cl3Var2 != null ? cl3Var2.e(l2.longValue()) : null;
                                for (int i = 0; i < arrayList.size(); i++) {
                                    ((ActionBarLayout) parentLayout).b0((e) arrayList.get(i), false);
                                }
                                jj3Var = e;
                                cl3Var = cl3Var2;
                                eVar = gmbVar.f;
                                if (eVar != null) {
                                    eVar.clearSheets();
                                }
                                gmbVar.z();
                                bf8Var.u3 = false;
                                if (cl3Var != null || !cl3Var.k(l2.longValue())) {
                                    nlbVar.Y(ilb.c(jj3Var));
                                    bm.g3(runnable, 400L);
                                    break;
                                } else {
                                    cl3Var.c0.add(new y88((Object) jj3Var, (Object) cl3Var, (Object) l2, (Object) nlbVar, (Object) runnable, (byte) 4));
                                    break;
                                }
                            } else {
                                arrayList.add(eVar3);
                            }
                        }
                    }
                    jj3Var = null;
                    cl3Var = null;
                    eVar = gmbVar.f;
                    if (eVar != null) {
                    }
                    gmbVar.z();
                    bf8Var.u3 = false;
                    if (cl3Var != null) {
                    }
                    nlbVar.Y(ilb.c(jj3Var));
                    bm.g3(runnable, 400L);
                }
                break;
            default:
                zra zraVar = (zra) obj6;
                i09 i09Var = (i09) obj5;
                ArrayList arrayList2 = (ArrayList) obj;
                int i2 = zraVar.d;
                ij7.s1(i2).k4((ArrayList) obj2, true);
                ij7.s1(i2).d4((ArrayList) obj3, true);
                qm.g(i2).d((ArrayList) obj4);
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    xa7 xa7Var = (xa7) arrayList2.get(i3);
                    if (xa7Var.B2() && xa7Var.k.reactions != null) {
                        xa7Var.T2 = true;
                    }
                    xa7Var.O5(zraVar.x, true);
                    zraVar.n.add(xa7Var);
                }
                zraVar.G(true);
                bm.g3(i09Var, 540L);
                break;
        }
    }
}
