// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cd1 implements fz3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ id1 b;

    public /* synthetic */ cd1(id1 id1Var, byte b) {
        this.a = b;
        this.b = id1Var;
    }

    @Override // fz3
    public final void a(a8b a8bVar, float f, float f2) {
        byte b = this.a;
        id1 id1Var = this.b;
        switch (b) {
            case 0:
                id1Var.g0 = id1Var.S ? f / 500.0f : 1.0f - (f / 500.0f);
                id1Var.fragmentView.invalidate();
                break;
            default:
                id1Var.J = f / 500.0f;
                id1Var.fragmentView.invalidate();
                break;
        }
    }
}
