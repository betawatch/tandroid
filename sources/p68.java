// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class p68 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v68 b;

    public /* synthetic */ p68(v68 v68Var, byte b) {
        this.a = b;
        this.b = v68Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        v68 v68Var = this.b;
        switch (b) {
            case 0:
                if (v68Var.K) {
                    v68Var.b.invalidate();
                    break;
                }
                break;
            case 1:
                v68Var.h();
                break;
            default:
                int i = v68.u0;
                v68Var.h();
                break;
        }
    }
}
