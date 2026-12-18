// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pi9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iq0 b;
    public final /* synthetic */ ei9 c;

    public /* synthetic */ pi9(iq0 iq0Var, ei9 ei9Var, byte b) {
        this.a = b;
        this.b = iq0Var;
        this.c = ei9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ei9 ei9Var = this.c;
        iq0 iq0Var = this.b;
        switch (b) {
            case 0:
                cm.f3(new pi9(iq0Var, ei9Var, (byte) 1));
                break;
            default:
                iq0Var.removeView(ei9Var);
                break;
        }
    }
}
