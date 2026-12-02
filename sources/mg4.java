// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mg4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lh4 b;

    public /* synthetic */ mg4(lh4 lh4Var, byte b) {
        this.a = b;
        this.b = lh4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        lh4 lh4Var = this.b;
        switch (b) {
            case 0:
                lh4Var.p0();
                break;
            default:
                lh4Var.o0();
                break;
        }
    }
}
