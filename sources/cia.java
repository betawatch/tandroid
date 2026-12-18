// default package

import android.view.View;
import java.util.List;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cia implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eia b;
    public final /* synthetic */ Integer c;

    public /* synthetic */ cia(eia eiaVar, Integer num, byte b) {
        this.a = b;
        this.b = eiaVar;
        this.c = num;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        eia eiaVar = this.b;
        switch (b) {
            case 0:
                eiaVar.d(this.c);
                break;
            default:
                Integer num = this.c;
                if (num != null) {
                    try {
                        eiaVar.T.performHapticFeedback(0, 1);
                    } catch (Exception unused) {
                    }
                    xga xgaVar = (xga) eiaVar;
                    iia iiaVar = xgaVar.W.e;
                    List list = iia.e2;
                    iiaVar.j();
                    TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
                    View view = xgaVar.U;
                    long j = ((rha) view).e.documentId;
                    tL_emojiStatus.document_id = j;
                    iiaVar.n(view, Long.valueOf(j), ((rha) xgaVar.U).e.document, xgaVar.V, num);
                    if (xgaVar.V == null) {
                        l47.d0(iiaVar.c0).F1(tL_emojiStatus);
                        break;
                    }
                }
                break;
        }
    }
}
