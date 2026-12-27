// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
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
                p04 p04Var = ncVar.f2;
                p04Var.d.requestFocus();
                an.J3(p04Var.d);
                break;
        }
    }
}
