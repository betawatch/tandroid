// default package

import org.telegram.tgnet.tl.TL_update;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final /* synthetic */ class saa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dda b;
    public final /* synthetic */ TL_update.TL_updateNewMessage c;

    public /* synthetic */ saa(dda ddaVar, TL_update.TL_updateNewMessage tL_updateNewMessage, byte b) {
        this.a = b;
        this.b = ddaVar;
        this.c = tL_updateNewMessage;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TL_update.TL_updateNewMessage tL_updateNewMessage = this.c;
        dda ddaVar = this.b;
        switch (b) {
            case 0:
                ddaVar.getMessagesController().V3(tL_updateNewMessage.pts, -1, tL_updateNewMessage.pts_count);
                break;
            case 1:
                ddaVar.getMessagesController().V3(tL_updateNewMessage.pts, -1, tL_updateNewMessage.pts_count);
                break;
            default:
                ddaVar.getMessagesController().V3(tL_updateNewMessage.pts, -1, tL_updateNewMessage.pts_count);
                break;
        }
    }
}
