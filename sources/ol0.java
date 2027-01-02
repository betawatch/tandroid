// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class ol0 implements omf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ql0 b;

    public /* synthetic */ ol0(ql0 ql0Var, byte b) {
        this.a = b;
        this.b = ql0Var;
    }

    @Override // omf
    public final void run() {
        byte b = this.a;
        ql0 ql0Var = this.b;
        switch (b) {
            case 0:
                if (!ql0Var.d.isEmpty()) {
                    ql0Var.s = true;
                    break;
                } else {
                    sc3 sc3Var = ql0Var.h;
                    sc3Var.getClass();
                    sc3Var.b();
                    t83.c();
                    break;
                }
            case 1:
                ql0Var.r++;
                ql0Var.v();
                break;
            default:
                x05 x05Var = ql0Var.n;
                if (x05Var != null) {
                    x05Var.a();
                }
                ql0Var.d.clear();
                break;
        }
    }
}
