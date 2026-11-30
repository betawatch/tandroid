// default package

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e45 implements kgc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ e45(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e2  */
    @Override // kgc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        ah3 ah3Var;
        ui3 ui3Var;
        e eVar;
        zm5 parentLayout;
        byte b = this.a;
        Object obj5 = this.c;
        Object obj6 = this.b;
        switch (b) {
            case 0:
                c cVar = (c) obj6;
                jxc jxcVar = (jxc) obj5;
                TL_wallet.sendTransfer sendtransfer = (TL_wallet.sendTransfer) obj;
                u45 u45Var = (u45) obj2;
                byte[] bArr = (byte[]) obj3;
                String str = (String) obj4;
                if (sendtransfer != null && u45Var != null && bArr != null) {
                    c.S("prepare disable backup: transfer ready, initing storage with new secret phrase!");
                    r45 r45Var = new r45();
                    r45Var.c = bArr;
                    r45Var.b = u45Var.b();
                    r45Var.a = sendtransfer;
                    cVar.c.q(wec.h(cVar.a).e(), bArr, u45Var, new ux1(cVar, r45Var, jxcVar));
                    break;
                } else {
                    c.m("prepare disable backup, failed to prepare transfer: ".concat(str == null ? "NULL_ERROR" : str));
                    if (str == null) {
                        str = "NULL_ERROR";
                    }
                    jxcVar.a(null, str);
                    break;
                }
            case 1:
                t98 t98Var = (t98) obj6;
                qfb qfbVar = (qfb) obj5;
                Long l = (Long) obj;
                Runnable runnable = (Runnable) obj2;
                Boolean bool = (Boolean) obj3;
                Long l2 = (Long) obj4;
                jgb jgbVar = t98Var.z0;
                if (!bool.booleanValue()) {
                    long currentTimeMillis = System.currentTimeMillis();
                    c30 c30Var = t98Var.C2;
                    if (c30Var == null || ((igb) c30Var.c) != null) {
                        igb igbVar = (igb) c30Var.c;
                        igbVar.firstFrameRendered = false;
                        c30Var.a = false;
                        igbVar.setOnReadyListener(new f88(runnable, currentTimeMillis, null == true ? 1 : 0));
                        ((agb) t98Var.G1).g(false);
                        s59 s59Var = t98Var.p0;
                        if (s59Var != null) {
                            s59Var.setAnimation(t98Var.n1.u);
                        }
                        if (t98Var.H2 > 0 && l.longValue() > t98Var.H2 - 1400) {
                            l = 0L;
                        }
                        t98Var.O0(l.longValue(), true);
                        t98Var.J3 = false;
                        hl.e3(runnable, 400L);
                        if (bool.booleanValue()) {
                            t98Var.c1(false);
                            break;
                        }
                    } else {
                        ((agb) t98Var.G1).g(false);
                        t98Var.setActive(true);
                        t98Var.J3 = false;
                        t98Var.Y0 = new nt2(runnable, (byte) 5);
                        if (bool.booleanValue()) {
                            t98Var.c1(false);
                        }
                        hl.e3(runnable, 400L);
                        break;
                    }
                } else {
                    e eVar2 = jgbVar.f;
                    if (eVar2 != null && (parentLayout = eVar2.getParentLayout()) != null) {
                        List fragmentStack = parentLayout.getFragmentStack();
                        ArrayList arrayList = new ArrayList();
                        for (int size = fragmentStack.size() - 1; size >= 0; size--) {
                            e eVar3 = (e) fragmentStack.get(size);
                            if (eVar3 instanceof gk3) {
                                gk3 gk3Var = (gk3) eVar3;
                                gk3Var.f3();
                                ui3 ui3Var2 = gk3Var.F0;
                                ah3 e = ui3Var2 != null ? ui3Var2.e(l2.longValue()) : null;
                                for (int i = 0; i < arrayList.size(); i++) {
                                    ((ActionBarLayout) parentLayout).c0((e) arrayList.get(i), false);
                                }
                                ah3Var = e;
                                ui3Var = ui3Var2;
                                eVar = jgbVar.f;
                                if (eVar != null) {
                                    eVar.clearSheets();
                                }
                                jgbVar.z();
                                t98Var.J3 = false;
                                if (ui3Var != null || !ui3Var.k(l2.longValue())) {
                                    qfbVar.Y(lfb.c(ah3Var));
                                    hl.e3(runnable, 400L);
                                    break;
                                } else {
                                    ui3Var.c0.add(new fs7(ah3Var, ui3Var, l2, qfbVar, runnable, (byte) 5));
                                    break;
                                }
                            } else {
                                arrayList.add(eVar3);
                            }
                        }
                    }
                    ah3Var = null;
                    ui3Var = null;
                    eVar = jgbVar.f;
                    if (eVar != null) {
                    }
                    jgbVar.z();
                    t98Var.J3 = false;
                    if (ui3Var != null) {
                    }
                    qfbVar.Y(lfb.c(ah3Var));
                    hl.e3(runnable, 400L);
                }
                break;
            default:
                kma kmaVar = (kma) obj6;
                o69 o69Var = (o69) obj5;
                ArrayList arrayList2 = (ArrayList) obj;
                int i2 = kmaVar.d;
                ef7.s1(i2).j4((ArrayList) obj2, true);
                ef7.s1(i2).c4((ArrayList) obj3, true);
                wl.g(i2).d((ArrayList) obj4);
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    a77 a77Var = (a77) arrayList2.get(i3);
                    if (a77Var.z2() && a77Var.k.reactions != null) {
                        a77Var.S2 = true;
                    }
                    a77Var.J5(kmaVar.x, true);
                    kmaVar.n.add(a77Var);
                }
                kmaVar.G(true);
                hl.e3(o69Var, 540L);
                break;
        }
    }
}
