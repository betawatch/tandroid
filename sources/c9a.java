// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class c9a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hba b;
    public final /* synthetic */ e5d c;

    public /* synthetic */ c9a(hba hbaVar, e5d e5dVar, byte b) {
        this.a = b;
        this.b = hbaVar;
        this.c = e5dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e5d e5dVar = this.c;
        hba hbaVar = this.b;
        switch (b) {
            case 0:
                hbaVar.getMessagesController().a4(e5dVar.pts, e5dVar.pts_count, e5dVar.message.peer_id.channel_id);
                break;
            default:
                hbaVar.getMessagesController().a4(e5dVar.pts, e5dVar.pts_count, e5dVar.message.peer_id.channel_id);
                break;
        }
    }
}
