// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qg implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vs7 b;

    public /* synthetic */ qg(vs7 vs7Var, byte b) {
        this.a = b;
        this.b = vs7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vs7 vs7Var = this.b;
        switch (b) {
            case 0:
                vs7Var.p(false);
                break;
            case 1:
                vs7Var.p(false);
                break;
            default:
                vs7Var.p(true);
                break;
        }
    }
}
