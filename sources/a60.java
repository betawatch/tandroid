// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class a60 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sa7 b;
    public final /* synthetic */ Exception c;

    public /* synthetic */ a60(sa7 sa7Var, Exception exc, byte b) {
        this.a = b;
        this.b = sa7Var;
        this.c = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        sa7 sa7Var = this.b;
        switch (b) {
            case 0:
                f60 f60Var = (f60) sa7Var.c;
                String str = ghe.a;
                ff3 ff3Var = ((nd4) f60Var).a.s;
                nl U = ff3Var.U();
                ff3Var.V(U, 1029, new bf3(U, exc, (byte) 9));
                break;
            default:
                f60 f60Var2 = (f60) sa7Var.c;
                String str2 = ghe.a;
                ff3 ff3Var2 = ((nd4) f60Var2).a.s;
                nl U2 = ff3Var2.U();
                ff3Var2.V(U2, 1014, new ef3(U2, exc, (byte) 1));
                break;
        }
    }
}
