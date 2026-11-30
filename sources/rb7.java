// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class rb7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yt2 b;
    public final /* synthetic */ int c;

    public /* synthetic */ rb7(yt2 yt2Var, int i, byte b) {
        this.a = b;
        this.b = yt2Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        yt2 yt2Var = this.b;
        switch (b) {
            case 0:
                yt2Var.accept(Integer.valueOf(i));
                break;
            default:
                yt2Var.accept(Integer.valueOf(i));
                break;
        }
    }
}
