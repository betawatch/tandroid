// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class c47 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i47 b;
    public final /* synthetic */ po8 c;

    public /* synthetic */ c47(i47 i47Var, po8 po8Var, byte b) {
        this.a = b;
        this.b = i47Var;
        this.c = po8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        po8 po8Var = this.c;
        i47 i47Var = this.b;
        switch (b) {
            case 0:
                i47Var.p.S(i47Var.f0(po8Var));
                i47Var.l.w(po8Var.q().a(17) ? po8Var.y0() : o0c.a);
                break;
            default:
                i47Var.p.S(i47Var.f0(po8Var));
                break;
        }
    }
}
