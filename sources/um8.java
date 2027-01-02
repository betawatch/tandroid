// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class um8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xm8 b;

    public /* synthetic */ um8(xm8 xm8Var, byte b) {
        this.a = b;
        this.b = xm8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xm8 xm8Var = this.b;
        switch (b) {
            case 0:
                xm8Var.invalidate();
                break;
            default:
                p39 p39Var = xm8Var.L;
                p39Var.getAnimatedDrawable().J(0, true, false);
                p39Var.d();
                break;
        }
    }
}
