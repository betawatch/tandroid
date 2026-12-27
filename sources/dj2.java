// default package

import java.util.Iterator;
import java.util.List;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class dj2 implements ResultCallback {
    public final /* synthetic */ vsd a;
    public final /* synthetic */ bo1 b;

    public dj2(vsd vsdVar, bo1 bo1Var) {
        this.a = vsdVar;
        this.b = bo1Var;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onComplete(Object obj) {
        bo1 bo1Var;
        b64 b64Var;
        Iterator it = ((List) obj).iterator();
        do {
            boolean hasNext = it.hasNext();
            bo1Var = this.b;
            if (!hasNext) {
                bo1Var.onComplete(null);
                return;
            }
            b64Var = (b64) it.next();
        } while (!this.a.equals(b64Var.c));
        b64Var.l();
        bo1Var.onComplete(b64Var);
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(TLRPC.TL_error tL_error) {
        this.b.onComplete(null);
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(Throwable th) {
    }
}
