// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sc b;

    public /* synthetic */ rc(sc scVar, byte b) {
        this.a = b;
        this.b = scVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sc scVar = this.b;
        switch (b) {
            case 0:
                scVar.invalidateSelf();
                break;
            case 1:
            default:
                scVar.a();
                break;
        }
    }
}
