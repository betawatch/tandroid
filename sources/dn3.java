// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dn3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ en3 b;

    public /* synthetic */ dn3(en3 en3Var, byte b) {
        this.a = b;
        this.b = en3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        en3 en3Var = this.b;
        switch (b) {
            case 0:
                en3Var.c = false;
                en3Var.b.run();
                ArrayList arrayList = en3Var.h;
                if (arrayList.isEmpty() || System.currentTimeMillis() - en3Var.f > 3600000) {
                    arrayList.clear();
                    en3Var.e = false;
                    en3Var.g = null;
                    en3Var.a();
                    break;
                }
                break;
            default:
                en3Var.i = false;
                break;
        }
    }
}
