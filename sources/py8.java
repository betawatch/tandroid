// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class py8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cz8 b;
    public final /* synthetic */ int c;

    public /* synthetic */ py8(cz8 cz8Var, int i, byte b) {
        this.a = b;
        this.b = cz8Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        cz8 cz8Var = this.b;
        switch (b) {
            case 0:
                cz8Var.f.scrollBy(0, i);
                break;
            default:
                za zaVar = cz8Var.f;
                if (zaVar != null) {
                    zaVar.setSpanCount(i);
                    break;
                }
                break;
        }
    }
}
