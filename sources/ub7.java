// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class ub7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ac7 b;
    public final /* synthetic */ px8 c;

    public /* synthetic */ ub7(ac7 ac7Var, px8 px8Var, byte b) {
        this.a = b;
        this.b = ac7Var;
        this.c = px8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        px8 px8Var = this.c;
        ac7 ac7Var = this.b;
        switch (b) {
            case 0:
                ac7Var.p.P(ac7Var.f0(px8Var));
                ac7Var.l.w(px8Var.q().a(17) ? px8Var.y0() : wcc.a);
                break;
            default:
                ac7Var.p.P(ac7Var.f0(px8Var));
                break;
        }
    }
}
