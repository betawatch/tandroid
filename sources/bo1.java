// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bo1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fo1 b;

    public /* synthetic */ bo1(fo1 fo1Var, byte b) {
        this.a = b;
        this.b = fo1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fo1 fo1Var = this.b;
        switch (b) {
            case 0:
                co1 co1Var = fo1Var.o0;
                if (co1Var != null) {
                    co1Var.B0(fo1Var);
                    break;
                }
                break;
            default:
                fo1Var.requestLayout();
                break;
        }
    }
}
