// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s61 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z61 b;

    public /* synthetic */ s61(z61 z61Var, byte b) {
        this.a = b;
        this.b = z61Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        z61 z61Var = this.b;
        switch (b) {
            case 0:
                z61Var.r0();
                break;
            case 1:
                z61Var.v0();
                break;
            default:
                s61 s61Var = z61Var.e;
                an.r(s61Var);
                an.i3(s61Var, 5000L);
                break;
        }
    }
}
