// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final /* synthetic */ class t30 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ni2 b;
    public final /* synthetic */ Exception c;

    public /* synthetic */ t30(ni2 ni2Var, Exception exc, byte b) {
        this.a = b;
        this.b = ni2Var;
        this.c = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        ni2 ni2Var = this.b;
        switch (b) {
            case 0:
                y30 y30Var = (y30) ni2Var.c;
                String str = mhc.a;
                kb3 kb3Var = ((t74) y30Var).a.s;
                tj U = kb3Var.U();
                kb3Var.V(U, 1029, new gb3(U, exc, (byte) 5));
                break;
            default:
                y30 y30Var2 = (y30) ni2Var.c;
                String str2 = mhc.a;
                kb3 kb3Var2 = ((t74) y30Var2).a.s;
                tj U2 = kb3Var2.U();
                kb3Var2.V(U2, 1014, new gb3(U2, exc, (byte) 27));
                break;
        }
    }
}
