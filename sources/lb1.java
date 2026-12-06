// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class lb1 implements yu3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rb1 b;

    public /* synthetic */ lb1(rb1 rb1Var, byte b) {
        this.a = b;
        this.b = rb1Var;
    }

    @Override // yu3
    public final void a(jxa jxaVar, float f, float f2) {
        byte b = this.a;
        rb1 rb1Var = this.b;
        switch (b) {
            case 0:
                rb1Var.d0 = rb1Var.P ? f / 500.0f : 1.0f - (f / 500.0f);
                rb1Var.fragmentView.invalidate();
                break;
            default:
                rb1Var.G = f / 500.0f;
                rb1Var.fragmentView.invalidate();
                break;
        }
    }
}
