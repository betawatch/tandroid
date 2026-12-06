// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class uz4 implements yu3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xz4 b;

    public /* synthetic */ uz4(xz4 xz4Var, byte b) {
        this.a = b;
        this.b = xz4Var;
    }

    @Override // yu3
    public final void a(jxa jxaVar, float f, float f2) {
        byte b = this.a;
        xz4 xz4Var = this.b;
        switch (b) {
            case 0:
                xz4Var.b(f / 1000.0f);
                break;
            default:
                xz4Var.b(Math.max(0.0f, f / 1000.0f));
                break;
        }
    }
}
