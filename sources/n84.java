// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class n84 implements pc6, ov2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;

    public /* synthetic */ n84(float f, byte b) {
        this.a = b;
        this.b = f;
    }

    @Override // ov2
    public final void accept(Object obj) {
        byte b = this.a;
        float f = this.b;
        in8 in8Var = (in8) obj;
        switch (b) {
            case 1:
                in8Var.d(f);
                break;
            default:
                in8Var.R(f);
                break;
        }
    }

    @Override // pc6
    public final void invoke(Object obj) {
        ((vm8) obj).q(this.b);
    }
}
