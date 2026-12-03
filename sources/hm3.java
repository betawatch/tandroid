// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hm3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ im3 b;

    public /* synthetic */ hm3(im3 im3Var, byte b) {
        this.a = b;
        this.b = im3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        im3 im3Var = this.b;
        switch (b) {
            case 0:
                im3Var.c = false;
                im3Var.b.run();
                ArrayList arrayList = im3Var.h;
                if (arrayList.isEmpty() || System.currentTimeMillis() - im3Var.f > 3600000) {
                    arrayList.clear();
                    im3Var.e = false;
                    im3Var.g = null;
                    im3Var.a();
                    break;
                }
                break;
            default:
                im3Var.i = false;
                break;
        }
    }
}
