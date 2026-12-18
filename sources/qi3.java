// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class qi3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wi3 b;
    public final /* synthetic */ InterruptedException c;

    public /* synthetic */ qi3(wi3 wi3Var, InterruptedException interruptedException, byte b) {
        this.a = b;
        this.b = wi3Var;
        this.c = interruptedException;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        InterruptedException interruptedException = this.c;
        wi3 wi3Var = this.b;
        switch (b) {
            case 0:
                wi3Var.h.c(kyc.a(interruptedException, -9223372036854775807L));
                break;
            default:
                wi3Var.h.c(new kyc(interruptedException));
                break;
        }
    }
}
