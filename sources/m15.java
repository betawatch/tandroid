// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m15 implements rv3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p15 b;

    public /* synthetic */ m15(p15 p15Var, byte b) {
        this.a = b;
        this.b = p15Var;
    }

    @Override // rv3
    public final void a(nza nzaVar, float f, float f2) {
        byte b = this.a;
        p15 p15Var = this.b;
        switch (b) {
            case 0:
                p15Var.b(f / 1000.0f);
                break;
            default:
                p15Var.b(Math.max(0.0f, f / 1000.0f));
                break;
        }
    }
}
