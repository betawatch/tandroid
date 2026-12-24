// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class d60 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ab7 b;
    public final /* synthetic */ ye3 c;

    public /* synthetic */ d60(ab7 ab7Var, ye3 ye3Var, byte b) {
        this.a = b;
        this.b = ab7Var;
        this.c = ye3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ab7 ab7Var = this.b;
                ye3 ye3Var = this.c;
                synchronized (ye3Var) {
                }
                h60 h60Var = (h60) ab7Var.c;
                String str = ayc.a;
                nf3 nf3Var = ((ud4) h60Var).a.s;
                pl R = nf3Var.R((fd7) nf3Var.d.e);
                nf3Var.V(R, 1013, new jf3(R, ye3Var, (byte) 19));
                break;
            default:
                ab7 ab7Var2 = this.b;
                ye3 ye3Var2 = this.c;
                h60 h60Var2 = (h60) ab7Var2.c;
                String str2 = ayc.a;
                nf3 nf3Var2 = ((ud4) h60Var2).a.s;
                pl U = nf3Var2.U();
                nf3Var2.V(U, 1007, new jf3(U, ye3Var2, (byte) 14));
                break;
        }
    }
}
