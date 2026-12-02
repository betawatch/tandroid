// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f72 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b82 b;
    public final /* synthetic */ int c;

    public /* synthetic */ f72(b82 b82Var, int i, byte b) {
        this.a = b;
        this.b = b82Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        b82 b82Var = this.b;
        switch (b) {
            case 0:
                b82Var.v0(i, null);
                break;
            case 1:
                b82Var.r0(i);
                break;
            default:
                b82Var.v0(i, null);
                break;
        }
    }
}
