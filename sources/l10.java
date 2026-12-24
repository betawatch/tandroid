// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l10 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v10 b;

    public /* synthetic */ l10(v10 v10Var, byte b) {
        this.a = b;
        this.b = v10Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        v10 v10Var = this.b;
        switch (b) {
            case 0:
                v10Var.onBackPressed();
                break;
            default:
                v10Var.W0();
                break;
        }
    }
}
