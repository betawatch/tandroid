// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oi7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pi7 b;

    public /* synthetic */ oi7(pi7 pi7Var, byte b) {
        this.a = b;
        this.b = pi7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pi7 pi7Var = this.b;
        switch (b) {
            case 0:
                pi7Var.x();
                break;
            default:
                pi7Var.m(true);
                break;
        }
    }
}
