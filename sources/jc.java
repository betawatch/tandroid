// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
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
                t04 t04Var = ncVar.f2;
                t04Var.d.requestFocus();
                cn.I3(t04Var.d);
                break;
        }
    }
}
