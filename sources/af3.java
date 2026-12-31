// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class af3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gf3 b;
    public final /* synthetic */ InterruptedException c;

    public /* synthetic */ af3(gf3 gf3Var, InterruptedException interruptedException, byte b) {
        this.a = b;
        this.b = gf3Var;
        this.c = interruptedException;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        InterruptedException interruptedException = this.c;
        gf3 gf3Var = this.b;
        switch (b) {
            case 0:
                gf3Var.h.d(kmf.a(interruptedException, -9223372036854775807L));
                break;
            default:
                gf3Var.h.d(new kmf(interruptedException));
                break;
        }
    }
}
