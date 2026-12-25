// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class kob implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nob b;

    public /* synthetic */ kob(nob nobVar, byte b) {
        this.a = b;
        this.b = nobVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nob nobVar = this.b;
        switch (b) {
            case 0:
                nobVar.u = false;
                nobVar.w = true;
                v28.f(nobVar.c).k(v28.G5, nobVar, Boolean.FALSE);
                break;
            case 1:
                nobVar.z = false;
                break;
            case 2:
                nobVar.k.clear();
                nobVar.d(true);
                break;
            default:
                v28.f(nobVar.c).k(v28.G5, nobVar);
                break;
        }
    }
}
