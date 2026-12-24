// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class uj3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ak3 b;
    public final /* synthetic */ InterruptedException c;

    public /* synthetic */ uj3(ak3 ak3Var, InterruptedException interruptedException, byte b) {
        this.a = b;
        this.b = ak3Var;
        this.c = interruptedException;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        InterruptedException interruptedException = this.c;
        ak3 ak3Var = this.b;
        switch (b) {
            case 0:
                ak3Var.h.c(v0d.a(interruptedException, -9223372036854775807L));
                break;
            default:
                ak3Var.h.c(new v0d(interruptedException));
                break;
        }
    }
}
