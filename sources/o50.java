// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class o50 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c57 b;
    public final /* synthetic */ ach c;

    public /* synthetic */ o50(c57 c57Var, ach achVar, byte b) {
        this.a = b;
        this.b = c57Var;
        this.c = achVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ach achVar = this.c;
        c57 c57Var = this.b;
        switch (b) {
            case 0:
                q50 q50Var = (q50) c57Var.c;
                String str = lbf.a;
                jc3 jc3Var = ((z94) q50Var).a.s;
                al U = jc3Var.U();
                jc3Var.V(U, 1032, new ic3(U, achVar, (byte) 11));
                break;
            default:
                q50 q50Var2 = (q50) c57Var.c;
                String str2 = lbf.a;
                jc3 jc3Var2 = ((z94) q50Var2).a.s;
                al U2 = jc3Var2.U();
                jc3Var2.V(U2, 1031, new fc3(U2, achVar, (byte) 24));
                break;
        }
    }
}
