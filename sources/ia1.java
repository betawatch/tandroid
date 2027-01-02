// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ia1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ka1 b;

    public /* synthetic */ ia1(ka1 ka1Var, byte b) {
        this.a = b;
        this.b = ka1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ka1 ka1Var = this.b;
        switch (b) {
            case 0:
                ka1Var.x = false;
                ka1Var.c();
                break;
            default:
                ka1Var.a.setVisibility(4);
                break;
        }
    }
}
