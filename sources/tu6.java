// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tu6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uu6 b;

    public /* synthetic */ tu6(uu6 uu6Var, byte b) {
        this.a = b;
        this.b = uu6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        uu6 uu6Var = this.b;
        switch (b) {
            case 0:
                uu6Var.d();
                nm.h3(new tu6(uu6Var, (byte) 1));
                break;
            default:
                uu6Var.X = false;
                uu6Var.Y = false;
                uu6Var.Z = null;
                ArrayList arrayList = uu6Var.a0;
                uu6Var.a0 = null;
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
