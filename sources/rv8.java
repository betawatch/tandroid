// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rv8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gw8 b;
    public final /* synthetic */ int c;

    public /* synthetic */ rv8(gw8 gw8Var, int i, byte b) {
        this.a = b;
        this.b = gw8Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        gw8 gw8Var = this.b;
        switch (b) {
            case 0:
                gw8Var.f.scrollBy(0, i);
                break;
            default:
                va vaVar = gw8Var.f;
                if (vaVar != null) {
                    vaVar.setSpanCount(i);
                    break;
                }
                break;
        }
    }
}
