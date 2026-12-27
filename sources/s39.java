// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class s39 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x39 b;

    public /* synthetic */ s39(x39 x39Var, byte b) {
        this.a = b;
        this.b = x39Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        x39 x39Var = this.b;
        switch (b) {
            case 0:
                lo2 lo2Var = x39Var.h;
                if (lo2Var != null) {
                    lo2Var.close();
                    break;
                }
                break;
            default:
                x39Var.a();
                break;
        }
    }
}
