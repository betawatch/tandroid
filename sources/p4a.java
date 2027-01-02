// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class p4a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u6a b;
    public final /* synthetic */ l5d c;

    public /* synthetic */ p4a(u6a u6aVar, l5d l5dVar, byte b) {
        this.a = b;
        this.b = u6aVar;
        this.c = l5dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        l5d l5dVar = this.c;
        u6a u6aVar = this.b;
        switch (b) {
            case 0:
                u6aVar.getMessagesController().b4(l5dVar.pts, -1, l5dVar.pts_count);
                break;
            case 1:
                u6aVar.getMessagesController().b4(l5dVar.pts, -1, l5dVar.pts_count);
                break;
            default:
                u6aVar.getMessagesController().b4(l5dVar.pts, -1, l5dVar.pts_count);
                break;
        }
    }
}
