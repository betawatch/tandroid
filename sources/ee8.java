// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ee8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ he8 b;

    public /* synthetic */ ee8(he8 he8Var, byte b) {
        this.a = b;
        this.b = he8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        he8 he8Var = this.b;
        switch (b) {
            case 0:
                he8Var.c = null;
                dw8 dw8Var = he8Var.a;
                if (dw8Var != null) {
                    dw8Var.k2();
                    break;
                }
                break;
            default:
                he8Var.b();
                break;
        }
    }
}
