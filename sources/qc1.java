// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qc1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sc1 b;

    public /* synthetic */ qc1(sc1 sc1Var, byte b) {
        this.a = b;
        this.b = sc1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sc1 sc1Var = this.b;
        switch (b) {
            case 0:
                sc1Var.x = false;
                sc1Var.c();
                break;
            default:
                sc1Var.a.setVisibility(4);
                break;
        }
    }
}
