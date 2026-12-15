// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class up3 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ String b;
    public final /* synthetic */ qmc c;

    public /* synthetic */ up3(qmc qmcVar, String str) {
        this.c = qmcVar;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qmc qmcVar = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                qmcVar.a(str);
                break;
            default:
                bm.f3(new j09(qmcVar, s79.c(str, bm.M(240.0f), o74.c, 0.75f, null), (byte) 19));
                break;
        }
    }

    public /* synthetic */ up3(String str, qmc qmcVar) {
        this.b = str;
        this.c = qmcVar;
    }
}
