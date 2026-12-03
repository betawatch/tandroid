// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
