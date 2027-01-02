// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class hx8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lx8 b;

    public /* synthetic */ hx8(lx8 lx8Var, byte b) {
        this.a = b;
        this.b = lx8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        lx8 lx8Var = this.b;
        switch (b) {
            case 0:
                if (!lx8Var.W && !lx8Var.V) {
                    mm0.d(lx8Var.I, lx8Var.h);
                    lx8Var.J.d();
                    e0g e0gVar = lx8Var.r;
                    hx8 hx8Var = new hx8(lx8Var, (byte) 1);
                    yzf yzfVar = e0gVar.H;
                    if (yzfVar == null) {
                        hx8Var.run();
                        break;
                    } else if (yzfVar.b == null) {
                        yzfVar.d = hx8Var;
                        break;
                    } else {
                        hx8Var.run();
                        break;
                    }
                }
                break;
            default:
                if (!lx8Var.W && !lx8Var.V) {
                    lx8Var.a(1.0f);
                    break;
                }
                break;
        }
    }
}
