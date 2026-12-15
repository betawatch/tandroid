// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class apa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rsa b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ apa(rsa rsaVar, boolean z, byte b) {
        this.a = b;
        this.b = rsaVar;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        rsa rsaVar = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    rsaVar.p0.setVisibility(8);
                    break;
                }
                break;
            default:
                if (!z) {
                    rsaVar.t0.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
