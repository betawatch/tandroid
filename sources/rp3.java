// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rp3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sp3 b;

    public /* synthetic */ rp3(sp3 sp3Var, byte b) {
        this.a = b;
        this.b = sp3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sp3 sp3Var = this.b;
        switch (b) {
            case 0:
                sp3Var.c = false;
                sp3Var.b.run();
                ArrayList arrayList = sp3Var.h;
                if (arrayList.isEmpty() || System.currentTimeMillis() - sp3Var.f > 3600000) {
                    arrayList.clear();
                    sp3Var.e = false;
                    sp3Var.g = null;
                    sp3Var.a();
                    break;
                }
                break;
            default:
                sp3Var.i = false;
                break;
        }
    }
}
