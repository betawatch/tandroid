// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mi8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oi8 b;

    public /* synthetic */ mi8(oi8 oi8Var, byte b) {
        this.a = b;
        this.b = oi8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        oi8 oi8Var = this.b;
        switch (b) {
            case 0:
                oi8Var.d.a(false);
                break;
            default:
                Runnable runnable = oi8Var.I;
                oi8Var.I = null;
                if (runnable != null) {
                    runnable.run();
                }
                Runnable runnable2 = oi8Var.J;
                if (runnable2 != null) {
                    runnable2.run();
                    break;
                }
                break;
        }
    }
}
