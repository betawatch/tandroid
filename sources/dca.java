// default package

import android.view.View;
import java.util.List;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dca implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fca b;
    public final /* synthetic */ Integer c;

    public /* synthetic */ dca(fca fcaVar, Integer num, byte b) {
        this.a = b;
        this.b = fcaVar;
        this.c = num;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fca fcaVar = this.b;
        switch (b) {
            case 0:
                fcaVar.d(this.c);
                break;
            default:
                Integer num = this.c;
                if (num != null) {
                    try {
                        fcaVar.Q.performHapticFeedback(0, 1);
                    } catch (Exception unused) {
                    }
                    yaa yaaVar = (yaa) fcaVar;
                    jca jcaVar = yaaVar.T.e;
                    List list = jca.b2;
                    jcaVar.j();
                    TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
                    View view = yaaVar.R;
                    long j = ((sba) view).e.documentId;
                    tL_emojiStatus.document_id = j;
                    jcaVar.n(view, Long.valueOf(j), ((sba) yaaVar.R).e.document, yaaVar.S, num);
                    if (yaaVar.S == null) {
                        uz6.e0(jcaVar.W).G1(tL_emojiStatus);
                        break;
                    }
                }
                break;
        }
    }
}
