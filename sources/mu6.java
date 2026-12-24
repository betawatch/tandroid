// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mu6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lq3 b;

    public /* synthetic */ mu6(lq3 lq3Var, byte b) {
        this.a = b;
        this.b = lq3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        lq3 lq3Var = this.b;
        switch (b) {
            case 0:
                cn.g3(new mu6(lq3Var, (byte) 1));
                break;
            default:
                lq3Var.a("CANCELLED");
                break;
        }
    }
}
