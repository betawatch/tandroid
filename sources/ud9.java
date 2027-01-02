// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ud9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yd9 b;

    public /* synthetic */ ud9(yd9 yd9Var, byte b) {
        this.a = b;
        this.b = yd9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yd9 yd9Var = this.b;
        switch (b) {
            case 0:
                yd9Var.U0();
                break;
            default:
                yd9Var.g2.O(true);
                pm.i3(new ud9(yd9Var, (byte) 0), 150L);
                break;
        }
    }
}
