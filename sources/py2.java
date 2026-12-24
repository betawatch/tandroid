// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class py2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bz2 b;

    public /* synthetic */ py2(bz2 bz2Var, byte b) {
        this.a = b;
        this.b = bz2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bz2 bz2Var = this.b;
        switch (b) {
            case 0:
                bz2Var.l0();
                break;
            case 1:
                if (bz2Var.N) {
                    bz2Var.d.d.requestFocus();
                    cn.I3(bz2Var.d.d);
                    break;
                }
                break;
            default:
                bz2Var.presentFragment(yx1.na(bz2Var.L), true);
                break;
        }
    }
}
