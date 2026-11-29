// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rl3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sl3 b;

    public /* synthetic */ rl3(sl3 sl3Var, byte b) {
        this.a = b;
        this.b = sl3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sl3 sl3Var = this.b;
        switch (b) {
            case 0:
                sl3Var.c = false;
                sl3Var.b.run();
                ArrayList arrayList = sl3Var.h;
                if (arrayList.isEmpty() || System.currentTimeMillis() - sl3Var.f > 3600000) {
                    arrayList.clear();
                    sl3Var.e = false;
                    sl3Var.g = null;
                    sl3Var.a();
                    break;
                }
                break;
            default:
                sl3Var.i = false;
                break;
        }
    }
}
