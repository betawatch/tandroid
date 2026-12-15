// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cm9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gm9 b;

    public /* synthetic */ cm9(gm9 gm9Var, byte b) {
        this.a = b;
        this.b = gm9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gm9 gm9Var = this.b;
        switch (b) {
            case 0:
                gm9Var.T0();
                break;
            default:
                gm9Var.d2.O(true);
                bm.g3(new cm9(gm9Var, (byte) 0), 150L);
                break;
        }
    }
}
