// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u18 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w18 b;
    public final /* synthetic */ px c;

    public /* synthetic */ u18(w18 w18Var, px pxVar, byte b) {
        this.a = b;
        this.b = w18Var;
        this.c = pxVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        px pxVar = this.c;
        w18 w18Var = this.b;
        switch (b) {
            case 0:
                w18Var.p(pxVar, true);
                break;
            default:
                w18Var.f.f(new u18(w18Var, pxVar, (byte) 0));
                break;
        }
    }
}
