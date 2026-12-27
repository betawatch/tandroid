// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dja implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e10 b;

    public /* synthetic */ dja(e10 e10Var, byte b) {
        this.a = b;
        this.b = e10Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e10 e10Var = this.b;
        switch (b) {
            case 0:
                an.J3(((hia) e10Var.j2).h);
                break;
            default:
                e10Var.requestFocus();
                break;
        }
    }
}
