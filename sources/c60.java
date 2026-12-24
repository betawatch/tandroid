// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class c60 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ab7 b;
    public final /* synthetic */ Exception c;

    public /* synthetic */ c60(ab7 ab7Var, Exception exc, byte b) {
        this.a = b;
        this.b = ab7Var;
        this.c = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        ab7 ab7Var = this.b;
        switch (b) {
            case 0:
                h60 h60Var = (h60) ab7Var.c;
                String str = ayc.a;
                nf3 nf3Var = ((ud4) h60Var).a.s;
                pl U = nf3Var.U();
                nf3Var.V(U, 1029, new jf3(U, exc, (byte) 9));
                break;
            default:
                h60 h60Var2 = (h60) ab7Var.c;
                String str2 = ayc.a;
                nf3 nf3Var2 = ((ud4) h60Var2).a.s;
                pl U2 = nf3Var2.U();
                nf3Var2.V(U2, 1014, new mf3(U2, exc, (byte) 1));
                break;
        }
    }
}
