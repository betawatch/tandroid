// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k32 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a52 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ k32(a52 a52Var, boolean z, byte b) {
        this.a = b;
        this.b = a52Var;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        a52 a52Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    a52Var.F0.setVisibility(8);
                    break;
                }
                break;
            case 1:
                if (!z) {
                    a52Var.H0.setVisibility(8);
                    break;
                }
                break;
            default:
                if (!z) {
                    a52Var.getClass();
                    break;
                } else {
                    a52Var.E2.setVisibility(4);
                    break;
                }
        }
    }
}
