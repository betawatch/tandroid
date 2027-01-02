// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class a49 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ up0 b;
    public final /* synthetic */ p39 c;

    public /* synthetic */ a49(up0 up0Var, p39 p39Var, byte b) {
        this.a = b;
        this.b = up0Var;
        this.c = p39Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        p39 p39Var = this.c;
        up0 up0Var = this.b;
        switch (b) {
            case 0:
                pm.h3(new a49(up0Var, p39Var, (byte) 1));
                break;
            default:
                up0Var.removeView(p39Var);
                break;
        }
    }
}
