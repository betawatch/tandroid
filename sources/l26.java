// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class l26 implements pv2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zi8 b;

    public /* synthetic */ l26(zi8 zi8Var, byte b) {
        this.a = b;
        this.b = zi8Var;
    }

    @Override // pv2
    public final void accept(Object obj) {
        byte b = this.a;
        zi8 zi8Var = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                zi8Var.g0(num);
                break;
            default:
                zi8Var.f0(num);
                break;
        }
    }
}
