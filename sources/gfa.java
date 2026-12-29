// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class gfa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oha b;
    public final /* synthetic */ zyc c;

    public /* synthetic */ gfa(oha ohaVar, zyc zycVar, byte b) {
        this.a = b;
        this.b = ohaVar;
        this.c = zycVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zyc zycVar = this.c;
        oha ohaVar = this.b;
        switch (b) {
            case 0:
                ohaVar.getMessagesController().b4(zycVar.pts, -1, zycVar.pts_count);
                break;
            case 1:
                ohaVar.getMessagesController().b4(zycVar.pts, -1, zycVar.pts_count);
                break;
            default:
                ohaVar.getMessagesController().b4(zycVar.pts, -1, zycVar.pts_count);
                break;
        }
    }
}
