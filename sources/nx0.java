// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nx0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tqa b;

    public /* synthetic */ nx0(tqa tqaVar, byte b) {
        this.a = b;
        this.b = tqaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tqa tqaVar = this.b;
        switch (b) {
            case 0:
                tqaVar.a(true);
                break;
            case 1:
                tqaVar.a(true);
                break;
            case 2:
                if (!tqaVar.I && tqaVar.W) {
                    tqaVar.c();
                    break;
                }
                break;
            default:
                tqaVar.a(true);
                break;
        }
    }
}
