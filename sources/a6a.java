// default package

import android.view.View;
import java.util.List;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a6a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d6a b;
    public final /* synthetic */ Integer c;

    public /* synthetic */ a6a(d6a d6aVar, Integer num, byte b) {
        this.a = b;
        this.b = d6aVar;
        this.c = num;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        d6a d6aVar = this.b;
        switch (b) {
            case 0:
                d6aVar.d(this.c);
                break;
            default:
                Integer num = this.c;
                if (num != null) {
                    try {
                        d6aVar.Q.performHapticFeedback(0, 1);
                    } catch (Exception unused) {
                    }
                    w4a w4aVar = (w4a) d6aVar;
                    h6a h6aVar = w4aVar.T.e;
                    List list = h6a.b2;
                    h6aVar.k();
                    TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
                    View view = w4aVar.R;
                    long j = ((q5a) view).e.documentId;
                    tL_emojiStatus.document_id = j;
                    h6aVar.o(view, Long.valueOf(j), ((q5a) w4aVar.R).e.document, w4aVar.S, num);
                    if (w4aVar.S == null) {
                        ov6.d0(h6aVar.W).F1(tL_emojiStatus);
                        break;
                    }
                }
                break;
        }
    }
}
