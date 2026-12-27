// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class cs2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ is2 b;
    public final /* synthetic */ long c;

    public /* synthetic */ cs2(is2 is2Var, long j, byte b) {
        this.a = b;
        this.b = is2Var;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        is2 is2Var = this.b;
        switch (b) {
            case 0:
                is2Var.i0(j);
                break;
            default:
                is2Var.presentFragment(rx1.ra(j));
                break;
        }
    }
}
