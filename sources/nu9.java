// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nu9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ su9 b;

    public /* synthetic */ nu9(su9 su9Var, byte b) {
        this.a = b;
        this.b = su9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        su9 su9Var = this.b;
        switch (b) {
            case 0:
                ju9 ju9Var = su9Var.d;
                if (!ju9Var.l.isEmpty()) {
                    ju9Var.l.clear();
                    ju9Var.r();
                    break;
                }
                break;
            case 1:
                ju9 ju9Var2 = su9Var.d;
                if (!ju9Var2.m.isEmpty()) {
                    ju9Var2.m.clear();
                    ju9Var2.r();
                    break;
                }
                break;
            case 2:
                ju9 ju9Var3 = su9Var.d;
                if (!ju9Var3.n.isEmpty()) {
                    ju9Var3.n.clear();
                    ju9Var3.r();
                    break;
                }
                break;
            case 3:
                su9Var.d.w(iu9.b);
                break;
            case 4:
                su9Var.d.w(iu9.d);
                break;
            case 5:
                su9Var.d.w(iu9.e);
                break;
            default:
                me5 me5Var = su9Var.e;
                if (me5Var != null && !me5Var.g && !me5Var.i) {
                    me5Var.f();
                }
                ou9 ou9Var = su9Var.h;
                if (ou9Var != null) {
                    ou9Var.run();
                    break;
                }
                break;
        }
    }
}
