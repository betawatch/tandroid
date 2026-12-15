// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class q48 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ykb b;

    public /* synthetic */ q48(ykb ykbVar, byte b) {
        this.a = b;
        this.b = ykbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ykb ykbVar = this.b;
        switch (b) {
            case 0:
                g58 g58Var = ykbVar.P1;
                if (g58Var != null) {
                    g58Var.D0();
                    break;
                }
                break;
            default:
                ykbVar.f2.q1.setVisibility(8);
                break;
        }
    }
}
