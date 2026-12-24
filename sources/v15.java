// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v15 implements sv3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y15 b;

    public /* synthetic */ v15(y15 y15Var, byte b) {
        this.a = b;
        this.b = y15Var;
    }

    @Override // sv3
    public final void a(l1b l1bVar, float f, float f2) {
        byte b = this.a;
        y15 y15Var = this.b;
        switch (b) {
            case 0:
                y15Var.b(f / 1000.0f);
                break;
            default:
                y15Var.b(Math.max(0.0f, f / 1000.0f));
                break;
        }
    }
}
