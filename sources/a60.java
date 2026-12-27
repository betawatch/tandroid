// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class a60 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ea7 b;
    public final /* synthetic */ Exception c;

    public /* synthetic */ a60(ea7 ea7Var, Exception exc, byte b) {
        this.a = b;
        this.b = ea7Var;
        this.c = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        ea7 ea7Var = this.b;
        switch (b) {
            case 0:
                f60 f60Var = (f60) ea7Var.c;
                String str = ufe.a;
                ef3 ef3Var = ((md4) f60Var).a.s;
                nl U = ef3Var.U();
                ef3Var.V(U, 1029, new af3(U, exc, (byte) 9));
                break;
            default:
                f60 f60Var2 = (f60) ea7Var.c;
                String str2 = ufe.a;
                ef3 ef3Var2 = ((md4) f60Var2).a.s;
                nl U2 = ef3Var2.U();
                ef3Var2.V(U2, 1014, new df3(U2, exc, (byte) 1));
                break;
        }
    }
}
