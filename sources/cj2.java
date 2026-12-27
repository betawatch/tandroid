// default package

import java.util.Iterator;
import java.util.List;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class cj2 implements ResultCallback {
    public final /* synthetic */ mrd a;
    public final /* synthetic */ ao1 b;

    public cj2(mrd mrdVar, ao1 ao1Var) {
        this.a = mrdVar;
        this.b = ao1Var;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onComplete(Object obj) {
        ao1 ao1Var;
        a64 a64Var;
        Iterator it = ((List) obj).iterator();
        do {
            boolean hasNext = it.hasNext();
            ao1Var = this.b;
            if (!hasNext) {
                ao1Var.onComplete(null);
                return;
            }
            a64Var = (a64) it.next();
        } while (!this.a.equals(a64Var.c));
        a64Var.l();
        ao1Var.onComplete(a64Var);
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(TLRPC.TL_error tL_error) {
        this.b.onComplete(null);
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(Throwable th) {
    }
}
