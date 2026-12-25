// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class jj9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hr0 b;
    public final /* synthetic */ yi9 c;

    public /* synthetic */ jj9(hr0 hr0Var, yi9 yi9Var, byte b) {
        this.a = b;
        this.b = hr0Var;
        this.c = yi9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yi9 yi9Var = this.c;
        hr0 hr0Var = this.b;
        switch (b) {
            case 0:
                cn.g3(new jj9(hr0Var, yi9Var, (byte) 1));
                break;
            default:
                hr0Var.removeView(yi9Var);
                break;
        }
    }
}
