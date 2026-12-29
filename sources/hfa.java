// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class hfa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oha b;
    public final /* synthetic */ wyc c;

    public /* synthetic */ hfa(oha ohaVar, wyc wycVar, byte b) {
        this.a = b;
        this.b = ohaVar;
        this.c = wycVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wyc wycVar = this.c;
        oha ohaVar = this.b;
        switch (b) {
            case 0:
                ohaVar.getMessagesController().a4(wycVar.pts, wycVar.pts_count, wycVar.message.peer_id.channel_id);
                break;
            default:
                ohaVar.getMessagesController().a4(wycVar.pts, wycVar.pts_count, wycVar.message.peer_id.channel_id);
                break;
        }
    }
}
