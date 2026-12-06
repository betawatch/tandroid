// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class o29 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s29 b;

    public /* synthetic */ o29(s29 s29Var, byte b) {
        this.a = b;
        this.b = s29Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        s29 s29Var = this.b;
        switch (b) {
            case 0:
                if (!s29Var.T && !s29Var.S) {
                    s29Var.a(1.0f);
                    break;
                }
                break;
            default:
                if (!s29Var.T && !s29Var.S) {
                    yl0.d(s29Var.F, s29Var.h);
                    s29Var.G.d();
                    jzc jzcVar = s29Var.r;
                    o29 o29Var = new o29(s29Var, (byte) 0);
                    dzc dzcVar = jzcVar.E;
                    if (dzcVar == null) {
                        o29Var.run();
                        break;
                    } else if (dzcVar.b == null) {
                        dzcVar.d = o29Var;
                        break;
                    } else {
                        o29Var.run();
                        break;
                    }
                }
                break;
        }
    }
}
