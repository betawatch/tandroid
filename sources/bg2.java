// default package

import java.util.Iterator;
import java.util.List;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class bg2 implements ResultCallback {
    public final /* synthetic */ hub a;
    public final /* synthetic */ sl1 b;

    public bg2(hub hubVar, sl1 sl1Var) {
        this.a = hubVar;
        this.b = sl1Var;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onComplete(Object obj) {
        sl1 sl1Var;
        m04 m04Var;
        Iterator it = ((List) obj).iterator();
        do {
            boolean hasNext = it.hasNext();
            sl1Var = this.b;
            if (!hasNext) {
                sl1Var.onComplete(null);
                return;
            }
            m04Var = (m04) it.next();
        } while (!this.a.equals(m04Var.c));
        m04Var.k();
        sl1Var.onComplete(m04Var);
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(TLRPC.TL_error tL_error) {
        this.b.onComplete(null);
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(Throwable th) {
    }
}
