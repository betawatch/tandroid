// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class jo4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oo4 b;
    public final /* synthetic */ hp9 c;

    public /* synthetic */ jo4(oo4 oo4Var, hp9 hp9Var, byte b) {
        this.a = b;
        this.b = oo4Var;
        this.c = hp9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hp9 hp9Var = this.c;
        oo4 oo4Var = this.b;
        oo4Var.getClass();
        switch (b) {
            case 0:
                bm.g3(new jo4(oo4Var, hp9Var, (byte) 1), 320L);
                break;
            default:
                hp9Var.a(new bi3(oo4Var, (byte) 10));
                break;
        }
    }
}
