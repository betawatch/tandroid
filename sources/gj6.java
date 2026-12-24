// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gj6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kj6 b;

    public /* synthetic */ gj6(kj6 kj6Var, byte b) {
        this.a = b;
        this.b = kj6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kj6 kj6Var = this.b;
        switch (b) {
            case 0:
                kj6Var.b();
                break;
            case 1:
                kj6Var.v(new ied(), false);
                break;
            default:
                kj6Var.c();
                break;
        }
    }
}
