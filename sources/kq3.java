// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kq3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rq3 b;

    public /* synthetic */ kq3(rq3 rq3Var, byte b) {
        this.a = b;
        this.b = rq3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rq3 rq3Var = this.b;
        switch (b) {
            case 0:
                for (fq3 fq3Var : rq3Var.V.i0) {
                    ((di6) fq3Var.a.getLayoutManager()).u = false;
                }
                break;
            default:
                rq3Var.K();
                break;
        }
    }
}
