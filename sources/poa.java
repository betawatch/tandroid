// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class poa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gra b;
    public final /* synthetic */ int c;

    public /* synthetic */ poa(gra graVar, int i, byte b) {
        this.a = b;
        this.b = graVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        gra graVar = this.b;
        switch (b) {
            case 0:
                graVar.h.scrollBy(0, i);
                break;
            case 1:
                graVar.h.scrollBy(0, i);
                break;
            default:
                graVar.h.scrollBy(0, i);
                break;
        }
    }
}
