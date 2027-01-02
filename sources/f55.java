// default package

import java.util.ArrayList;
import java.util.List;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class f55 implements ujf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ f55(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e2  */
    @Override // ujf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        fh3 fh3Var;
        xi3 xi3Var;
        e eVar;
        hm5 parentLayout;
        byte b = this.a;
        Object obj5 = this.c;
        Object obj6 = this.b;
        switch (b) {
            case 0:
                c cVar = (c) obj6;
                a2g a2gVar = (a2g) obj5;
                joe joeVar = (joe) obj;
                z55 z55Var = (z55) obj2;
                byte[] bArr = (byte[]) obj3;
                String str = (String) obj4;
                if (joeVar != null && z55Var != null && bArr != null) {
                    c.V("prepare disable backup: transfer ready, initing storage with new secret phrase!");
                    w55 w55Var = new w55();
                    w55Var.c = bArr;
                    w55Var.b = z55Var.b();
                    w55Var.a = joeVar;
                    cVar.c.q(yhf.h(cVar.a).e(), bArr, z55Var, new m55(cVar, w55Var, a2gVar));
                    break;
                } else {
                    c.o("prepare disable backup, failed to prepare transfer: ".concat(str == null ? "NULL_ERROR" : str));
                    if (str == null) {
                        str = "NULL_ERROR";
                    }
                    a2gVar.a(null, str);
                    break;
                }
            case 1:
                f98 f98Var = (f98) obj6;
                e9b e9bVar = (e9b) obj5;
                Long l = (Long) obj;
                Runnable runnable = (Runnable) obj2;
                Boolean bool = (Boolean) obj3;
                Long l2 = (Long) obj4;
                v9b v9bVar = f98Var.n0;
                if (!bool.booleanValue()) {
                    long currentTimeMillis = System.currentTimeMillis();
                    x40 x40Var = f98Var.q2;
                    if (x40Var == null || ((u9b) x40Var.c) != null) {
                        u9b u9bVar = (u9b) x40Var.c;
                        u9bVar.firstFrameRendered = false;
                        x40Var.a = false;
                        u9bVar.setOnReadyListener(new w78(runnable, currentTimeMillis, null == true ? 1 : 0));
                        ((n9b) f98Var.u1).g(false);
                        p39 p39Var = f98Var.d0;
                        if (p39Var != null) {
                            p39Var.setAnimation(f98Var.b1.u);
                        }
                        if (f98Var.v2 > 0 && l.longValue() > f98Var.v2 - 1400) {
                            l = 0L;
                        }
                        f98Var.I0(l.longValue(), true);
                        f98Var.x3 = false;
                        pm.i3(runnable, 400L);
                        if (bool.booleanValue()) {
                            f98Var.W0(false);
                            break;
                        }
                    } else {
                        ((n9b) f98Var.u1).g(false);
                        f98Var.setActive(true);
                        f98Var.x3 = false;
                        f98Var.M0 = new ps2(runnable, (byte) 4);
                        if (bool.booleanValue()) {
                            f98Var.W0(false);
                        }
                        pm.i3(runnable, 400L);
                        break;
                    }
                } else {
                    e eVar2 = v9bVar.f;
                    if (eVar2 != null && (parentLayout = eVar2.getParentLayout()) != null) {
                        List fragmentStack = parentLayout.getFragmentStack();
                        ArrayList arrayList = new ArrayList();
                        for (int size = fragmentStack.size() - 1; size >= 0; size--) {
                            e eVar3 = (e) fragmentStack.get(size);
                            if (eVar3 instanceof dk3) {
                                dk3 dk3Var = (dk3) eVar3;
                                dk3Var.n3();
                                xi3 xi3Var2 = dk3Var.I0;
                                fh3 e = xi3Var2 != null ? xi3Var2.e(l2.longValue()) : null;
                                for (int i = 0; i < arrayList.size(); i++) {
                                    ((ActionBarLayout) parentLayout).c0((e) arrayList.get(i), false);
                                }
                                fh3Var = e;
                                xi3Var = xi3Var2;
                                eVar = v9bVar.f;
                                if (eVar != null) {
                                    eVar.clearSheets();
                                }
                                v9bVar.z();
                                f98Var.x3 = false;
                                if (xi3Var != null || !xi3Var.k(l2.longValue())) {
                                    e9bVar.Y(a9b.c(fh3Var));
                                    pm.i3(runnable, 400L);
                                    break;
                                } else {
                                    xi3Var.f0.add(new wf7(fh3Var, xi3Var, l2, e9bVar, runnable, (byte) 6));
                                    break;
                                }
                            } else {
                                arrayList.add(eVar3);
                            }
                        }
                    }
                    fh3Var = null;
                    xi3Var = null;
                    eVar = v9bVar.f;
                    if (eVar != null) {
                    }
                    v9bVar.z();
                    f98Var.x3 = false;
                    if (xi3Var != null) {
                    }
                    e9bVar.Y(a9b.c(fh3Var));
                    pm.i3(runnable, 400L);
                }
                break;
            default:
                nga ngaVar = (nga) obj6;
                ft8 ft8Var = (ft8) obj5;
                ArrayList arrayList2 = (ArrayList) obj;
                int i2 = ngaVar.d;
                rd7.w1(i2).o4((ArrayList) obj2, true);
                rd7.w1(i2).h4((ArrayList) obj3, true);
                en.g(i2).d((ArrayList) obj4);
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    n57 n57Var = (n57) arrayList2.get(i3);
                    if (n57Var.L2() && n57Var.k.reactions != null) {
                        n57Var.W2 = true;
                    }
                    n57Var.a6(ngaVar.x, true);
                    ngaVar.n.add(n57Var);
                }
                ngaVar.G(true);
                pm.i3(ft8Var, 540L);
                break;
        }
    }
}
