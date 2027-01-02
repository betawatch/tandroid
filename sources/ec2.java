// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ec2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jc2 b;

    public /* synthetic */ ec2(jc2 jc2Var, byte b) {
        this.a = b;
        this.b = jc2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jc2 jc2Var = this.b;
        switch (b) {
            case 0:
                jq7.f(jc2Var.C.a).k(jq7.x2, Long.valueOf(jc2Var.c), Long.valueOf(jc2Var.b.id), Boolean.FALSE);
                break;
            case 1:
                jc2Var.E = false;
                jc2Var.d();
                jq7.f(jc2Var.C.a).k(jq7.D2, new Object[0]);
                break;
            case 2:
            default:
                jc2Var.e();
                break;
        }
    }
}
