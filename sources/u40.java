// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class u40 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jj2 b;
    public final /* synthetic */ dl5 c;

    public /* synthetic */ u40(jj2 jj2Var, dl5 dl5Var, byte b) {
        this.a = b;
        this.b = jj2Var;
        this.c = dl5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dl5 dl5Var = this.c;
        jj2 jj2Var = this.b;
        switch (b) {
            case 0:
                w40 w40Var = (w40) jj2Var.c;
                String str = wkc.a;
                nc3 nc3Var = ((w84) w40Var).a.s;
                ok U = nc3Var.U();
                nc3Var.V(U, 1032, new mc3(U, dl5Var, (byte) 7));
                break;
            default:
                w40 w40Var2 = (w40) jj2Var.c;
                String str2 = wkc.a;
                nc3 nc3Var2 = ((w84) w40Var2).a.s;
                ok U2 = nc3Var2.U();
                nc3Var2.V(U2, 1031, new jc3(U2, dl5Var, (byte) 20));
                break;
        }
    }
}
