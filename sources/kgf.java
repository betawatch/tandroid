// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class kgf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uk9 b;
    public final /* synthetic */ ub3 c;

    public /* synthetic */ kgf(uk9 uk9Var, ub3 ub3Var, byte b) {
        this.a = b;
        this.b = uk9Var;
        this.c = ub3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                uk9 uk9Var = this.b;
                ub3 ub3Var = this.c;
                lgf lgfVar = (lgf) uk9Var.c;
                String str = lbf.a;
                jc3 jc3Var = ((z94) lgfVar).a.s;
                al U = jc3Var.U();
                jc3Var.V(U, 1015, new fc3(U, ub3Var, (byte) 28));
                break;
            default:
                uk9 uk9Var2 = this.b;
                ub3 ub3Var2 = this.c;
                synchronized (ub3Var2) {
                }
                lgf lgfVar2 = (lgf) uk9Var2.c;
                String str2 = lbf.a;
                fa4 fa4Var = ((z94) lgfVar2).a;
                jc3 jc3Var2 = fa4Var.s;
                al R = jc3Var2.R((h77) jc3Var2.d.e);
                jc3Var2.V(R, 1020, new ao2(R, ub3Var2, (byte) 18));
                fa4Var.S = null;
                break;
        }
    }
}
