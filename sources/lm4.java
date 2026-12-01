// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class lm4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qm4 b;
    public final /* synthetic */ km9 c;

    public /* synthetic */ lm4(qm4 qm4Var, km9 km9Var, byte b) {
        this.a = b;
        this.b = qm4Var;
        this.c = km9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        km9 km9Var = this.c;
        qm4 qm4Var = this.b;
        qm4Var.getClass();
        switch (b) {
            case 0:
                gl.e3(new lm4(qm4Var, km9Var, (byte) 1), 320L);
                break;
            default:
                km9Var.a(new dl3(qm4Var, (byte) 9));
                break;
        }
    }
}
