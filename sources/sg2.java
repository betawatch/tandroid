// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sg2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ah2 b;
    public final /* synthetic */ long c;

    public /* synthetic */ sg2(ah2 ah2Var, long j, byte b) {
        this.a = b;
        this.b = ah2Var;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        ah2 ah2Var = this.b;
        switch (b) {
            case 0:
                ah2Var.n = j;
                ah2Var.r = true;
                ah2Var.k0();
                break;
            default:
                ah2Var.p0(j);
                break;
        }
    }
}
