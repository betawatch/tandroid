// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kc1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mc1 b;

    public /* synthetic */ kc1(mc1 mc1Var, byte b) {
        this.a = b;
        this.b = mc1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mc1 mc1Var = this.b;
        switch (b) {
            case 0:
                mc1Var.x = false;
                mc1Var.c();
                break;
            default:
                mc1Var.a.setVisibility(4);
                break;
        }
    }
}
