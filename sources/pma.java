// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class pma implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xoa b;
    public final /* synthetic */ wbc c;

    public /* synthetic */ pma(xoa xoaVar, wbc wbcVar, byte b) {
        this.a = b;
        this.b = xoaVar;
        this.c = wbcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wbc wbcVar = this.c;
        xoa xoaVar = this.b;
        switch (b) {
            case 0:
                xoaVar.getMessagesController().d4(wbcVar.pts, -1, wbcVar.pts_count);
                break;
            case 1:
                xoaVar.getMessagesController().d4(wbcVar.pts, -1, wbcVar.pts_count);
                break;
            default:
                xoaVar.getMessagesController().d4(wbcVar.pts, -1, wbcVar.pts_count);
                break;
        }
    }
}
