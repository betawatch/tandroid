// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ev0 implements ngc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lu3 b;

    public /* synthetic */ ev0(lu3 lu3Var, byte b) {
        this.a = b;
        this.b = lu3Var;
    }

    @Override // ngc
    public final void a(Object obj) {
        byte b = this.a;
        lu3 lu3Var = this.b;
        switch (b) {
            case 0:
                hl.u1(lu3Var);
                hl.e3((Runnable) obj, 80L);
                break;
            default:
                lu3Var.H(((Integer) obj).intValue());
                break;
        }
    }
}
