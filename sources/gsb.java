// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gsb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ isb b;
    public final /* synthetic */ hsb c;

    public /* synthetic */ gsb(isb isbVar, hsb hsbVar, byte b) {
        this.a = b;
        this.b = isbVar;
        this.c = hsbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hsb hsbVar = this.c;
        isb isbVar = this.b;
        switch (b) {
            case 0:
                isbVar.a(hsbVar);
                break;
            case 1:
                isbVar.a(hsbVar);
                break;
            default:
                isbVar.a(hsbVar);
                break;
        }
    }
}
