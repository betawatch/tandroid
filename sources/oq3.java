// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oq3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pq3 b;

    public /* synthetic */ oq3(pq3 pq3Var, byte b) {
        this.a = b;
        this.b = pq3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pq3 pq3Var = this.b;
        switch (b) {
            case 0:
                pq3Var.c = false;
                pq3Var.b.run();
                ArrayList arrayList = pq3Var.h;
                if (arrayList.isEmpty() || System.currentTimeMillis() - pq3Var.f > 3600000) {
                    arrayList.clear();
                    pq3Var.e = false;
                    pq3Var.g = null;
                    pq3Var.a();
                    break;
                }
                break;
            default:
                pq3Var.i = false;
                break;
        }
    }
}
