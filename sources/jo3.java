// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class jo3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ so3 b;

    public /* synthetic */ jo3(so3 so3Var, byte b) {
        this.a = b;
        this.b = so3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        so3 so3Var = this.b;
        switch (b) {
            case 0:
                so3Var.h = true;
                so3Var.d(null);
                break;
            case 1:
                so3Var.d(null);
                break;
            case 2:
                so3Var.d(null);
                break;
            default:
                so3Var.f(2, "I recorded it this morning on my way to the office.");
                break;
        }
    }
}
