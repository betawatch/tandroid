// default package

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b55 implements shc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ b55(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e2  */
    @Override // shc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        th3 th3Var;
        nj3 nj3Var;
        e eVar;
        wn5 parentLayout;
        byte b = this.a;
        Object obj5 = this.c;
        Object obj6 = this.b;
        switch (b) {
            case 0:
                c cVar = (c) obj6;
                oyc oycVar = (oyc) obj5;
                TL_wallet.sendTransfer sendtransfer = (TL_wallet.sendTransfer) obj;
                r55 r55Var = (r55) obj2;
                byte[] bArr = (byte[]) obj3;
                String str = (String) obj4;
                if (sendtransfer != null && r55Var != null && bArr != null) {
                    c.S("prepare disable backup: transfer ready, initing storage with new secret phrase!");
                    o55 o55Var = new o55();
                    o55Var.c = bArr;
                    o55Var.b = r55Var.b();
                    o55Var.a = sendtransfer;
                    cVar.c.q(dgc.h(cVar.a).e(), bArr, r55Var, new gy1(cVar, o55Var, oycVar));
                    break;
                } else {
                    c.m("prepare disable backup, failed to prepare transfer: ".concat(str == null ? "NULL_ERROR" : str));
                    if (str == null) {
                        str = "NULL_ERROR";
                    }
                    oycVar.a(null, str);
                    break;
                }
            case 1:
                ya8 ya8Var = (ya8) obj6;
                vgb vgbVar = (vgb) obj5;
                Long l = (Long) obj;
                Runnable runnable = (Runnable) obj2;
                Boolean bool = (Boolean) obj3;
                Long l2 = (Long) obj4;
                ohb ohbVar = ya8Var.z0;
                if (!bool.booleanValue()) {
                    long currentTimeMillis = System.currentTimeMillis();
                    m30 m30Var = ya8Var.C2;
                    if (m30Var == null || ((nhb) m30Var.c) != null) {
                        nhb nhbVar = (nhb) m30Var.c;
                        nhbVar.firstFrameRendered = false;
                        m30Var.a = false;
                        nhbVar.setOnReadyListener(new j98(runnable, currentTimeMillis, null == true ? 1 : 0));
                        ((fhb) ya8Var.G1).g(false);
                        w69 w69Var = ya8Var.p0;
                        if (w69Var != null) {
                            w69Var.setAnimation(ya8Var.n1.u);
                        }
                        if (ya8Var.H2 > 0 && l.longValue() > ya8Var.H2 - 1400) {
                            l = 0L;
                        }
                        ya8Var.O0(l.longValue(), true);
                        ya8Var.J3 = false;
                        gl.e3(runnable, 400L);
                        if (bool.booleanValue()) {
                            ya8Var.c1(false);
                            break;
                        }
                    } else {
                        ((fhb) ya8Var.G1).g(false);
                        ya8Var.setActive(true);
                        ya8Var.J3 = false;
                        ya8Var.Y0 = new gu2(runnable, (byte) 5);
                        if (bool.booleanValue()) {
                            ya8Var.c1(false);
                        }
                        gl.e3(runnable, 400L);
                        break;
                    }
                } else {
                    e eVar2 = ohbVar.f;
                    if (eVar2 != null && (parentLayout = eVar2.getParentLayout()) != null) {
                        List fragmentStack = parentLayout.getFragmentStack();
                        ArrayList arrayList = new ArrayList();
                        for (int size = fragmentStack.size() - 1; size >= 0; size--) {
                            e eVar3 = (e) fragmentStack.get(size);
                            if (eVar3 instanceof yk3) {
                                yk3 yk3Var = (yk3) eVar3;
                                yk3Var.g3();
                                nj3 nj3Var2 = yk3Var.F0;
                                th3 e = nj3Var2 != null ? nj3Var2.e(l2.longValue()) : null;
                                for (int i = 0; i < arrayList.size(); i++) {
                                    ((ActionBarLayout) parentLayout).c0((e) arrayList.get(i), false);
                                }
                                th3Var = e;
                                nj3Var = nj3Var2;
                                eVar = ohbVar.f;
                                if (eVar != null) {
                                    eVar.clearSheets();
                                }
                                ohbVar.z();
                                ya8Var.J3 = false;
                                if (nj3Var != null || !nj3Var.k(l2.longValue())) {
                                    vgbVar.Y(qgb.c(th3Var));
                                    gl.e3(runnable, 400L);
                                    break;
                                } else {
                                    nj3Var.c0.add(new jt7(th3Var, nj3Var, l2, vgbVar, runnable, (byte) 5));
                                    break;
                                }
                            } else {
                                arrayList.add(eVar3);
                            }
                        }
                    }
                    th3Var = null;
                    nj3Var = null;
                    eVar = ohbVar.f;
                    if (eVar != null) {
                    }
                    ohbVar.z();
                    ya8Var.J3 = false;
                    if (nj3Var != null) {
                    }
                    vgbVar.Y(qgb.c(th3Var));
                    gl.e3(runnable, 400L);
                }
                break;
            default:
                rna rnaVar = (rna) obj6;
                z39 z39Var = (z39) obj5;
                ArrayList arrayList2 = (ArrayList) obj;
                int i2 = rnaVar.d;
                fg7.s1(i2).j4((ArrayList) obj2, true);
                fg7.s1(i2).c4((ArrayList) obj3, true);
                vl.g(i2).d((ArrayList) obj4);
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    z77 z77Var = (z77) arrayList2.get(i3);
                    if (z77Var.z2() && z77Var.k.reactions != null) {
                        z77Var.S2 = true;
                    }
                    z77Var.J5(rnaVar.x, true);
                    rnaVar.n.add(z77Var);
                }
                rnaVar.G(true);
                gl.e3(z39Var, 540L);
                break;
        }
    }
}
