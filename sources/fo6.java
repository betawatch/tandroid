// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class fo6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qo6 b;
    public final /* synthetic */ int c;

    public /* synthetic */ fo6(qo6 qo6Var, int i, byte b) {
        this.a = b;
        this.b = qo6Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        qo6 qo6Var = this.b;
        switch (b) {
            case 0:
                qo6Var.P = false;
                qo6Var.j(i);
                break;
            case 1:
                qo6Var.P = false;
                qo6Var.j(i);
                break;
            case 2:
                qo6Var.Z0(i, null, true, null);
                break;
            default:
                qo6Var.Z0(i, null, true, null);
                break;
        }
    }
}
