// default package

import java.util.Iterator;
import java.util.List;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class qg2 implements ResultCallback {
    public final /* synthetic */ hke a;
    public final /* synthetic */ qm1 b;

    public qg2(hke hkeVar, qm1 qm1Var) {
        this.a = hkeVar;
        this.b = qm1Var;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onComplete(Object obj) {
        qm1 qm1Var;
        x24 x24Var;
        Iterator it = ((List) obj).iterator();
        do {
            boolean hasNext = it.hasNext();
            qm1Var = this.b;
            if (!hasNext) {
                qm1Var.onComplete(null);
                return;
            }
            x24Var = (x24) it.next();
        } while (!this.a.equals(x24Var.c));
        x24Var.l();
        qm1Var.onComplete(x24Var);
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(TLRPC.TL_error tL_error) {
        this.b.onComplete(null);
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(Throwable th) {
    }
}
