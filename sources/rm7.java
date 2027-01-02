// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class rm7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xm7 b;

    public /* synthetic */ rm7(xm7 xm7Var, byte b) {
        this.a = b;
        this.b = xm7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xm7 xm7Var = this.b;
        switch (b) {
            case 0:
                pm.x1(xm7Var.k1);
                break;
            default:
                pm.J3(xm7Var.l1.getEditText());
                break;
        }
    }
}
