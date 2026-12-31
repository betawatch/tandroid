// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class jb8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sb8 b;

    public /* synthetic */ jb8(sb8 sb8Var, byte b) {
        this.a = b;
        this.b = sb8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sb8 sb8Var = this.b;
        switch (b) {
            case 0:
                xb8 xb8Var = sb8Var.x;
                tb8 tb8Var = xb8Var.u1;
                if (tb8Var != null) {
                    efb efbVar = ((web) tb8Var).d;
                    efbVar.c1 = false;
                    efbVar.U();
                }
                xb8Var.W0(false);
                xb8Var.L2 = true;
                xb8Var.o0.E(true);
                break;
            case 1:
                xb8 xb8Var2 = sb8Var.x;
                xb8Var2.x3 = true;
                xb8Var2.setActive(false);
                break;
            case 2:
                xb8 xb8Var3 = sb8Var.x;
                xb8Var3.x3 = true;
                xb8Var3.setActive(false);
                break;
            default:
                ((web) sb8Var.x.u1).g(false);
                break;
        }
    }
}
