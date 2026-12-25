// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class uq3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vq3 b;

    public /* synthetic */ uq3(vq3 vq3Var, byte b) {
        this.a = b;
        this.b = vq3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vq3 vq3Var = this.b;
        switch (b) {
            case 0:
                vq3Var.c = false;
                vq3Var.b.run();
                ArrayList arrayList = vq3Var.h;
                if (arrayList.isEmpty() || System.currentTimeMillis() - vq3Var.f > 3600000) {
                    arrayList.clear();
                    vq3Var.e = false;
                    vq3Var.g = null;
                    vq3Var.a();
                    break;
                }
                break;
            default:
                vq3Var.i = false;
                break;
        }
    }
}
