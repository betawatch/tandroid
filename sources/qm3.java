// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class qm3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rm3 b;

    public /* synthetic */ qm3(rm3 rm3Var, byte b) {
        this.a = b;
        this.b = rm3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rm3 rm3Var = this.b;
        switch (b) {
            case 0:
                rm3Var.c = false;
                rm3Var.b.run();
                ArrayList arrayList = rm3Var.h;
                if (arrayList.isEmpty() || System.currentTimeMillis() - rm3Var.f > 3600000) {
                    arrayList.clear();
                    rm3Var.e = false;
                    rm3Var.g = null;
                    rm3Var.a();
                    break;
                }
                break;
            default:
                rm3Var.i = false;
                break;
        }
    }
}
