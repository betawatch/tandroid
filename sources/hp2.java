// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hp2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ np2 b;
    public final /* synthetic */ long c;

    public /* synthetic */ hp2(np2 np2Var, long j, byte b) {
        this.a = b;
        this.b = np2Var;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        np2 np2Var = this.b;
        switch (b) {
            case 0:
                np2Var.a0(j);
                break;
            default:
                np2Var.presentFragment(bw1.ga(j));
                break;
        }
    }
}
