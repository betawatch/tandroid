// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class su6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tu6 b;

    public /* synthetic */ su6(tu6 tu6Var, byte b) {
        this.a = b;
        this.b = tu6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tu6 tu6Var = this.b;
        switch (b) {
            case 0:
                tu6Var.d();
                bm.f3(new su6(tu6Var, (byte) 1));
                break;
            default:
                tu6Var.X = false;
                tu6Var.Y = false;
                tu6Var.Z = null;
                ArrayList arrayList = tu6Var.a0;
                tu6Var.a0 = null;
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
