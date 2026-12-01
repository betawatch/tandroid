// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tj6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bk6 b;
    public final /* synthetic */ int c;

    public /* synthetic */ tj6(bk6 bk6Var, int i, byte b) {
        this.a = b;
        this.b = bk6Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        bk6 bk6Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new tj6(bk6Var, i, (byte) 1));
                break;
            case 1:
                bk6Var.z(i);
                break;
            default:
                bk6Var.f.f[i].D(1.0f);
                break;
        }
    }
}
