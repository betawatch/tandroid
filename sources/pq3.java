// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pq3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qq3 b;

    public /* synthetic */ pq3(qq3 qq3Var, byte b) {
        this.a = b;
        this.b = qq3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qq3 qq3Var = this.b;
        switch (b) {
            case 0:
                qq3Var.c = false;
                qq3Var.b.run();
                ArrayList arrayList = qq3Var.h;
                if (arrayList.isEmpty() || System.currentTimeMillis() - qq3Var.f > 3600000) {
                    arrayList.clear();
                    qq3Var.e = false;
                    qq3Var.g = null;
                    qq3Var.a();
                    break;
                }
                break;
            default:
                qq3Var.i = false;
                break;
        }
    }
}
