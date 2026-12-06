// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class hf5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ if5 b;

    public /* synthetic */ hf5(if5 if5Var, byte b) {
        this.a = b;
        this.b = if5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        if5 if5Var = this.b;
        switch (b) {
            case 0:
                int width = if5Var.getWidth();
                int height = if5Var.getHeight();
                if (if5Var.w && !if5Var.y && width > 0 && height > 0 && !if5Var.a.isEmpty() && if5Var.F > 0.0f && if5Var.b() && Math.abs(Math.log((width / height) / if5Var.F)) > 0.06d) {
                    if5Var.f(true);
                    break;
                }
                break;
            default:
                if (if5Var.y) {
                    if5Var.g();
                    if5Var.post(new hf5(if5Var, (byte) 0));
                    break;
                }
                break;
        }
    }
}
