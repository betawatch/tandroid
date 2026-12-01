// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ffb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ugb b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ ffb(ugb ugbVar, boolean z, byte b) {
        this.a = b;
        this.b = ugbVar;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        ugb ugbVar = this.b;
        switch (b) {
            case 0:
                ugbVar.S = null;
                ugbVar.e = false;
                ugbVar.p(z);
                break;
            case 1:
                ugbVar.d(z);
                break;
            default:
                if (!z) {
                    ugbVar.K0.b(false, false);
                    break;
                }
                break;
        }
    }
}
