// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class ct7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ot7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ ct7(ot7 ot7Var, long j, long j2, byte b) {
        this.a = b;
        this.b = ot7Var;
        this.c = j;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        long j2 = this.c;
        ot7 ot7Var = this.b;
        switch (b) {
            case 0:
                ot7Var.G = j2;
                ot7Var.H = j;
                break;
            default:
                ot7Var.i(j2, j);
                break;
        }
    }
}
