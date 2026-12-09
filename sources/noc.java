// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class noc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vec b;
    public final /* synthetic */ yb3 c;

    public /* synthetic */ noc(vec vecVar, yb3 yb3Var, byte b) {
        this.a = b;
        this.b = vecVar;
        this.c = yb3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                vec vecVar = this.b;
                yb3 yb3Var = this.c;
                ooc oocVar = (ooc) vecVar.c;
                String str = wkc.a;
                nc3 nc3Var = ((w84) oocVar).a.s;
                ok U = nc3Var.U();
                nc3Var.V(U, 1015, new jc3(U, yb3Var, (byte) 24));
                break;
            default:
                vec vecVar2 = this.b;
                yb3 yb3Var2 = this.c;
                synchronized (yb3Var2) {
                }
                ooc oocVar2 = (ooc) vecVar2.c;
                String str2 = wkc.a;
                b94 b94Var = ((w84) oocVar2).a;
                nc3 nc3Var2 = b94Var.s;
                ok R = nc3Var2.R((n57) nc3Var2.d.e);
                nc3Var2.V(R, 1020, new nv2(R, yb3Var2, (byte) 17));
                b94Var.S = null;
                break;
        }
    }
}
