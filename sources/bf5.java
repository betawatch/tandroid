// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class bf5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cf5 b;

    public /* synthetic */ bf5(cf5 cf5Var, byte b) {
        this.a = b;
        this.b = cf5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cf5 cf5Var = this.b;
        switch (b) {
            case 0:
                int width = cf5Var.getWidth();
                int height = cf5Var.getHeight();
                if (cf5Var.w && !cf5Var.y && width > 0 && height > 0 && !cf5Var.a.isEmpty() && cf5Var.I > 0.0f && cf5Var.b() && Math.abs(Math.log((width / height) / cf5Var.I)) > 0.06d) {
                    cf5Var.f(true);
                    break;
                }
                break;
            default:
                if (cf5Var.y) {
                    cf5Var.g();
                    cf5Var.post(new bf5(cf5Var, (byte) 0));
                    break;
                }
                break;
        }
    }
}
