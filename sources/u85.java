// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u85 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w85 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ u85(w85 w85Var, boolean z, byte b) {
        this.a = b;
        this.b = w85Var;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        w85 w85Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    w85Var.K.setVisibility(8);
                    break;
                }
                break;
            default:
                if (!z) {
                    w85Var.w.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
