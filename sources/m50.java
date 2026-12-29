// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class m50 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c57 b;
    public final /* synthetic */ ub3 c;

    public /* synthetic */ m50(c57 c57Var, ub3 ub3Var, byte b) {
        this.a = b;
        this.b = c57Var;
        this.c = ub3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                c57 c57Var = this.b;
                ub3 ub3Var = this.c;
                synchronized (ub3Var) {
                }
                q50 q50Var = (q50) c57Var.c;
                String str = lbf.a;
                jc3 jc3Var = ((z94) q50Var).a.s;
                al R = jc3Var.R((h77) jc3Var.d.e);
                jc3Var.V(R, 1013, new fc3(R, ub3Var, (byte) 19));
                break;
            default:
                c57 c57Var2 = this.b;
                ub3 ub3Var2 = this.c;
                q50 q50Var2 = (q50) c57Var2.c;
                String str2 = lbf.a;
                jc3 jc3Var2 = ((z94) q50Var2).a.s;
                al U = jc3Var2.U();
                jc3Var2.V(U, 1007, new fc3(U, ub3Var2, (byte) 14));
                break;
        }
    }
}
