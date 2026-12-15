// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class pu6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qu6 b;

    public /* synthetic */ pu6(qu6 qu6Var, byte b) {
        this.a = b;
        this.b = qu6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qu6 qu6Var = this.b;
        switch (b) {
            case 0:
                qu6Var.d();
                bm.f3(new pu6(qu6Var, (byte) 1));
                break;
            default:
                qu6Var.X = false;
                qu6Var.Y = false;
                qu6Var.Z = null;
                ArrayList arrayList = qu6Var.a0;
                qu6Var.a0 = null;
                if (arrayList != null) {
                    for (int i = 0; i < arrayList.size(); i++) {
                        ((Runnable) arrayList.get(i)).run();
                    }
                    break;
                }
                break;
        }
    }
}
