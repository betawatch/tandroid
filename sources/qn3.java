// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class qn3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rn3 b;

    public /* synthetic */ qn3(rn3 rn3Var, byte b) {
        this.a = b;
        this.b = rn3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rn3 rn3Var = this.b;
        switch (b) {
            case 0:
                rn3Var.c = false;
                rn3Var.b.run();
                ArrayList arrayList = rn3Var.h;
                if (arrayList.isEmpty() || System.currentTimeMillis() - rn3Var.f > 3600000) {
                    arrayList.clear();
                    rn3Var.e = false;
                    rn3Var.g = null;
                    rn3Var.a();
                    break;
                }
                break;
            default:
                rn3Var.i = false;
                break;
        }
    }
}
