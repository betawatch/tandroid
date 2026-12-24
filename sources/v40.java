// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class v40 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vj2 b;
    public final /* synthetic */ nm5 c;

    public /* synthetic */ v40(vj2 vj2Var, nm5 nm5Var, byte b) {
        this.a = b;
        this.b = vj2Var;
        this.c = nm5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nm5 nm5Var = this.c;
        vj2 vj2Var = this.b;
        switch (b) {
            case 0:
                x40 x40Var = (x40) vj2Var.c;
                String str = spc.a;
                uc3 uc3Var = ((j94) x40Var).a.s;
                ok U = uc3Var.U();
                uc3Var.V(U, 1032, new tc3(U, nm5Var, (byte) 7));
                break;
            default:
                x40 x40Var2 = (x40) vj2Var.c;
                String str2 = spc.a;
                uc3 uc3Var2 = ((j94) x40Var2).a.s;
                ok U2 = uc3Var2.U();
                uc3Var2.V(U2, 1031, new qc3(U2, nm5Var, (byte) 20));
                break;
        }
    }
}
