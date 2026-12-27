// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class nb5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l54 b;
    public final /* synthetic */ int c;

    public /* synthetic */ nb5(l54 l54Var, int i, byte b) {
        this.a = b;
        this.b = l54Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        l54 l54Var = this.b;
        switch (b) {
            case 0:
                l97 l97Var = ((pb5) ((t63) l54Var.f).d).d;
                if (l97Var != null) {
                    l97Var.j(i);
                    break;
                }
                break;
            default:
                l97 l97Var2 = ((pb5) ((t63) l54Var.f).d).d;
                if (l97Var2 != null) {
                    l97Var2.k(i);
                    break;
                }
                break;
        }
    }
}
