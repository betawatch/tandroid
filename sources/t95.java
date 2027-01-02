// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class t95 implements qjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vb5 b;

    public /* synthetic */ t95(vb5 vb5Var, byte b) {
        this.a = b;
        this.b = vb5Var;
    }

    @Override // qjf
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        vb5 vb5Var = this.b;
        k8d k8dVar = (k8d) obj;
        switch (b) {
            case 0:
                if (k8dVar != null) {
                    rd7.w1(vb5Var.m1.a).d4(k8dVar, false);
                } else {
                    vb5Var.getClass();
                }
                pm.h3(new m95(vb5Var, (byte) 10));
                break;
            default:
                if (k8dVar != null) {
                    rd7.w1(vb5Var.m1.a).d4(k8dVar, false);
                    break;
                }
                break;
        }
    }
}
