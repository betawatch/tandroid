// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class gd9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kd9 b;

    public /* synthetic */ gd9(kd9 kd9Var, byte b) {
        this.a = b;
        this.b = kd9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kd9 kd9Var = this.b;
        switch (b) {
            case 0:
                if (!kd9Var.W && !kd9Var.V) {
                    kd9Var.a(1.0f);
                    break;
                }
                break;
            default:
                if (!kd9Var.W && !kd9Var.V) {
                    vn0.d(kd9Var.I, kd9Var.h);
                    kd9Var.J.d();
                    ved vedVar = kd9Var.r;
                    gd9 gd9Var = new gd9(kd9Var, (byte) 0);
                    oed oedVar = vedVar.H;
                    if (oedVar == null) {
                        gd9Var.run();
                        break;
                    } else if (oedVar.b == null) {
                        oedVar.d = gd9Var;
                        break;
                    } else {
                        gd9Var.run();
                        break;
                    }
                }
                break;
        }
    }
}
