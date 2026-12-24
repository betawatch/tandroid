// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class eb2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v04 b;

    public /* synthetic */ eb2(v04 v04Var, byte b) {
        this.a = b;
        this.b = v04Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        v04 v04Var = this.b;
        switch (b) {
            case 0:
                u04 u04Var = v04Var.d;
                u04Var.requestFocus();
                cn.I3(u04Var);
                break;
            default:
                cn.x1(v04Var.d);
                break;
        }
    }
}
