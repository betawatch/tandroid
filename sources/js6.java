// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class js6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ks6 b;

    public /* synthetic */ js6(ks6 ks6Var, byte b) {
        this.a = b;
        this.b = ks6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ks6 ks6Var = this.b;
        switch (b) {
            case 0:
                ks6Var.d();
                ol.d3(new js6(ks6Var, (byte) 1));
                break;
            default:
                ks6Var.X = false;
                ks6Var.Y = false;
                ks6Var.Z = null;
                ArrayList arrayList = ks6Var.a0;
                ks6Var.a0 = null;
                if (arrayList != null) {
                    for (int i = 0; i < arrayList.size(); i++) {
                        ((Runnable) arrayList.get(i)).run();
                    }
                    break;
                }
                break;
        }
    }
}
