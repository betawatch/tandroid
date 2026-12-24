// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ku8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ou8 b;

    public /* synthetic */ ku8(ou8 ou8Var, byte b) {
        this.a = b;
        this.b = ou8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ou8 ou8Var = this.b;
        switch (b) {
            case 0:
                ou8Var.d();
                break;
            default:
                ou8Var.f();
                break;
        }
    }
}
