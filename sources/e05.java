// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e05 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g05 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ e05(g05 g05Var, boolean z, byte b) {
        this.a = b;
        this.b = g05Var;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        g05 g05Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    g05Var.H.setVisibility(8);
                    break;
                }
                break;
            default:
                if (!z) {
                    g05Var.w.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
