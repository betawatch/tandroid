// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lka implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wka b;

    public /* synthetic */ lka(wka wkaVar, byte b) {
        this.a = b;
        this.b = wkaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wka wkaVar = this.b;
        switch (b) {
            case 0:
                wkaVar.d0();
                break;
            case 1:
                v11.u(wkaVar.getParentActivity(), fi6.M0(2131752113, null));
                break;
            default:
                wkaVar.c.h3.O(true);
                break;
        }
    }
}
