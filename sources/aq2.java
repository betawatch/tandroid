// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class aq2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gq2 b;
    public final /* synthetic */ long c;

    public /* synthetic */ aq2(gq2 gq2Var, long j, byte b) {
        this.a = b;
        this.b = gq2Var;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        gq2 gq2Var = this.b;
        switch (b) {
            case 0:
                gq2Var.a0(j);
                break;
            default:
                gq2Var.presentFragment(zv1.fa(j));
                break;
        }
    }
}
