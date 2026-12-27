// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class mke implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m7b b;
    public final /* synthetic */ pe3 c;

    public /* synthetic */ mke(m7b m7bVar, pe3 pe3Var, byte b) {
        this.a = b;
        this.b = m7bVar;
        this.c = pe3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                m7b m7bVar = this.b;
                pe3 pe3Var = this.c;
                oke okeVar = (oke) m7bVar.c;
                String str = ufe.a;
                ef3 ef3Var = ((md4) okeVar).a.s;
                nl U = ef3Var.U();
                ef3Var.V(U, 1015, new af3(U, pe3Var, (byte) 28));
                break;
            default:
                m7b m7bVar2 = this.b;
                pe3 pe3Var2 = this.c;
                synchronized (pe3Var2) {
                }
                oke okeVar2 = (oke) m7bVar2.c;
                String str2 = ufe.a;
                sd4 sd4Var = ((md4) okeVar2).a;
                ef3 ef3Var2 = sd4Var.s;
                nl R = ef3Var2.R((jc7) ef3Var2.d.e);
                ef3Var2.V(R, 1020, new nq2(R, pe3Var2, (byte) 18));
                sd4Var.S = null;
                break;
        }
    }
}
