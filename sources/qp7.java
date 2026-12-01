// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qp7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gq7 b;
    public final /* synthetic */ hq7 c;

    public /* synthetic */ qp7(gq7 gq7Var, hq7 hq7Var, byte b) {
        this.a = b;
        this.b = gq7Var;
        this.c = hq7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hq7 hq7Var = this.c;
        gq7 gq7Var = this.b;
        switch (b) {
            case 0:
                gq7Var.l0(hq7Var.g);
                break;
            case 1:
                gq7Var.l0(hq7Var.h);
                break;
            case 2:
                gq7Var.l0(hq7Var.d);
                break;
            default:
                gq7Var.getClass();
                if (!hq7Var.j) {
                    hq7Var.j = true;
                    for (int i = 0; i < 2; i++) {
                        cq7 cq7Var = gq7Var.b[i].f;
                        if (cq7Var != null) {
                            cq7Var.g3.O(true);
                        }
                    }
                    break;
                }
                break;
        }
    }
}
