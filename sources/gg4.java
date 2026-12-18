// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gg4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tg4 b;

    public /* synthetic */ gg4(tg4 tg4Var, byte b) {
        this.a = b;
        this.b = tg4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tg4 tg4Var = this.b;
        switch (b) {
            case 0:
                tg4Var.C();
                break;
            default:
                tg4Var.requestLayout();
                break;
        }
    }
}
