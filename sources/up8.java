// default package

import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class up8 extends qp8 {
    public final qu6 b;
    public final mga c;

    public up8(mga mgaVar) {
        qt5 qt5Var;
        this.c = mgaVar;
        qu6 qu6Var = mgaVar.y;
        this.b = qu6Var;
        this.a.q0(bm.M(7.0f));
        ImageReceiver imageReceiver = this.a;
        imageReceiver.o0(0, 0, true);
        String str = qu6Var.g;
        int i = qu6Var.C;
        if (str != null) {
            qt5Var = qt5.g(str);
        } else {
            String str2 = qu6Var.c;
            if (str2 != null) {
                qt5Var = qt5.g(str2);
            } else if (qu6Var.I == null) {
                imageReceiver.f();
                qt5Var = null;
            } else if (!qu6Var.b || qu6Var.d()) {
                StringBuilder l = ms9.l(i, "thumb://", ":");
                l.append(qu6Var.I);
                qt5Var = qt5.g(l.toString());
                imageReceiver.o0(qu6Var.J, qu6Var.K, true);
            } else {
                StringBuilder l2 = ms9.l(i, "vthumb://", ":");
                l2.append(qu6Var.I);
                qt5Var = qt5.g(l2.toString());
            }
        }
        qt5 qt5Var2 = qt5Var;
        if (qt5Var2 != null) {
            imageReceiver.d0(qt5Var2, null, null, null, null, 0);
        } else {
            imageReceiver.f();
        }
    }
}
