// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ox4 implements et3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rx4 b;

    public /* synthetic */ ox4(rx4 rx4Var, byte b) {
        this.a = b;
        this.b = rx4Var;
    }

    @Override // et3
    public final void a(pta ptaVar, float f, float f2) {
        byte b = this.a;
        rx4 rx4Var = this.b;
        switch (b) {
            case 0:
                rx4Var.b(f / 1000.0f);
                break;
            default:
                rx4Var.b(Math.max(0.0f, f / 1000.0f));
                break;
        }
    }
}
