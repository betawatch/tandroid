// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ga4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ la4 b;

    public /* synthetic */ ga4(la4 la4Var, byte b) {
        this.a = b;
        this.b = la4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        la4 la4Var = this.b;
        switch (b) {
            case 0:
                la4Var.a0 = false;
                la4Var.W = true;
                la4Var.h();
                break;
            default:
                la4Var.post(new ga4(la4Var, b2));
                break;
        }
    }
}
