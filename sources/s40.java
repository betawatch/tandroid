// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class s40 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vj2 b;
    public final /* synthetic */ Exception c;

    public /* synthetic */ s40(vj2 vj2Var, Exception exc, byte b) {
        this.a = b;
        this.b = vj2Var;
        this.c = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        vj2 vj2Var = this.b;
        switch (b) {
            case 0:
                x40 x40Var = (x40) vj2Var.c;
                String str = nmc.a;
                zc3 zc3Var = ((l94) x40Var).a.s;
                ok U = zc3Var.U();
                zc3Var.V(U, 1029, new vc3(U, exc, (byte) 5));
                break;
            default:
                x40 x40Var2 = (x40) vj2Var.c;
                String str2 = nmc.a;
                zc3 zc3Var2 = ((l94) x40Var2).a.s;
                ok U2 = zc3Var2.U();
                zc3Var2.V(U2, 1014, new vc3(U2, exc, (byte) 27));
                break;
        }
    }
}
