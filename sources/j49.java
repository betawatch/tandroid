// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j49 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x49 b;
    public final /* synthetic */ int c;

    public /* synthetic */ j49(x49 x49Var, int i, byte b) {
        this.a = b;
        this.b = x49Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        x49 x49Var = this.b;
        switch (b) {
            case 0:
                x49Var.f.scrollBy(0, i);
                break;
            default:
                za zaVar = x49Var.f;
                if (zaVar != null) {
                    zaVar.setSpanCount(i);
                    break;
                }
                break;
        }
    }
}
