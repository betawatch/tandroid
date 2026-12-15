// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dp4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dyb b;

    public /* synthetic */ dp4(dyb dybVar, byte b) {
        this.a = b;
        this.b = dybVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dyb dybVar = this.b;
        switch (b) {
            case 0:
                sv7.e().k(sv7.y4, dybVar, Boolean.TRUE, null, -1);
                break;
            default:
                dybVar.r();
                break;
        }
    }
}
