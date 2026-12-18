// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n52 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p52 b;

    public /* synthetic */ n52(p52 p52Var, byte b) {
        this.a = b;
        this.b = p52Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        p52 p52Var = this.b;
        switch (b) {
            case 0:
                if (p52Var.f != null) {
                    p52Var.w = cyb.i(new StringBuilder("+"), p52Var.f.phone, om8.g());
                    p52Var.s = p52Var.f;
                    cm.f3(new n52(p52Var, (byte) 1));
                    break;
                }
                break;
            default:
                p52Var.c.l(p52Var.w, false);
                break;
        }
    }
}
