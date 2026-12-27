// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ubb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ geb b;
    public final /* synthetic */ hoc c;

    public /* synthetic */ ubb(geb gebVar, hoc hocVar, byte b) {
        this.a = b;
        this.b = gebVar;
        this.c = hocVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hoc hocVar = this.c;
        geb gebVar = this.b;
        switch (b) {
            case 0:
                kq7.w1(gebVar.a).f4(hocVar.updates, false);
                break;
            default:
                kq7.w1(gebVar.a).f4(hocVar.updates, false);
                break;
        }
    }
}
