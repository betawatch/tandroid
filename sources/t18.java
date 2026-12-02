// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t18 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w18 b;

    public /* synthetic */ t18(w18 w18Var, byte b) {
        this.a = b;
        this.b = w18Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        w18 w18Var = this.b;
        switch (b) {
            case 0:
                w18Var.c = null;
                jc9 jc9Var = w18Var.a;
                if (jc9Var != null) {
                    jc9Var.f0();
                    break;
                }
                break;
            default:
                w18Var.b();
                break;
        }
    }
}
