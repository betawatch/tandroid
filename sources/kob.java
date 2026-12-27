// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class kob implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mob b;

    public /* synthetic */ kob(mob mobVar, byte b) {
        this.a = b;
        this.b = mobVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mob mobVar = this.b;
        switch (b) {
            case 0:
                mobVar.e();
                break;
            default:
                mobVar.b();
                break;
        }
    }
}
