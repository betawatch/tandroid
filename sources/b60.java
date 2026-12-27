// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class b60 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sa7 b;
    public final /* synthetic */ qe3 c;

    public /* synthetic */ b60(sa7 sa7Var, qe3 qe3Var, byte b) {
        this.a = b;
        this.b = sa7Var;
        this.c = qe3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                sa7 sa7Var = this.b;
                qe3 qe3Var = this.c;
                synchronized (qe3Var) {
                }
                f60 f60Var = (f60) sa7Var.c;
                String str = ghe.a;
                ff3 ff3Var = ((nd4) f60Var).a.s;
                nl R = ff3Var.R((xc7) ff3Var.d.e);
                ff3Var.V(R, 1013, new bf3(R, qe3Var, (byte) 19));
                break;
            default:
                sa7 sa7Var2 = this.b;
                qe3 qe3Var2 = this.c;
                f60 f60Var2 = (f60) sa7Var2.c;
                String str2 = ghe.a;
                ff3 ff3Var2 = ((nd4) f60Var2).a.s;
                nl U = ff3Var2.U();
                ff3Var2.V(U, 1007, new bf3(U, qe3Var2, (byte) 14));
                break;
        }
    }
}
