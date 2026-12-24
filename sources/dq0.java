// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dq0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sq0 b;

    public /* synthetic */ dq0(sq0 sq0Var, byte b) {
        this.a = b;
        this.b = sq0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sq0 sq0Var = this.b;
        switch (b) {
            case 0:
                sq0Var.a(null);
                break;
            default:
                cn.g3(new dq0(sq0Var, (byte) 0));
                break;
        }
    }
}
