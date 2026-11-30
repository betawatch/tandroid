// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t95 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u95 b;

    public /* synthetic */ t95(u95 u95Var, byte b) {
        this.a = b;
        this.b = u95Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        u95 u95Var = this.b;
        switch (b) {
            case 0:
                sb sbVar = u95Var.b;
                if (sbVar != null) {
                    sbVar.setVisibility(0);
                }
                gl.e3(new t95(u95Var, (byte) 2), 16L);
                break;
            case 1:
                sb sbVar2 = u95Var.b;
                if (sbVar2 != null) {
                    sbVar2.setVisibility(4);
                    break;
                }
                break;
            default:
                u95Var.b();
                break;
        }
    }
}
