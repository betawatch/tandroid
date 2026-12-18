// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class l00 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v00 b;

    public /* synthetic */ l00(v00 v00Var, byte b) {
        this.a = b;
        this.b = v00Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        v00 v00Var = this.b;
        switch (b) {
            case 0:
                v00Var.onBackPressed();
                break;
            default:
                v00Var.V0();
                break;
        }
    }
}
