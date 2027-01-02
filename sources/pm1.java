// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class pm1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fu9 b;

    public /* synthetic */ pm1(fu9 fu9Var, byte b) {
        this.a = b;
        this.b = fu9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fu9 fu9Var = this.b;
        switch (b) {
            case 0:
                if (!fu9Var.Q) {
                    fu9Var.Q = true;
                    fu9Var.a(new pm1(fu9Var, (byte) 2), false);
                    fu9Var.s.invalidate();
                    break;
                }
                break;
            case 1:
                fu9Var.dismiss();
                break;
            case 2:
                fu9Var.getClass();
                pm.h3(new pm1(fu9Var, (byte) 4));
                break;
            case 3:
                pm.h3(new pm1(fu9Var, (byte) 5));
                break;
            case 4:
                fu9Var.c();
                break;
            default:
                fu9Var.b();
                break;
        }
    }
}
