// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fza implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hza b;
    public final /* synthetic */ int c;

    public /* synthetic */ fza(hza hzaVar, int i, byte b) {
        this.a = b;
        this.b = hzaVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        int i = this.c;
        hza hzaVar = this.b;
        switch (b) {
            case 0:
                hzaVar.post(new fza(hzaVar, i, b2));
                break;
            default:
                if (i == hzaVar.h) {
                    hzaVar.f = false;
                    hzaVar.d = true;
                    hzaVar.b();
                    break;
                }
                break;
        }
    }
}
