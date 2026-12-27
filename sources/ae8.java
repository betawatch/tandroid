// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ae8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ce8 b;
    public final /* synthetic */ rz c;

    public /* synthetic */ ae8(ce8 ce8Var, rz rzVar, byte b) {
        this.a = b;
        this.b = ce8Var;
        this.c = rzVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rz rzVar = this.c;
        ce8 ce8Var = this.b;
        switch (b) {
            case 0:
                ce8Var.p(rzVar, true);
                break;
            default:
                ce8Var.f.f(new ae8(ce8Var, rzVar, (byte) 0));
                break;
        }
    }
}
