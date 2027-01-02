// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class q4a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u6a b;
    public final /* synthetic */ i5d c;

    public /* synthetic */ q4a(u6a u6aVar, i5d i5dVar, byte b) {
        this.a = b;
        this.b = u6aVar;
        this.c = i5dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        i5d i5dVar = this.c;
        u6a u6aVar = this.b;
        switch (b) {
            case 0:
                u6aVar.getMessagesController().a4(i5dVar.pts, i5dVar.pts_count, i5dVar.message.peer_id.channel_id);
                break;
            default:
                u6aVar.getMessagesController().a4(i5dVar.pts, i5dVar.pts_count, i5dVar.message.peer_id.channel_id);
                break;
        }
    }
}
