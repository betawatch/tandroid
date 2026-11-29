// default package

import java.util.Iterator;
import java.util.List;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class eg2 implements ResultCallback {
    public final /* synthetic */ fsb a;
    public final /* synthetic */ em1 b;

    public eg2(fsb fsbVar, em1 em1Var) {
        this.a = fsbVar;
        this.b = em1Var;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onComplete(Object obj) {
        em1 em1Var;
        j04 j04Var;
        Iterator it = ((List) obj).iterator();
        do {
            boolean hasNext = it.hasNext();
            em1Var = this.b;
            if (!hasNext) {
                em1Var.onComplete(null);
                return;
            }
            j04Var = (j04) it.next();
        } while (!this.a.equals(j04Var.c));
        j04Var.k();
        em1Var.onComplete(j04Var);
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(TLRPC.TL_error tL_error) {
        this.b.onComplete(null);
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(Throwable th) {
    }
}
