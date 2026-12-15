// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class k2c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u2c b;

    public /* synthetic */ k2c(u2c u2cVar, byte b) {
        this.a = b;
        this.b = u2cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        u2c u2cVar = this.b;
        switch (b) {
            case 0:
                s2c s2cVar = u2cVar.N;
                if (s2cVar != null) {
                    long j = s2cVar.a;
                    if (j > 0) {
                        u2cVar.I = j;
                        break;
                    }
                }
                break;
            case 1:
                o2c o2cVar = u2cVar.a;
                if (o2cVar != null) {
                    o2cVar.b0();
                    break;
                }
                break;
            default:
                o2c o2cVar2 = u2cVar.a;
                if (o2cVar2 != null) {
                    o2cVar2.y();
                    break;
                }
                break;
        }
    }
}
