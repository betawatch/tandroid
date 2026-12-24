// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ew7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kw7 b;

    public /* synthetic */ ew7(kw7 kw7Var, byte b) {
        this.a = b;
        this.b = kw7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kw7 kw7Var = this.b;
        switch (b) {
            case 0:
                kw7Var.dismiss();
                break;
            case 1:
                kw7Var.X0(true, false);
                break;
            default:
                kw7Var.X0(true, false);
                break;
        }
    }
}
