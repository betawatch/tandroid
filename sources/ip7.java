// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ip7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gq7 b;
    public final /* synthetic */ int c;

    public /* synthetic */ ip7(gq7 gq7Var, int i, byte b) {
        this.a = b;
        this.b = gq7Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        cq7 cq7Var;
        byte b = this.a;
        int i = this.c;
        gq7 gq7Var = this.b;
        switch (b) {
            case 0:
                if (!gq7Var.h && (cq7Var = gq7Var.b[i].f) != null) {
                    cq7Var.post(new ip7(gq7Var, i, (byte) 2));
                    break;
                }
                break;
            case 1:
                gq7Var.Q0(i);
                gq7Var.O0(i);
                break;
            default:
                gq7Var.O0(i);
                break;
        }
    }
}
