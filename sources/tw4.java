// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tw4 implements at3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ww4 b;

    public /* synthetic */ tw4(ww4 ww4Var, byte b) {
        this.a = b;
        this.b = ww4Var;
    }

    @Override // at3
    public final void a(hsa hsaVar, float f, float f2) {
        byte b = this.a;
        ww4 ww4Var = this.b;
        switch (b) {
            case 0:
                ww4Var.b(f / 1000.0f);
                break;
            default:
                ww4Var.b(Math.max(0.0f, f / 1000.0f));
                break;
        }
    }
}
