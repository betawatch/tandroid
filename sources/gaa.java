// default package

import android.view.View;
import java.util.List;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gaa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jaa b;
    public final /* synthetic */ Integer c;

    public /* synthetic */ gaa(jaa jaaVar, Integer num, byte b) {
        this.a = b;
        this.b = jaaVar;
        this.c = num;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jaa jaaVar = this.b;
        switch (b) {
            case 0:
                jaaVar.d(this.c);
                break;
            default:
                Integer num = this.c;
                if (num != null) {
                    try {
                        jaaVar.Q.performHapticFeedback(0, 1);
                    } catch (Exception unused) {
                    }
                    b9a b9aVar = (b9a) jaaVar;
                    naa naaVar = b9aVar.T.e;
                    List list = naa.b2;
                    naaVar.k();
                    TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
                    View view = b9aVar.R;
                    long j = ((v9a) view).e.documentId;
                    tL_emojiStatus.document_id = j;
                    naaVar.o(view, Long.valueOf(j), ((v9a) b9aVar.R).e.document, b9aVar.S, num);
                    if (b9aVar.S == null) {
                        qy6.d0(naaVar.W).F1(tL_emojiStatus);
                        break;
                    }
                }
                break;
        }
    }
}
