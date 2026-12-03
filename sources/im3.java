// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class im3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jm3 b;

    public /* synthetic */ im3(jm3 jm3Var, byte b) {
        this.a = b;
        this.b = jm3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jm3 jm3Var = this.b;
        switch (b) {
            case 0:
                jm3Var.c = false;
                jm3Var.b.run();
                ArrayList arrayList = jm3Var.h;
                if (arrayList.isEmpty() || System.currentTimeMillis() - jm3Var.f > 3600000) {
                    arrayList.clear();
                    jm3Var.e = false;
                    jm3Var.g = null;
                    jm3Var.a();
                    break;
                }
                break;
            default:
                jm3Var.i = false;
                break;
        }
    }
}
