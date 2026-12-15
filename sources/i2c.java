// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class i2c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s2c b;

    public /* synthetic */ i2c(s2c s2cVar, byte b) {
        this.a = b;
        this.b = s2cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        s2c s2cVar = this.b;
        switch (b) {
            case 0:
                q2c q2cVar = s2cVar.N;
                if (q2cVar != null) {
                    long j = q2cVar.a;
                    if (j > 0) {
                        s2cVar.I = j;
                        break;
                    }
                }
                break;
            case 1:
                m2c m2cVar = s2cVar.a;
                if (m2cVar != null) {
                    m2cVar.b0();
                    break;
                }
                break;
            default:
                m2c m2cVar2 = s2cVar.a;
                if (m2cVar2 != null) {
                    m2cVar2.y();
                    break;
                }
                break;
        }
    }
}
