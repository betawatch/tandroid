// default package

import java.util.ArrayList;
import java.util.List;
import org.telegram.tlgen.TLMethod_wallet_sendTransfer;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class he5 implements hyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ he5(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e2  */
    @Override // hyc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        dn3 dn3Var;
        vo3 vo3Var;
        e eVar;
        hx5 parentLayout;
        byte b = this.a;
        Object obj5 = this.c;
        Object obj6 = this.b;
        switch (b) {
            case 0:
                c cVar = (c) obj6;
                rgd rgdVar = (rgd) obj5;
                TLMethod_wallet_sendTransfer tLMethod_wallet_sendTransfer = (TLMethod_wallet_sendTransfer) obj;
                ye5 ye5Var = (ye5) obj2;
                byte[] bArr = (byte[]) obj3;
                String str = (String) obj4;
                if (tLMethod_wallet_sendTransfer != null && ye5Var != null && bArr != null) {
                    c.V("prepare disable backup: transfer ready, initing storage with new secret phrase!");
                    ve5 ve5Var = new ve5();
                    ve5Var.c = bArr;
                    ve5Var.b = ye5Var.b();
                    ve5Var.a = tLMethod_wallet_sendTransfer;
                    cVar.c.q(hwc.h(cVar.a).e(), bArr, ye5Var, new je5(cVar, ve5Var, rgdVar));
                    break;
                } else {
                    c.o("prepare disable backup, failed to prepare transfer: ".concat(str == null ? "NULL_ERROR" : str));
                    if (str == null) {
                        str = "NULL_ERROR";
                    }
                    rgdVar.a(null, str);
                    break;
                }
            case 1:
                jn8 jn8Var = (jn8) obj6;
                svb svbVar = (svb) obj5;
                Long l = (Long) obj;
                Runnable runnable = (Runnable) obj2;
                Boolean bool = (Boolean) obj3;
                Long l2 = (Long) obj4;
                lwb lwbVar = jn8Var.n0;
                if (!bool.booleanValue()) {
                    long currentTimeMillis = System.currentTimeMillis();
                    u50 u50Var = jn8Var.q2;
                    if (u50Var == null || ((kwb) u50Var.c) != null) {
                        kwb kwbVar = (kwb) u50Var.c;
                        kwbVar.firstFrameRendered = false;
                        u50Var.a = false;
                        kwbVar.setOnReadyListener(new wl8(runnable, currentTimeMillis, null == true ? 1 : 0));
                        ((cwb) jn8Var.u1).g(false);
                        yj9 yj9Var = jn8Var.d0;
                        if (yj9Var != null) {
                            yj9Var.setAnimation(jn8Var.b1.u);
                        }
                        if (jn8Var.v2 > 0 && l.longValue() > jn8Var.v2 - 1400) {
                            l = 0L;
                        }
                        jn8Var.I0(l.longValue(), true);
                        jn8Var.x3 = false;
                        cn.h3(runnable, 400L);
                        if (bool.booleanValue()) {
                            jn8Var.W0(false);
                            break;
                        }
                    } else {
                        ((cwb) jn8Var.u1).g(false);
                        jn8Var.setActive(true);
                        jn8Var.x3 = false;
                        jn8Var.M0 = new fy2(runnable, (byte) 4);
                        if (bool.booleanValue()) {
                            jn8Var.W0(false);
                        }
                        cn.h3(runnable, 400L);
                        break;
                    }
                } else {
                    e eVar2 = lwbVar.f;
                    if (eVar2 != null && (parentLayout = eVar2.getParentLayout()) != null) {
                        List fragmentStack = parentLayout.getFragmentStack();
                        ArrayList arrayList = new ArrayList();
                        for (int size = fragmentStack.size() - 1; size >= 0; size--) {
                            e eVar3 = (e) fragmentStack.get(size);
                            if (eVar3 instanceof gq3) {
                                gq3 gq3Var = (gq3) eVar3;
                                gq3Var.n3();
                                vo3 vo3Var2 = gq3Var.I0;
                                dn3 e = vo3Var2 != null ? vo3Var2.e(l2.longValue()) : null;
                                for (int i = 0; i < arrayList.size(); i++) {
                                    ((ActionBarLayout) parentLayout).c0((e) arrayList.get(i), false);
                                }
                                dn3Var = e;
                                vo3Var = vo3Var2;
                                eVar = lwbVar.f;
                                if (eVar != null) {
                                    eVar.clearSheets();
                                }
                                lwbVar.z();
                                jn8Var.x3 = false;
                                if (vo3Var != null || !vo3Var.k(l2.longValue())) {
                                    svbVar.Y(ovb.c(dn3Var));
                                    cn.h3(runnable, 400L);
                                    break;
                                } else {
                                    vo3Var.f0.add(new tz7((Object) dn3Var, (Object) vo3Var, (Object) l2, (Object) svbVar, (Object) runnable, (byte) 6));
                                    break;
                                }
                            } else {
                                arrayList.add(eVar3);
                            }
                        }
                    }
                    dn3Var = null;
                    vo3Var = null;
                    eVar = lwbVar.f;
                    if (eVar != null) {
                    }
                    lwbVar.z();
                    jn8Var.x3 = false;
                    if (vo3Var != null) {
                    }
                    svbVar.Y(ovb.c(dn3Var));
                    cn.h3(runnable, 400L);
                }
                break;
            default:
                m1b m1bVar = (m1b) obj6;
                s89 s89Var = (s89) obj5;
                ArrayList arrayList2 = (ArrayList) obj;
                int i2 = m1bVar.d;
                pq7.v1(i2).o4((ArrayList) obj2, true);
                pq7.v1(i2).h4((ArrayList) obj3, true);
                rn.g(i2).d((ArrayList) obj4);
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    fi7 fi7Var = (fi7) arrayList2.get(i3);
                    if (fi7Var.J2() && fi7Var.k.reactions != null) {
                        fi7Var.V2 = true;
                    }
                    fi7Var.Y5(m1bVar.x, true);
                    m1bVar.n.add(fi7Var);
                }
                m1bVar.G(true);
                cn.h3(s89Var, 540L);
                break;
        }
    }
}
