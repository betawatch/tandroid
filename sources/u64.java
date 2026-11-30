// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class u64 implements ha6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d74 b;

    public /* synthetic */ u64(d74 d74Var, byte b) {
        this.a = b;
        this.b = d74Var;
    }

    @Override // ha6
    public final void invoke(Object obj) {
        byte b = this.a;
        d74 d74Var = this.b;
        lj8 lj8Var = (lj8) obj;
        switch (b) {
            case 2:
                lj8Var.K(d74Var.P);
                break;
            default:
                lj8Var.C(d74Var.R);
                break;
        }
    }
}
