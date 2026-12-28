// default package

import android.view.View;
import java.util.List;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p9a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r9a b;
    public final /* synthetic */ Integer c;

    public /* synthetic */ p9a(r9a r9aVar, Integer num, byte b) {
        this.a = b;
        this.b = r9aVar;
        this.c = num;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        r9a r9aVar = this.b;
        switch (b) {
            case 0:
                r9aVar.d(this.c);
                break;
            default:
                Integer num = this.c;
                if (num != null) {
                    try {
                        r9aVar.T.performHapticFeedback(0, 1);
                    } catch (Exception unused) {
                    }
                    l8a l8aVar = (l8a) r9aVar;
                    v9a v9aVar = l8aVar.W.e;
                    List list = v9a.e2;
                    v9aVar.j();
                    TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
                    View view = l8aVar.U;
                    long j = ((f9a) view).e.documentId;
                    tL_emojiStatus.document_id = j;
                    v9aVar.n(view, Long.valueOf(j), ((f9a) l8aVar.U).e.document, l8aVar.V, num);
                    if (l8aVar.V == null) {
                        sy6.e0(v9aVar.c0).G1(tL_emojiStatus);
                        break;
                    }
                }
                break;
        }
    }
}
