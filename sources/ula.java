// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ula implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vla b;

    public /* synthetic */ ula(vla vlaVar, byte b) {
        this.a = b;
        this.b = vlaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vla vlaVar = this.b;
        switch (b) {
            case 0:
                if (vlaVar.x) {
                    vlaVar.d();
                    break;
                }
                break;
            default:
                vlaVar.invalidateSelf();
                break;
        }
    }
}
