// default package

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c55 implements phc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ c55(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e2  */
    @Override // phc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        th3 th3Var;
        nj3 nj3Var;
        e eVar;
        xn5 parentLayout;
        byte b = this.a;
        Object obj5 = this.c;
        Object obj6 = this.b;
        switch (b) {
            case 0:
                c cVar = (c) obj6;
                nyc nycVar = (nyc) obj5;
                TL_wallet.sendTransfer sendtransfer = (TL_wallet.sendTransfer) obj;
                s55 s55Var = (s55) obj2;
                byte[] bArr = (byte[]) obj3;
                String str = (String) obj4;
                if (sendtransfer != null && s55Var != null && bArr != null) {
                    c.S("prepare disable backup: transfer ready, initing storage with new secret phrase!");
                    p55 p55Var = new p55();
                    p55Var.c = bArr;
                    p55Var.b = s55Var.b();
                    p55Var.a = sendtransfer;
                    cVar.c.q(bgc.h(cVar.a).e(), bArr, s55Var, new gy1(cVar, p55Var, nycVar));
                    break;
                } else {
                    c.m("prepare disable backup, failed to prepare transfer: ".concat(str == null ? "NULL_ERROR" : str));
                    if (str == null) {
                        str = "NULL_ERROR";
                    }
                    nycVar.a(null, str);
                    break;
                }
            case 1:
                xa8 xa8Var = (xa8) obj6;
                ugb ugbVar = (ugb) obj5;
                Long l = (Long) obj;
                Runnable runnable = (Runnable) obj2;
                Boolean bool = (Boolean) obj3;
                Long l2 = (Long) obj4;
                nhb nhbVar = xa8Var.z0;
                if (!bool.booleanValue()) {
                    long currentTimeMillis = System.currentTimeMillis();
                    m30 m30Var = xa8Var.C2;
                    if (m30Var == null || ((mhb) m30Var.c) != null) {
                        mhb mhbVar = (mhb) m30Var.c;
                        mhbVar.firstFrameRendered = false;
                        m30Var.a = false;
                        mhbVar.setOnReadyListener(new i98(runnable, currentTimeMillis, null == true ? 1 : 0));
                        ((ehb) xa8Var.G1).g(false);
                        u69 u69Var = xa8Var.p0;
                        if (u69Var != null) {
                            u69Var.setAnimation(xa8Var.n1.u);
                        }
                        if (xa8Var.H2 > 0 && l.longValue() > xa8Var.H2 - 1400) {
                            l = 0L;
                        }
                        xa8Var.O0(l.longValue(), true);
                        xa8Var.J3 = false;
                        gl.e3(runnable, 400L);
                        if (bool.booleanValue()) {
                            xa8Var.c1(false);
                            break;
                        }
                    } else {
                        ((ehb) xa8Var.G1).g(false);
                        xa8Var.setActive(true);
                        xa8Var.J3 = false;
                        xa8Var.Y0 = new gu2(runnable, (byte) 5);
                        if (bool.booleanValue()) {
                            xa8Var.c1(false);
                        }
                        gl.e3(runnable, 400L);
                        break;
                    }
                } else {
                    e eVar2 = nhbVar.f;
                    if (eVar2 != null && (parentLayout = eVar2.getParentLayout()) != null) {
                        List fragmentStack = parentLayout.getFragmentStack();
                        ArrayList arrayList = new ArrayList();
                        for (int size = fragmentStack.size() - 1; size >= 0; size--) {
                            e eVar3 = (e) fragmentStack.get(size);
                            if (eVar3 instanceof yk3) {
                                yk3 yk3Var = (yk3) eVar3;
                                yk3Var.f3();
                                nj3 nj3Var2 = yk3Var.F0;
                                th3 e = nj3Var2 != null ? nj3Var2.e(l2.longValue()) : null;
                                for (int i = 0; i < arrayList.size(); i++) {
                                    ((ActionBarLayout) parentLayout).c0((e) arrayList.get(i), false);
                                }
                                th3Var = e;
                                nj3Var = nj3Var2;
                                eVar = nhbVar.f;
                                if (eVar != null) {
                                    eVar.clearSheets();
                                }
                                nhbVar.z();
                                xa8Var.J3 = false;
                                if (nj3Var != null || !nj3Var.k(l2.longValue())) {
                                    ugbVar.Y(pgb.c(th3Var));
                                    gl.e3(runnable, 400L);
                                    break;
                                } else {
                                    nj3Var.c0.add(new it7(th3Var, nj3Var, l2, ugbVar, runnable, (byte) 5));
                                    break;
                                }
                            } else {
                                arrayList.add(eVar3);
                            }
                        }
                    }
                    th3Var = null;
                    nj3Var = null;
                    eVar = nhbVar.f;
                    if (eVar != null) {
                    }
                    nhbVar.z();
                    xa8Var.J3 = false;
                    if (nj3Var != null) {
                    }
                    ugbVar.Y(pgb.c(th3Var));
                    gl.e3(runnable, 400L);
                }
                break;
            default:
                qna qnaVar = (qna) obj6;
                q79 q79Var = (q79) obj5;
                ArrayList arrayList2 = (ArrayList) obj;
                int i2 = qnaVar.d;
                fg7.s1(i2).j4((ArrayList) obj2, true);
                fg7.s1(i2).c4((ArrayList) obj3, true);
                vl.g(i2).d((ArrayList) obj4);
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    a87 a87Var = (a87) arrayList2.get(i3);
                    if (a87Var.z2() && a87Var.k.reactions != null) {
                        a87Var.S2 = true;
                    }
                    a87Var.J5(qnaVar.x, true);
                    qnaVar.n.add(a87Var);
                }
                qnaVar.G(true);
                gl.e3(q79Var, 540L);
                break;
        }
    }
}
