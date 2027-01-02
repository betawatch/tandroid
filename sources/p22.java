// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class p22 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r22 b;

    public /* synthetic */ p22(r22 r22Var, byte b) {
        this.a = b;
        this.b = r22Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        r22 r22Var = this.b;
        switch (b) {
            case 0:
                if (r22Var.f != null) {
                    r22Var.w = dja.l(new StringBuilder("+"), r22Var.f.phone, x98.g());
                    r22Var.s = r22Var.f;
                    pm.h3(new p22(r22Var, (byte) 1));
                    break;
                }
                break;
            default:
                r22Var.c.l(r22Var.w, false);
                break;
        }
    }
}
