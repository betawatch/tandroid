// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
