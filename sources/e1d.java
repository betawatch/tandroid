// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class e1d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f1d b;

    public /* synthetic */ e1d(f1d f1dVar, byte b) {
        this.a = b;
        this.b = f1dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        f1d f1dVar = this.b;
        switch (b) {
            case 0:
                bm.f3(new e1d(f1dVar, (byte) 1));
                break;
            default:
                f1dVar.a();
                break;
        }
    }
}
