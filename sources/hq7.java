// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hq7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wq7 b;
    public final /* synthetic */ xq7 c;

    public /* synthetic */ hq7(wq7 wq7Var, xq7 xq7Var, byte b) {
        this.a = b;
        this.b = wq7Var;
        this.c = xq7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xq7 xq7Var = this.c;
        wq7 wq7Var = this.b;
        switch (b) {
            case 0:
                wq7Var.o0(xq7Var.g);
                break;
            case 1:
                wq7Var.o0(xq7Var.h);
                break;
            case 2:
                wq7Var.o0(xq7Var.d);
                break;
            default:
                wq7Var.getClass();
                if (!xq7Var.j) {
                    xq7Var.j = true;
                    for (int i = 0; i < 2; i++) {
                        sq7 sq7Var = wq7Var.b[i].g;
                        if (sq7Var != null) {
                            sq7Var.g3.O(true);
                        }
                    }
                    break;
                }
                break;
        }
    }
}
