// default package

import org.telegram.tgnet.tl.TL_update;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class lca implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vea b;
    public final /* synthetic */ TL_update.TL_updateNewMessage c;

    public /* synthetic */ lca(vea veaVar, TL_update.TL_updateNewMessage tL_updateNewMessage, byte b) {
        this.a = b;
        this.b = veaVar;
        this.c = tL_updateNewMessage;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TL_update.TL_updateNewMessage tL_updateNewMessage = this.c;
        vea veaVar = this.b;
        switch (b) {
            case 0:
                veaVar.getMessagesController().X3(tL_updateNewMessage.pts, -1, tL_updateNewMessage.pts_count);
                break;
            case 1:
                veaVar.getMessagesController().X3(tL_updateNewMessage.pts, -1, tL_updateNewMessage.pts_count);
                break;
            default:
                veaVar.getMessagesController().X3(tL_updateNewMessage.pts, -1, tL_updateNewMessage.pts_count);
                break;
        }
    }
}
