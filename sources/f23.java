// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class f23 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l13 b;
    public final /* synthetic */ hw4 c;

    public /* synthetic */ f23(l13 l13Var, hw4 hw4Var, byte b) {
        this.a = b;
        this.b = l13Var;
        this.c = hw4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        l13 l13Var = this.b;
        switch (b) {
            case 0:
                l13Var.B(obj);
                break;
            case 1:
                if (obj == null) {
                    obj = new gw4("No provider data returned", (byte) 2);
                }
                l13Var.B(obj);
                break;
            default:
                l13Var.B(obj);
                break;
        }
    }
}
