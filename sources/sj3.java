// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class sj3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yj3 b;
    public final /* synthetic */ InterruptedException c;

    public /* synthetic */ sj3(yj3 yj3Var, InterruptedException interruptedException, byte b) {
        this.a = b;
        this.b = yj3Var;
        this.c = interruptedException;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        InterruptedException interruptedException = this.c;
        yj3 yj3Var = this.b;
        switch (b) {
            case 0:
                yj3Var.h.c(jzc.a(interruptedException, -9223372036854775807L));
                break;
            default:
                yj3Var.h.c(new jzc(interruptedException));
                break;
        }
    }
}
