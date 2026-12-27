// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class lj3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rj3 b;
    public final /* synthetic */ InterruptedException c;

    public /* synthetic */ lj3(rj3 rj3Var, InterruptedException interruptedException, byte b) {
        this.a = b;
        this.b = rj3Var;
        this.c = interruptedException;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        InterruptedException interruptedException = this.c;
        rj3 rj3Var = this.b;
        switch (b) {
            case 0:
                rj3Var.h.c(ake.a(interruptedException, -9223372036854775807L));
                break;
            default:
                rj3Var.h.c(new ake(interruptedException));
                break;
        }
    }
}
