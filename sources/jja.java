// default package

import android.view.View;
import java.util.List;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jja implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lja b;
    public final /* synthetic */ Integer c;

    public /* synthetic */ jja(lja ljaVar, Integer num, byte b) {
        this.a = b;
        this.b = ljaVar;
        this.c = num;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        lja ljaVar = this.b;
        switch (b) {
            case 0:
                ljaVar.d(this.c);
                break;
            default:
                Integer num = this.c;
                if (num != null) {
                    try {
                        ljaVar.T.performHapticFeedback(0, 1);
                    } catch (Exception unused) {
                    }
                    fia fiaVar = (fia) ljaVar;
                    pja pjaVar = fiaVar.W.e;
                    List list = pja.e2;
                    pjaVar.j();
                    TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
                    View view = fiaVar.U;
                    long j = ((zia) view).e.documentId;
                    tL_emojiStatus.document_id = j;
                    pjaVar.n(view, Long.valueOf(j), ((zia) fiaVar.U).e.document, fiaVar.V, num);
                    if (fiaVar.V == null) {
                        q57.e0(pjaVar.c0).G1(tL_emojiStatus);
                        break;
                    }
                }
                break;
        }
    }
}
