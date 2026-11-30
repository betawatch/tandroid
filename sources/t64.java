// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class t64 implements ha6, xt2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;

    public /* synthetic */ t64(float f, byte b) {
        this.a = b;
        this.b = f;
    }

    @Override // xt2
    public final void accept(Object obj) {
        byte b = this.a;
        float f = this.b;
        yj8 yj8Var = (yj8) obj;
        switch (b) {
            case 1:
                yj8Var.d(f);
                break;
            default:
                yj8Var.R(f);
                break;
        }
    }

    @Override // ha6
    public final void invoke(Object obj) {
        ((lj8) obj).q(this.b);
    }
}
