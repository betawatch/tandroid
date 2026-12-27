// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class kj3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qj3 b;
    public final /* synthetic */ InterruptedException c;

    public /* synthetic */ kj3(qj3 qj3Var, InterruptedException interruptedException, byte b) {
        this.a = b;
        this.b = qj3Var;
        this.c = interruptedException;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        InterruptedException interruptedException = this.c;
        qj3 qj3Var = this.b;
        switch (b) {
            case 0:
                qj3Var.h.c(lie.a(interruptedException, -9223372036854775807L));
                break;
            default:
                qj3Var.h.c(new lie(interruptedException));
                break;
        }
    }
}
