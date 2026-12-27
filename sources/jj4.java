// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class jj4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rj4 b;
    public final /* synthetic */ int c;

    public /* synthetic */ jj4(rj4 rj4Var, int i, byte b) {
        this.a = b;
        this.b = rj4Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        rj4 rj4Var = this.b;
        switch (b) {
            case 0:
                fk4 fk4Var = rj4Var.h0;
                if (fk4Var != null) {
                    fk4Var.b(rj4Var, i);
                }
                rj4Var.g();
                break;
            case 1:
                rj4Var.G0.add(Integer.valueOf(i));
                break;
            case 2:
                rj4Var.G0.remove(Integer.valueOf(i));
                break;
            default:
                rj4Var.G0.remove(Integer.valueOf(i));
                break;
        }
    }
}
