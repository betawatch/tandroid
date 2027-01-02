// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class fd5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gd5 b;

    public /* synthetic */ fd5(gd5 gd5Var, byte b) {
        this.a = b;
        this.b = gd5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gd5 gd5Var = this.b;
        switch (b) {
            case 0:
                int width = gd5Var.getWidth();
                int height = gd5Var.getHeight();
                if (gd5Var.w && !gd5Var.y && width > 0 && height > 0 && !gd5Var.a.isEmpty() && gd5Var.I > 0.0f && gd5Var.b() && Math.abs(Math.log((width / height) / gd5Var.I)) > 0.06d) {
                    gd5Var.f(true);
                    break;
                }
                break;
            default:
                if (gd5Var.y) {
                    gd5Var.g();
                    gd5Var.post(new fd5(gd5Var, (byte) 0));
                    break;
                }
                break;
        }
    }
}
