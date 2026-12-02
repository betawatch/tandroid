// default package

import android.view.View;
import java.util.List;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r6a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u6a b;
    public final /* synthetic */ Integer c;

    public /* synthetic */ r6a(u6a u6aVar, Integer num, byte b) {
        this.a = b;
        this.b = u6aVar;
        this.c = num;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        u6a u6aVar = this.b;
        switch (b) {
            case 0:
                u6aVar.d(this.c);
                break;
            default:
                Integer num = this.c;
                if (num != null) {
                    try {
                        u6aVar.Q.performHapticFeedback(0, 1);
                    } catch (Exception unused) {
                    }
                    n5a n5aVar = (n5a) u6aVar;
                    y6a y6aVar = n5aVar.T.e;
                    List list = y6a.b2;
                    y6aVar.k();
                    TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
                    View view = n5aVar.R;
                    long j = ((h6a) view).e.documentId;
                    tL_emojiStatus.document_id = j;
                    y6aVar.o(view, Long.valueOf(j), ((h6a) n5aVar.R).e.document, n5aVar.S, num);
                    if (n5aVar.S == null) {
                        hw6.d0(y6aVar.W).F1(tL_emojiStatus);
                        break;
                    }
                }
                break;
        }
    }
}
