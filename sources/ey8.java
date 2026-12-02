// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ey8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ty8 b;
    public final /* synthetic */ int c;

    public /* synthetic */ ey8(ty8 ty8Var, int i, byte b) {
        this.a = b;
        this.b = ty8Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        ty8 ty8Var = this.b;
        switch (b) {
            case 0:
                ty8Var.f.scrollBy(0, i);
                break;
            default:
                va vaVar = ty8Var.f;
                if (vaVar != null) {
                    vaVar.setSpanCount(i);
                    break;
                }
                break;
        }
    }
}
