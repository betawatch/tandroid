// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class m2c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w2c b;

    public /* synthetic */ m2c(w2c w2cVar, byte b) {
        this.a = b;
        this.b = w2cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        w2c w2cVar = this.b;
        switch (b) {
            case 0:
                u2c u2cVar = w2cVar.N;
                if (u2cVar != null) {
                    long j = u2cVar.a;
                    if (j > 0) {
                        w2cVar.I = j;
                        break;
                    }
                }
                break;
            case 1:
                q2c q2cVar = w2cVar.a;
                if (q2cVar != null) {
                    q2cVar.b0();
                    break;
                }
                break;
            default:
                q2c q2cVar2 = w2cVar.a;
                if (q2cVar2 != null) {
                    q2cVar2.y();
                    break;
                }
                break;
        }
    }
}
