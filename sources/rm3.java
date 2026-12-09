// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rm3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sm3 b;

    public /* synthetic */ rm3(sm3 sm3Var, byte b) {
        this.a = b;
        this.b = sm3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sm3 sm3Var = this.b;
        switch (b) {
            case 0:
                sm3Var.c = false;
                sm3Var.b.run();
                ArrayList arrayList = sm3Var.h;
                if (arrayList.isEmpty() || System.currentTimeMillis() - sm3Var.f > 3600000) {
                    arrayList.clear();
                    sm3Var.e = false;
                    sm3Var.g = null;
                    sm3Var.a();
                    break;
                }
                break;
            default:
                sm3Var.i = false;
                break;
        }
    }
}
