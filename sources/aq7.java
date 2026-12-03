// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class aq7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wq7 b;
    public final /* synthetic */ int c;

    public /* synthetic */ aq7(wq7 wq7Var, int i, byte b) {
        this.a = b;
        this.b = wq7Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        sq7 sq7Var;
        byte b = this.a;
        int i = this.c;
        wq7 wq7Var = this.b;
        switch (b) {
            case 0:
                if (!wq7Var.h && (sq7Var = wq7Var.b[i].g) != null) {
                    sq7Var.post(new aq7(wq7Var, i, (byte) 2));
                    break;
                }
                break;
            case 1:
                wq7Var.b1(i);
                wq7Var.Z0(i);
                break;
            case 2:
                wq7Var.Z0(i);
                break;
            default:
                wq7Var.b1(i);
                wq7Var.Z0(i);
                wq7Var.x1();
                wq7Var.u1(i, false);
                break;
        }
    }
}
