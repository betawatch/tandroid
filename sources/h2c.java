// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h2c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i2c b;

    public /* synthetic */ h2c(i2c i2cVar, byte b) {
        this.a = b;
        this.b = i2cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        i2c i2cVar = this.b;
        switch (b) {
            case 0:
                i2cVar.F = null;
                if (i2cVar.G != -1) {
                    i2cVar.H.getNotificationCenter().j(i2cVar.G);
                    i2cVar.G = -1;
                    break;
                }
                break;
            default:
                i2cVar.F = null;
                if (i2cVar.G != -1) {
                    i2cVar.H.getNotificationCenter().j(i2cVar.G);
                    i2cVar.G = -1;
                    break;
                }
                break;
        }
    }
}
