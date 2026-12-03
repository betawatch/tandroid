// default package

import org.telegram.tgnet.tl.TL_update;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class raa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cda b;
    public final /* synthetic */ TL_update.TL_updateNewMessage c;

    public /* synthetic */ raa(cda cdaVar, TL_update.TL_updateNewMessage tL_updateNewMessage, byte b) {
        this.a = b;
        this.b = cdaVar;
        this.c = tL_updateNewMessage;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TL_update.TL_updateNewMessage tL_updateNewMessage = this.c;
        cda cdaVar = this.b;
        switch (b) {
            case 0:
                cdaVar.getMessagesController().V3(tL_updateNewMessage.pts, -1, tL_updateNewMessage.pts_count);
                break;
            case 1:
                cdaVar.getMessagesController().V3(tL_updateNewMessage.pts, -1, tL_updateNewMessage.pts_count);
                break;
            default:
                cdaVar.getMessagesController().V3(tL_updateNewMessage.pts, -1, tL_updateNewMessage.pts_count);
                break;
        }
    }
}
