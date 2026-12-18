// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hr2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nr2 b;
    public final /* synthetic */ long c;

    public /* synthetic */ hr2(nr2 nr2Var, long j, byte b) {
        this.a = b;
        this.b = nr2Var;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        nr2 nr2Var = this.b;
        switch (b) {
            case 0:
                nr2Var.h0(j);
                break;
            default:
                nr2Var.presentFragment(zw1.ka(j));
                break;
        }
    }
}
