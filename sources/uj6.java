// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class uj6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zj6 b;
    public final /* synthetic */ yj6 c;

    public /* synthetic */ uj6(zj6 zj6Var, yj6 yj6Var, byte b) {
        this.a = b;
        this.b = zj6Var;
        this.c = yj6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yj6 yj6Var = this.c;
        zj6 zj6Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = zj6Var.J;
                arrayList.remove(yj6Var);
                zj6Var.K.l(yj6Var.a);
                if (arrayList.isEmpty()) {
                    zj6.s();
                }
                ov7.e().k(ov7.I4, new Object[0]);
                break;
            case 1:
                ArrayList arrayList2 = zj6Var.J;
                arrayList2.remove(yj6Var);
                zj6Var.K.l(yj6Var.a);
                if (arrayList2.isEmpty()) {
                    zj6.s();
                }
                ov7.e().k(ov7.I4, new Object[0]);
                break;
            default:
                ArrayList arrayList3 = zj6Var.J;
                arrayList3.remove(yj6Var);
                zj6Var.K.l(yj6Var.a);
                if (arrayList3.isEmpty()) {
                    zj6.s();
                }
                ov7.e().k(ov7.I4, new Object[0]);
                break;
        }
    }
}
