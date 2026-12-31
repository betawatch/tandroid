// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class h50 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e17 b;
    public final /* synthetic */ fa3 c;

    public /* synthetic */ h50(e17 e17Var, fa3 fa3Var, byte b) {
        this.a = b;
        this.b = e17Var;
        this.c = fa3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                e17 e17Var = this.b;
                fa3 fa3Var = this.c;
                synchronized (fa3Var) {
                }
                l50 l50Var = (l50) e17Var.c;
                String str = pjf.a;
                ua3 ua3Var = ((y74) l50Var).a.s;
                cl R = ua3Var.R((k37) ua3Var.d.e);
                ua3Var.V(R, 1013, new qa3(R, fa3Var, (byte) 19));
                break;
            default:
                e17 e17Var2 = this.b;
                fa3 fa3Var2 = this.c;
                l50 l50Var2 = (l50) e17Var2.c;
                String str2 = pjf.a;
                ua3 ua3Var2 = ((y74) l50Var2).a.s;
                cl U = ua3Var2.U();
                ua3Var2.V(U, 1007, new qa3(U, fa3Var2, (byte) 14));
                break;
        }
    }
}
