// default package

import android.view.View;
import java.util.List;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jia implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lia b;
    public final /* synthetic */ Integer c;

    public /* synthetic */ jia(lia liaVar, Integer num, byte b) {
        this.a = b;
        this.b = liaVar;
        this.c = num;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        lia liaVar = this.b;
        switch (b) {
            case 0:
                liaVar.d(this.c);
                break;
            default:
                Integer num = this.c;
                if (num != null) {
                    try {
                        liaVar.T.performHapticFeedback(0, 1);
                    } catch (Exception unused) {
                    }
                    fha fhaVar = (fha) liaVar;
                    pia piaVar = fhaVar.W.e;
                    List list = pia.e2;
                    piaVar.j();
                    TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
                    View view = fhaVar.U;
                    long j = ((zha) view).e.documentId;
                    tL_emojiStatus.document_id = j;
                    piaVar.n(view, Long.valueOf(j), ((zha) fhaVar.U).e.document, fhaVar.V, num);
                    if (fhaVar.V == null) {
                        c57.e0(piaVar.c0).G1(tL_emojiStatus);
                        break;
                    }
                }
                break;
        }
    }
}
