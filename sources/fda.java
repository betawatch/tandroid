// default package

import org.telegram.tgnet.tl.TL_update;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class fda implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qfa b;
    public final /* synthetic */ TL_update.TL_updateNewMessage c;

    public /* synthetic */ fda(qfa qfaVar, TL_update.TL_updateNewMessage tL_updateNewMessage, byte b) {
        this.a = b;
        this.b = qfaVar;
        this.c = tL_updateNewMessage;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TL_update.TL_updateNewMessage tL_updateNewMessage = this.c;
        qfa qfaVar = this.b;
        switch (b) {
            case 0:
                qfaVar.getMessagesController().X3(tL_updateNewMessage.pts, -1, tL_updateNewMessage.pts_count);
                break;
            case 1:
                qfaVar.getMessagesController().X3(tL_updateNewMessage.pts, -1, tL_updateNewMessage.pts_count);
                break;
            default:
                qfaVar.getMessagesController().X3(tL_updateNewMessage.pts, -1, tL_updateNewMessage.pts_count);
                break;
        }
    }
}
