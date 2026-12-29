// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class rwe implements RequestDelegate {
    public final /* synthetic */ long a;
    public final /* synthetic */ int b;
    public final /* synthetic */ wwe c;

    public rwe(wwe wweVar, long j, int i) {
        this.c = wweVar;
        this.a = j;
        this.b = i;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error == null) {
            qcd qcdVar = (qcd) tLObject;
            wwe wweVar = this.c;
            mk7 messagesController = wweVar.getMessagesController();
            int i = qcdVar.pts;
            int i2 = qcdVar.pts_count;
            long j = this.a;
            messagesController.a4(i, i2, j);
            int i3 = qcdVar.offset;
            if (i3 > 0) {
                wweVar.d(this.b, i3, j);
            }
        }
    }
}
