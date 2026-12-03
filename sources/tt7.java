// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final /* synthetic */ class tt7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fu7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ tt7(fu7 fu7Var, long j, long j2, byte b) {
        this.a = b;
        this.b = fu7Var;
        this.c = j;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        long j2 = this.c;
        fu7 fu7Var = this.b;
        switch (b) {
            case 0:
                fu7Var.G = j2;
                fu7Var.H = j;
                break;
            default:
                fu7Var.i(j2, j);
                break;
        }
    }
}
