// default package

import java.util.ArrayList;
import java.util.List;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class b75 implements vjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ b75(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00e2  */
    @Override // vjf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        ii3 ii3Var;
        bk3 bk3Var;
        e eVar;
        fo5 parentLayout;
        byte b = this.a;
        Object obj5 = this.c;
        Object obj6 = this.b;
        switch (b) {
            case 0:
                c cVar = (c) obj6;
                e2g e2gVar = (e2g) obj5;
                coe coeVar = (coe) obj;
                v75 v75Var = (v75) obj2;
                byte[] bArr = (byte[]) obj3;
                String str = (String) obj4;
                if (coeVar != null && v75Var != null && bArr != null) {
                    c.V("prepare disable backup: transfer ready, initing storage with new secret phrase!");
                    s75 s75Var = new s75();
                    s75Var.c = bArr;
                    s75Var.b = v75Var.b();
                    s75Var.a = coeVar;
                    cVar.c.q(zhf.h(cVar.a).e(), bArr, v75Var, new i75(cVar, s75Var, e2gVar));
                    break;
                } else {
                    c.o("prepare disable backup, failed to prepare transfer: ".concat(str == null ? "NULL_ERROR" : str));
                    if (str == null) {
                        str = "NULL_ERROR";
                    }
                    e2gVar.a(null, str);
                    break;
                }
            case 1:
                xb8 xb8Var = (xb8) obj6;
                neb nebVar = (neb) obj5;
                Long l = (Long) obj;
                Runnable runnable = (Runnable) obj2;
                Boolean bool = (Boolean) obj3;
                Long l2 = (Long) obj4;
                efb efbVar = xb8Var.n0;
                if (!bool.booleanValue()) {
                    long currentTimeMillis = System.currentTimeMillis();
                    y40 y40Var = xb8Var.q2;
                    if (y40Var == null || ((dfb) y40Var.c) != null) {
                        dfb dfbVar = (dfb) y40Var.c;
                        dfbVar.firstFrameRendered = false;
                        y40Var.a = false;
                        dfbVar.setOnReadyListener(new pa8(runnable, currentTimeMillis, (byte) 0));
                        ((web) xb8Var.u1).g(false);
                        d79 d79Var = xb8Var.d0;
                        if (d79Var != null) {
                            d79Var.setAnimation(xb8Var.b1.u);
                        }
                        if (xb8Var.v2 > 0 && l.longValue() > xb8Var.v2 - 1400) {
                            l = 0L;
                        }
                        xb8Var.I0(l.longValue(), true);
                        xb8Var.x3 = false;
                        pm.i3(runnable, 400L);
                        if (bool.booleanValue()) {
                            xb8Var.W0(false);
                            break;
                        }
                    } else {
                        ((web) xb8Var.u1).g(false);
                        xb8Var.setActive(true);
                        xb8Var.x3 = false;
                        xb8Var.M0 = new mt2(runnable, (byte) 4);
                        if (bool.booleanValue()) {
                            xb8Var.W0(false);
                        }
                        pm.i3(runnable, 400L);
                        break;
                    }
                } else {
                    e eVar2 = efbVar.f;
                    if (eVar2 != null && (parentLayout = eVar2.getParentLayout()) != null) {
                        List fragmentStack = parentLayout.getFragmentStack();
                        ArrayList arrayList = new ArrayList();
                        for (int size = fragmentStack.size() - 1; size >= 0; size--) {
                            e eVar3 = (e) fragmentStack.get(size);
                            if (eVar3 instanceof jl3) {
                                jl3 jl3Var = (jl3) eVar3;
                                jl3Var.n3();
                                bk3 bk3Var2 = jl3Var.I0;
                                ii3 e = bk3Var2 != null ? bk3Var2.e(l2.longValue()) : null;
                                for (int i = 0; i < arrayList.size(); i++) {
                                    ((ActionBarLayout) parentLayout).c0((e) arrayList.get(i), false);
                                }
                                ii3Var = e;
                                bk3Var = bk3Var2;
                                eVar = efbVar.f;
                                if (eVar != null) {
                                    eVar.clearSheets();
                                }
                                efbVar.z();
                                xb8Var.x3 = false;
                                if (bk3Var != null || !bk3Var.k(l2.longValue())) {
                                    nebVar.Y(jeb.c(ii3Var));
                                    pm.i3(runnable, 400L);
                                    break;
                                } else {
                                    bk3Var.f0.add(new li7(ii3Var, bk3Var, l2, nebVar, runnable, (byte) 6));
                                    break;
                                }
                            } else {
                                arrayList.add(eVar3);
                            }
                        }
                    }
                    ii3Var = null;
                    bk3Var = null;
                    eVar = efbVar.f;
                    if (eVar != null) {
                    }
                    efbVar.z();
                    xb8Var.x3 = false;
                    if (bk3Var != null) {
                    }
                    nebVar.Y(jeb.c(ii3Var));
                    pm.i3(runnable, 400L);
                }
                break;
            default:
                hla hlaVar = (hla) obj6;
                lw8 lw8Var = (lw8) obj5;
                ArrayList arrayList2 = (ArrayList) obj;
                int i2 = hlaVar.d;
                gg7.w1(i2).o4((ArrayList) obj2, true);
                gg7.w1(i2).h4((ArrayList) obj3, true);
                en.g(i2).d((ArrayList) obj4);
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    z77 z77Var = (z77) arrayList2.get(i3);
                    if (z77Var.L2() && z77Var.k.reactions != null) {
                        z77Var.W2 = true;
                    }
                    z77Var.a6(hlaVar.x, true);
                    hlaVar.n.add(z77Var);
                }
                hlaVar.G(true);
                pm.i3(lw8Var, 540L);
                break;
        }
    }
}
