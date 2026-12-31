// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class q09 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u09 b;

    public /* synthetic */ q09(u09 u09Var, byte b) {
        this.a = b;
        this.b = u09Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        u09 u09Var = this.b;
        switch (b) {
            case 0:
                if (!u09Var.W && !u09Var.V) {
                    pm0.d(u09Var.I, u09Var.h);
                    u09Var.J.d();
                    i0g i0gVar = u09Var.r;
                    q09 q09Var = new q09(u09Var, (byte) 1);
                    c0g c0gVar = i0gVar.H;
                    if (c0gVar == null) {
                        q09Var.run();
                        break;
                    } else if (c0gVar.b == null) {
                        c0gVar.d = q09Var;
                        break;
                    } else {
                        q09Var.run();
                        break;
                    }
                }
                break;
            default:
                if (!u09Var.W && !u09Var.V) {
                    u09Var.a(1.0f);
                    break;
                }
                break;
        }
    }
}
