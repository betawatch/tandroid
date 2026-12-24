// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g00 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q00 b;

    public /* synthetic */ g00(q00 q00Var, byte b) {
        this.a = b;
        this.b = q00Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        q00 q00Var = this.b;
        switch (b) {
            case 0:
                q00Var.onBackPressed();
                break;
            default:
                q00Var.W0();
                break;
        }
    }
}
