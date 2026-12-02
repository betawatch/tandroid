// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sk7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tk7 b;

    public /* synthetic */ sk7(tk7 tk7Var, byte b) {
        this.a = b;
        this.b = tk7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tk7 tk7Var = this.b;
        switch (b) {
            case 0:
                tk7Var.x();
                break;
            default:
                tk7Var.m(true);
                break;
        }
    }
}
