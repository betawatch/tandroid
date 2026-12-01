// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ofb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ugb b;

    public /* synthetic */ ofb(ugb ugbVar, byte b) {
        this.a = b;
        this.b = ugbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ugb ugbVar = this.b;
        switch (b) {
            case 0:
                ugbVar.j0(false);
                ugbVar.f2 = null;
                break;
            default:
                ugbVar.T();
                break;
        }
    }
}
