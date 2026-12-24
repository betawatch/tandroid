// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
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
                v04 v04Var = ncVar.f2;
                v04Var.d.requestFocus();
                cn.I3(v04Var.d);
                break;
        }
    }
}
