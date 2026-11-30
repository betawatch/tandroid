// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o91 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q91 b;

    public /* synthetic */ o91(q91 q91Var, byte b) {
        this.a = b;
        this.b = q91Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        q91 q91Var = this.b;
        switch (b) {
            case 0:
                q91Var.x = false;
                q91Var.c();
                break;
            default:
                q91Var.a.setVisibility(4);
                break;
        }
    }
}
