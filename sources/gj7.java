// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class gj7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mj7 b;

    public /* synthetic */ gj7(mj7 mj7Var, byte b) {
        this.a = b;
        this.b = mj7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mj7 mj7Var = this.b;
        switch (b) {
            case 0:
                mj7Var.dismiss();
                break;
            case 1:
                mj7Var.X0(true, false);
                break;
            default:
                mj7Var.X0(true, false);
                break;
        }
    }
}
