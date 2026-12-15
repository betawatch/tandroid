// default package

import android.view.View;
import java.util.List;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class faa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iaa b;
    public final /* synthetic */ Integer c;

    public /* synthetic */ faa(iaa iaaVar, Integer num, byte b) {
        this.a = b;
        this.b = iaaVar;
        this.c = num;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        iaa iaaVar = this.b;
        switch (b) {
            case 0:
                iaaVar.d(this.c);
                break;
            default:
                Integer num = this.c;
                if (num != null) {
                    try {
                        iaaVar.Q.performHapticFeedback(0, 1);
                    } catch (Exception unused) {
                    }
                    a9a a9aVar = (a9a) iaaVar;
                    maa maaVar = a9aVar.T.e;
                    List list = maa.b2;
                    maaVar.k();
                    TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
                    View view = a9aVar.R;
                    long j = ((u9a) view).e.documentId;
                    tL_emojiStatus.document_id = j;
                    maaVar.o(view, Long.valueOf(j), ((u9a) a9aVar.R).e.document, a9aVar.S, num);
                    if (a9aVar.S == null) {
                        py6.d0(maaVar.W).F1(tL_emojiStatus);
                        break;
                    }
                }
                break;
        }
    }
}
