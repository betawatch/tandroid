// default package

import java.util.Iterator;
import java.util.List;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class og2 implements ResultCallback {
    public final /* synthetic */ zub a;
    public final /* synthetic */ fm1 b;

    public og2(zub zubVar, fm1 fm1Var) {
        this.a = zubVar;
        this.b = fm1Var;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onComplete(Object obj) {
        fm1 fm1Var;
        h14 h14Var;
        Iterator it = ((List) obj).iterator();
        do {
            boolean hasNext = it.hasNext();
            fm1Var = this.b;
            if (!hasNext) {
                fm1Var.onComplete(null);
                return;
            }
            h14Var = (h14) it.next();
        } while (!this.a.equals(h14Var.c));
        h14Var.k();
        fm1Var.onComplete(h14Var);
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(TLRPC.TL_error tL_error) {
        this.b.onComplete(null);
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(Throwable th) {
    }
}
