// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class qma implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xoa b;
    public final /* synthetic */ tbc c;

    public /* synthetic */ qma(xoa xoaVar, tbc tbcVar, byte b) {
        this.a = b;
        this.b = xoaVar;
        this.c = tbcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tbc tbcVar = this.c;
        xoa xoaVar = this.b;
        switch (b) {
            case 0:
                xoaVar.getMessagesController().c4(tbcVar.pts, tbcVar.pts_count, tbcVar.message.peer_id.channel_id);
                break;
            default:
                xoaVar.getMessagesController().c4(tbcVar.pts, tbcVar.pts_count, tbcVar.message.peer_id.channel_id);
                break;
        }
    }
}
