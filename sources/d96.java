// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d96 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i96 b;

    public /* synthetic */ d96(i96 i96Var, byte b) {
        this.a = b;
        this.b = i96Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        i96 i96Var = this.b;
        switch (b) {
            case 0:
                i96Var.b();
                break;
            default:
                i96Var.c();
                break;
        }
    }
}
