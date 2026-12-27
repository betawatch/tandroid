// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class jc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nc b;

    public /* synthetic */ jc(nc ncVar, byte b) {
        this.a = b;
        this.b = ncVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nc ncVar = this.b;
        switch (b) {
            case 0:
                ncVar.V0();
                break;
            default:
                q04 q04Var = ncVar.f2;
                q04Var.d.requestFocus();
                an.J3(q04Var.d);
                break;
        }
    }
}
