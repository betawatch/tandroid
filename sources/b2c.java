// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class b2c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k2c b;

    public /* synthetic */ b2c(k2c k2cVar, byte b) {
        this.a = b;
        this.b = k2cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        k2c k2cVar = this.b;
        switch (b) {
            case 0:
                i2c i2cVar = k2cVar.N;
                if (i2cVar != null) {
                    long j = i2cVar.a;
                    if (j > 0) {
                        k2cVar.I = j;
                        break;
                    }
                }
                break;
            case 1:
                e2c e2cVar = k2cVar.a;
                if (e2cVar != null) {
                    e2cVar.b0();
                    break;
                }
                break;
            default:
                e2c e2cVar2 = k2cVar.a;
                if (e2cVar2 != null) {
                    e2cVar2.y();
                    break;
                }
                break;
        }
    }
}
