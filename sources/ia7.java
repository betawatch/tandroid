// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class ia7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ na7 b;
    public final /* synthetic */ cw8 c;

    public /* synthetic */ ia7(na7 na7Var, cw8 cw8Var, byte b) {
        this.a = b;
        this.b = na7Var;
        this.c = cw8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cw8 cw8Var = this.c;
        na7 na7Var = this.b;
        switch (b) {
            case 0:
                na7Var.p.V(na7Var.f0(cw8Var));
                na7Var.l.w(cw8Var.q().a(17) ? cw8Var.y0() : uac.a);
                break;
            default:
                na7Var.p.V(na7Var.f0(cw8Var));
                break;
        }
    }
}
