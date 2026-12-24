// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class i68 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bnb b;

    public /* synthetic */ i68(bnb bnbVar, byte b) {
        this.a = b;
        this.b = bnbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bnb bnbVar = this.b;
        switch (b) {
            case 0:
                a78 a78Var = bnbVar.R1;
                if (a78Var != null) {
                    a78Var.E0();
                    break;
                }
                break;
            default:
                bnbVar.h2.q1.setVisibility(8);
                break;
        }
    }
}
