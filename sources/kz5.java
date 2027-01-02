// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class kz5 implements dt2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ue8 b;

    public /* synthetic */ kz5(ue8 ue8Var, byte b) {
        this.a = b;
        this.b = ue8Var;
    }

    @Override // dt2
    public final void accept(Object obj) {
        byte b = this.a;
        ue8 ue8Var = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                ue8Var.g0(num);
                break;
            default:
                ue8Var.f0(num);
                break;
        }
    }
}
