// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pn3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qn3 b;

    public /* synthetic */ pn3(qn3 qn3Var, byte b) {
        this.a = b;
        this.b = qn3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qn3 qn3Var = this.b;
        switch (b) {
            case 0:
                qn3Var.c = false;
                qn3Var.b.run();
                ArrayList arrayList = qn3Var.h;
                if (arrayList.isEmpty() || System.currentTimeMillis() - qn3Var.f > 3600000) {
                    arrayList.clear();
                    qn3Var.e = false;
                    qn3Var.g = null;
                    qn3Var.a();
                    break;
                }
                break;
            default:
                qn3Var.i = false;
                break;
        }
    }
}
