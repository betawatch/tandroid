// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zmc b;
    public final /* synthetic */ long c;

    public /* synthetic */ qf(zmc zmcVar, long j, byte b) {
        this.a = b;
        this.b = zmcVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        zmc zmcVar = this.b;
        switch (b) {
            case 0:
                zmcVar.a(Long.valueOf(j));
                break;
            default:
                zmcVar.a(Long.valueOf(j));
                break;
        }
    }
}
