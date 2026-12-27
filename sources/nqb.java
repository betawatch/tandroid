// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class nqb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oqb b;

    public /* synthetic */ nqb(oqb oqbVar, byte b) {
        this.a = b;
        this.b = oqbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        oqb oqbVar = this.b;
        switch (b) {
            case 0:
                pqb pqbVar = oqbVar.v;
                pqbVar.s = 0;
                pqbVar.requestLayout();
                qqb qqbVar = pqbVar.O;
                qqbVar.L(qqbVar.getWidth(), qqbVar.getHeight());
                qqbVar.requestLayout();
                break;
            case 1:
                pqb pqbVar2 = oqbVar.v;
                pqbVar2.s = 0;
                pqbVar2.requestLayout();
                qqb qqbVar2 = pqbVar2.O;
                qqbVar2.L(qqbVar2.getWidth(), qqbVar2.getHeight());
                qqbVar2.requestLayout();
                break;
            case 2:
                oqbVar.v.post(new nqb(oqbVar, (byte) 3));
                break;
            default:
                oqbVar.v.y = true;
                break;
        }
    }
}
