// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class jha implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kha b;

    public /* synthetic */ jha(kha khaVar, byte b) {
        this.a = b;
        this.b = khaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kha khaVar = this.b;
        switch (b) {
            case 0:
                if (khaVar.x) {
                    khaVar.d();
                    break;
                }
                break;
            default:
                khaVar.invalidateSelf();
                break;
        }
    }
}
