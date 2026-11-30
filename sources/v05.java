// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class v05 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xy3 b;
    public final /* synthetic */ int c;

    public /* synthetic */ v05(xy3 xy3Var, int i, byte b) {
        this.a = b;
        this.b = xy3Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        xy3 xy3Var = this.b;
        switch (b) {
            case 0:
                nx6 nx6Var = ((x05) ((zm3) xy3Var.f).d).d;
                if (nx6Var != null) {
                    nx6Var.j(i);
                    break;
                }
                break;
            default:
                nx6 nx6Var2 = ((x05) ((zm3) xy3Var.f).d).d;
                if (nx6Var2 != null) {
                    nx6Var2.k(i);
                    break;
                }
                break;
        }
    }
}
