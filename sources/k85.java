// default package

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k85 implements zmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ k85(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e2  */
    @Override // zmc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        kj3 kj3Var;
        dl3 dl3Var;
        e eVar;
        ir5 parentLayout;
        byte b = this.a;
        Object obj5 = this.c;
        Object obj6 = this.b;
        switch (b) {
            case 0:
                c cVar = (c) obj6;
                x3d x3dVar = (x3d) obj5;
                TL_wallet.sendTransfer sendtransfer = (TL_wallet.sendTransfer) obj;
                b95 b95Var = (b95) obj2;
                byte[] bArr = (byte[]) obj3;
                String str = (String) obj4;
                if (sendtransfer != null && b95Var != null && bArr != null) {
                    c.S("prepare disable backup: transfer ready, initing storage with new secret phrase!");
                    y85 y85Var = new y85();
                    y85Var.c = bArr;
                    y85Var.b = b95Var.b();
                    y85Var.a = sendtransfer;
                    cVar.c.q(ilc.h(cVar.a).e(), bArr, b95Var, new ux1(cVar, y85Var, x3dVar));
                    break;
                } else {
                    c.m("prepare disable backup, failed to prepare transfer: ".concat(str == null ? "NULL_ERROR" : str));
                    if (str == null) {
                        str = "NULL_ERROR";
                    }
                    x3dVar.a(null, str);
                    break;
                }
            case 1:
                hf8 hf8Var = (hf8) obj6;
                zlb zlbVar = (zlb) obj5;
                Long l = (Long) obj;
                Runnable runnable = (Runnable) obj2;
                Boolean bool = (Boolean) obj3;
                Long l2 = (Long) obj4;
                smb smbVar = hf8Var.k0;
                if (!bool.booleanValue()) {
                    long currentTimeMillis = System.currentTimeMillis();
                    k40 k40Var = hf8Var.n2;
                    if (k40Var == null || ((rmb) k40Var.c) != null) {
                        rmb rmbVar = (rmb) k40Var.c;
                        rmbVar.firstFrameRendered = false;
                        k40Var.a = false;
                        rmbVar.setOnReadyListener(new td8(runnable, currentTimeMillis, null == true ? 1 : 0));
                        ((jmb) hf8Var.r1).g(false);
                        jb9 jb9Var = hf8Var.a0;
                        if (jb9Var != null) {
                            jb9Var.setAnimation(hf8Var.Y0.u);
                        }
                        if (hf8Var.s2 > 0 && l.longValue() > hf8Var.s2 - 1400) {
                            l = 0L;
                        }
                        hf8Var.I0(l.longValue(), true);
                        hf8Var.u3 = false;
                        bm.g3(runnable, 400L);
                        if (bool.booleanValue()) {
                            hf8Var.W0(false);
                            break;
                        }
                    } else {
                        ((jmb) hf8Var.r1).g(false);
                        hf8Var.setActive(true);
                        hf8Var.u3 = false;
                        hf8Var.J0 = new uv2(runnable, (byte) 4);
                        if (bool.booleanValue()) {
                            hf8Var.W0(false);
                        }
                        bm.g3(runnable, 400L);
                        break;
                    }
                } else {
                    e eVar2 = smbVar.f;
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
                                eVar = smbVar.f;
                                if (eVar != null) {
                                    eVar.clearSheets();
                                }
                                smbVar.z();
                                hf8Var.u3 = false;
                                if (dl3Var != null || !dl3Var.k(l2.longValue())) {
                                    zlbVar.Y(ulb.c(kj3Var));
                                    bm.g3(runnable, 400L);
                                    break;
                                } else {
                                    dl3Var.c0.add(new e98((Object) kj3Var, (Object) dl3Var, (Object) l2, (Object) zlbVar, (Object) runnable, (byte) 4));
                                    break;
                                }
                            } else {
                                arrayList.add(eVar3);
                            }
                        }
                    }
                    kj3Var = null;
                    dl3Var = null;
                    eVar = smbVar.f;
                    if (eVar != null) {
                    }
                    smbVar.z();
                    hf8Var.u3 = false;
                    if (dl3Var != null) {
                    }
                    zlbVar.Y(ulb.c(kj3Var));
                    bm.g3(runnable, 400L);
                }
                break;
            default:
                fsa fsaVar = (fsa) obj6;
                ly8 ly8Var = (ly8) obj5;
                ArrayList arrayList2 = (ArrayList) obj;
                int i2 = fsaVar.d;
                oj7.s1(i2).k4((ArrayList) obj2, true);
                oj7.s1(i2).d4((ArrayList) obj3, true);
                qm.g(i2).d((ArrayList) obj4);
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    db7 db7Var = (db7) arrayList2.get(i3);
                    if (db7Var.B2() && db7Var.k.reactions != null) {
                        db7Var.T2 = true;
                    }
                    db7Var.O5(fsaVar.x, true);
                    fsaVar.n.add(db7Var);
                }
                fsaVar.G(true);
                bm.g3(ly8Var, 540L);
                break;
        }
    }
}
