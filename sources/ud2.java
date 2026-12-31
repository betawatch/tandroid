// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ud2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ce2 b;
    public final /* synthetic */ long c;

    public /* synthetic */ ud2(ce2 ce2Var, long j, byte b) {
        this.a = b;
        this.b = ce2Var;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        ce2 ce2Var = this.b;
        switch (b) {
            case 0:
                ce2Var.n = j;
                ce2Var.r = true;
                ce2Var.k0();
                break;
            default:
                ce2Var.p0(j);
                break;
        }
    }
}
