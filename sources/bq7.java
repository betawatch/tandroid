// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bq7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xq7 b;
    public final /* synthetic */ int c;

    public /* synthetic */ bq7(xq7 xq7Var, int i, byte b) {
        this.a = b;
        this.b = xq7Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        tq7 tq7Var;
        byte b = this.a;
        int i = this.c;
        xq7 xq7Var = this.b;
        switch (b) {
            case 0:
                if (!xq7Var.h && (tq7Var = xq7Var.b[i].g) != null) {
                    tq7Var.post(new bq7(xq7Var, i, (byte) 2));
                    break;
                }
                break;
            case 1:
                xq7Var.b1(i);
                xq7Var.Z0(i);
                break;
            case 2:
                xq7Var.Z0(i);
                break;
            default:
                xq7Var.b1(i);
                xq7Var.Z0(i);
                xq7Var.x1();
                xq7Var.u1(i, false);
                break;
        }
    }
}
