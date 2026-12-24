// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class t40 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vj2 b;
    public final /* synthetic */ fc3 c;

    public /* synthetic */ t40(vj2 vj2Var, fc3 fc3Var, byte b) {
        this.a = b;
        this.b = vj2Var;
        this.c = fc3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                vj2 vj2Var = this.b;
                fc3 fc3Var = this.c;
                synchronized (fc3Var) {
                }
                x40 x40Var = (x40) vj2Var.c;
                String str = spc.a;
                uc3 uc3Var = ((j94) x40Var).a.s;
                ok R = uc3Var.R((f77) uc3Var.d.e);
                uc3Var.V(R, 1013, new qc3(R, fc3Var, (byte) 15));
                break;
            default:
                vj2 vj2Var2 = this.b;
                fc3 fc3Var2 = this.c;
                x40 x40Var2 = (x40) vj2Var2.c;
                String str2 = spc.a;
                uc3 uc3Var2 = ((j94) x40Var2).a.s;
                ok U = uc3Var2.U();
                uc3Var2.V(U, 1007, new qc3(U, fc3Var2, (byte) 10));
                break;
        }
    }
}
