// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ote implements RequestDelegate {
    public final /* synthetic */ long a;
    public final /* synthetic */ int b;
    public final /* synthetic */ tte c;

    public ote(tte tteVar, long j, int i) {
        this.c = tteVar;
        this.a = j;
        this.b = i;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error == null) {
            w9d w9dVar = (w9d) tLObject;
            tte tteVar = this.c;
            gj7 messagesController = tteVar.getMessagesController();
            int i = w9dVar.pts;
            int i2 = w9dVar.pts_count;
            long j = this.a;
            messagesController.c4(i, i2, j);
            int i3 = w9dVar.offset;
            if (i3 > 0) {
                tteVar.d(this.b, i3, j);
            }
        }
    }
}
