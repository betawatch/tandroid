// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class s40 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jj2 b;
    public final /* synthetic */ yb3 c;

    public /* synthetic */ s40(jj2 jj2Var, yb3 yb3Var, byte b) {
        this.a = b;
        this.b = jj2Var;
        this.c = yb3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                jj2 jj2Var = this.b;
                yb3 yb3Var = this.c;
                synchronized (yb3Var) {
                }
                w40 w40Var = (w40) jj2Var.c;
                String str = wkc.a;
                nc3 nc3Var = ((w84) w40Var).a.s;
                ok R = nc3Var.R((n57) nc3Var.d.e);
                nc3Var.V(R, 1013, new jc3(R, yb3Var, (byte) 15));
                break;
            default:
                jj2 jj2Var2 = this.b;
                yb3 yb3Var2 = this.c;
                w40 w40Var2 = (w40) jj2Var2.c;
                String str2 = wkc.a;
                nc3 nc3Var2 = ((w84) w40Var2).a.s;
                ok U = nc3Var2.U();
                nc3Var2.V(U, 1007, new jc3(U, yb3Var2, (byte) 10));
                break;
        }
    }
}
