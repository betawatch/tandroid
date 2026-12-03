// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class uy9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wy9 b;

    public /* synthetic */ uy9(wy9 wy9Var, byte b) {
        this.a = b;
        this.b = wy9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wy9 wy9Var = this.b;
        switch (b) {
            case 0:
                wy9Var.o = false;
                wy9Var.l = false;
                break;
            case 1:
                wy9Var.o = false;
                break;
            case 2:
                wy9Var.k();
                break;
            case 3:
                wy9Var.g(false);
                break;
            default:
                if (!wy9Var.o) {
                    wy9Var.o = true;
                    ArrayList arrayList = new ArrayList(wy9Var.j);
                    oj7 a0 = oj7.a0(wy9Var.a);
                    a0.a.c(new hs9((Object) wy9Var, (Object) a0, (Object) arrayList, (byte) 7));
                    break;
                }
                break;
        }
    }
}
