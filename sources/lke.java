// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class lke implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ m7b b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;

    public /* synthetic */ lke(m7b m7bVar, int i, long j) {
        this.b = m7bVar;
        this.d = i;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.d;
        long j = this.c;
        m7b m7bVar = this.b;
        switch (b) {
            case 0:
                oke okeVar = (oke) m7bVar.c;
                String str = ufe.a;
                ef3 ef3Var = ((md4) okeVar).a.s;
                nl R = ef3Var.R((jc7) ef3Var.d.e);
                ef3Var.V(R, 1018, new af3(R, i, j));
                break;
            default:
                oke okeVar2 = (oke) m7bVar.c;
                String str2 = ufe.a;
                ef3 ef3Var2 = ((md4) okeVar2).a.s;
                nl R2 = ef3Var2.R((jc7) ef3Var2.d.e);
                ef3Var2.V(R2, 1021, new af3(R2, j, i));
                break;
        }
    }

    public /* synthetic */ lke(m7b m7bVar, long j, int i) {
        this.b = m7bVar;
        this.c = j;
        this.d = i;
    }
}
