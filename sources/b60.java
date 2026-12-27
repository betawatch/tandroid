// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class b60 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ea7 b;
    public final /* synthetic */ pe3 c;

    public /* synthetic */ b60(ea7 ea7Var, pe3 pe3Var, byte b) {
        this.a = b;
        this.b = ea7Var;
        this.c = pe3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ea7 ea7Var = this.b;
                pe3 pe3Var = this.c;
                synchronized (pe3Var) {
                }
                f60 f60Var = (f60) ea7Var.c;
                String str = ufe.a;
                ef3 ef3Var = ((md4) f60Var).a.s;
                nl R = ef3Var.R((jc7) ef3Var.d.e);
                ef3Var.V(R, 1013, new af3(R, pe3Var, (byte) 19));
                break;
            default:
                ea7 ea7Var2 = this.b;
                pe3 pe3Var2 = this.c;
                f60 f60Var2 = (f60) ea7Var2.c;
                String str2 = ufe.a;
                ef3 ef3Var2 = ((md4) f60Var2).a.s;
                nl U = ef3Var2.U();
                ef3Var2.V(U, 1007, new af3(U, pe3Var2, (byte) 14));
                break;
        }
    }
}
