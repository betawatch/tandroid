// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ek9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dr0 b;
    public final /* synthetic */ tj9 c;

    public /* synthetic */ ek9(dr0 dr0Var, tj9 tj9Var, byte b) {
        this.a = b;
        this.b = dr0Var;
        this.c = tj9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tj9 tj9Var = this.c;
        dr0 dr0Var = this.b;
        switch (b) {
            case 0:
                an.h3(new ek9(dr0Var, tj9Var, (byte) 1));
                break;
            default:
                dr0Var.removeView(tj9Var);
                break;
        }
    }
}
