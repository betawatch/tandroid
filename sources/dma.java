// default package

import org.telegram.tgnet.tl.TL_update;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class dma implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ noa b;
    public final /* synthetic */ TL_update.TL_updateNewMessage c;

    public /* synthetic */ dma(noa noaVar, TL_update.TL_updateNewMessage tL_updateNewMessage, byte b) {
        this.a = b;
        this.b = noaVar;
        this.c = tL_updateNewMessage;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TL_update.TL_updateNewMessage tL_updateNewMessage = this.c;
        noa noaVar = this.b;
        switch (b) {
            case 0:
                noaVar.getMessagesController().X3(tL_updateNewMessage.pts, -1, tL_updateNewMessage.pts_count);
                break;
            case 1:
                noaVar.getMessagesController().X3(tL_updateNewMessage.pts, -1, tL_updateNewMessage.pts_count);
                break;
            default:
                noaVar.getMessagesController().X3(tL_updateNewMessage.pts, -1, tL_updateNewMessage.pts_count);
                break;
        }
    }
}
