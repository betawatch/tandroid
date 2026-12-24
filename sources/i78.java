// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i78 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k78 b;

    public /* synthetic */ i78(k78 k78Var, byte b) {
        this.a = b;
        this.b = k78Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        k78 k78Var = this.b;
        switch (b) {
            case 0:
                k78Var.j0();
                break;
            default:
                k78Var.i0();
                break;
        }
    }
}
