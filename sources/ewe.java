// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ewe implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hwe b;

    public /* synthetic */ ewe(hwe hweVar, byte b) {
        this.a = b;
        this.b = hweVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hwe hweVar = this.b;
        switch (b) {
            case 0:
                hweVar.performClick();
                break;
            default:
                hweVar.h.invalidate();
                hweVar.n.invalidate();
                hweVar.e.invalidate();
                break;
        }
    }
}
