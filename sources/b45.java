// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b45 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w45 b;
    public final /* synthetic */ d8f c;

    public /* synthetic */ b45(w45 w45Var, d8f d8fVar, byte b) {
        this.a = b;
        this.b = w45Var;
        this.c = d8fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        d8f d8fVar = this.c;
        w45 w45Var = this.b;
        switch (b) {
            case 0:
                if (d8fVar != null) {
                    d8fVar.a(Boolean.FALSE);
                }
                w45Var.dismiss();
                break;
            case 1:
                if (d8fVar != null) {
                    d8fVar.a(Boolean.FALSE);
                }
                w45Var.dismiss();
                break;
            default:
                if (d8fVar != null) {
                    d8fVar.a(Boolean.FALSE);
                }
                w45Var.dismiss();
                break;
        }
    }
}
