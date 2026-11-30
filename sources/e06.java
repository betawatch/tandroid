// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e06 implements yt2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pf8 b;

    public /* synthetic */ e06(pf8 pf8Var, byte b) {
        this.a = b;
        this.b = pf8Var;
    }

    @Override // yt2
    public final void accept(Object obj) {
        byte b = this.a;
        pf8 pf8Var = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                pf8Var.m0(num);
                break;
            default:
                pf8Var.l0(num);
                break;
        }
    }
}
