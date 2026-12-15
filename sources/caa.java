// default package

import android.view.View;
import java.util.List;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class caa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ faa b;
    public final /* synthetic */ Integer c;

    public /* synthetic */ caa(faa faaVar, Integer num, byte b) {
        this.a = b;
        this.b = faaVar;
        this.c = num;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        faa faaVar = this.b;
        switch (b) {
            case 0:
                faaVar.d(this.c);
                break;
            default:
                Integer num = this.c;
                if (num != null) {
                    try {
                        faaVar.Q.performHapticFeedback(0, 1);
                    } catch (Exception unused) {
                    }
                    x8a x8aVar = (x8a) faaVar;
                    jaa jaaVar = x8aVar.T.e;
                    List list = jaa.b2;
                    jaaVar.k();
                    TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
                    View view = x8aVar.R;
                    long j = ((r9a) view).e.documentId;
                    tL_emojiStatus.document_id = j;
                    jaaVar.o(view, Long.valueOf(j), ((r9a) x8aVar.R).e.document, x8aVar.S, num);
                    if (x8aVar.S == null) {
                        my6.d0(jaaVar.W).F1(tL_emojiStatus);
                        break;
                    }
                }
                break;
        }
    }
}
