// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class iw0 implements mkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fw3 b;

    public /* synthetic */ iw0(fw3 fw3Var, byte b) {
        this.a = b;
        this.b = fw3Var;
    }

    @Override // mkc
    public final void a(Object obj) {
        byte b = this.a;
        fw3 fw3Var = this.b;
        switch (b) {
            case 0:
                ul.v1(fw3Var);
                ul.f3((Runnable) obj, 80L);
                break;
            default:
                fw3Var.I(((Integer) obj).intValue());
                break;
        }
    }
}
