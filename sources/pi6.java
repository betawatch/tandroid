// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pi6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wi6 b;

    public /* synthetic */ pi6(wi6 wi6Var, byte b) {
        this.a = b;
        this.b = wi6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wi6 wi6Var = this.b;
        switch (b) {
            case 0:
                g31.u(wi6Var.getParentActivity(), qo6.M0(2131745718, null));
                break;
            case 1:
                wi6Var.r.d.requestFocus();
                an.J3(wi6Var.r.d);
                break;
            default:
                wi6Var.r.d.clearFocus();
                an.x1(wi6Var.r.d);
                break;
        }
    }
}
