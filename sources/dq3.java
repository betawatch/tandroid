// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dq3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kq3 b;

    public /* synthetic */ dq3(kq3 kq3Var, byte b) {
        this.a = b;
        this.b = kq3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kq3 kq3Var = this.b;
        switch (b) {
            case 0:
                for (yp3 yp3Var : kq3Var.V.i0) {
                    ((xh6) yp3Var.a.getLayoutManager()).u = false;
                }
                break;
            default:
                kq3Var.K();
                break;
        }
    }
}
