// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class g50 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e17 b;
    public final /* synthetic */ Exception c;

    public /* synthetic */ g50(e17 e17Var, Exception exc, byte b) {
        this.a = b;
        this.b = e17Var;
        this.c = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        e17 e17Var = this.b;
        switch (b) {
            case 0:
                l50 l50Var = (l50) e17Var.c;
                String str = pjf.a;
                ua3 ua3Var = ((y74) l50Var).a.s;
                cl U = ua3Var.U();
                ua3Var.V(U, 1029, new qa3(U, exc, (byte) 9));
                break;
            default:
                l50 l50Var2 = (l50) e17Var.c;
                String str2 = pjf.a;
                ua3 ua3Var2 = ((y74) l50Var2).a.s;
                cl U2 = ua3Var2.U();
                ua3Var2.V(U2, 1014, new ta3(U2, exc, (byte) 1));
                break;
        }
    }
}
