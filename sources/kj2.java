// default package

import java.util.Iterator;
import java.util.List;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class kj2 implements ResultCallback {
    public final /* synthetic */ k8c a;
    public final /* synthetic */ fo1 b;

    public kj2(k8c k8cVar, fo1 fo1Var) {
        this.a = k8cVar;
        this.b = fo1Var;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onComplete(Object obj) {
        fo1 fo1Var;
        f64 f64Var;
        Iterator it = ((List) obj).iterator();
        do {
            boolean hasNext = it.hasNext();
            fo1Var = this.b;
            if (!hasNext) {
                fo1Var.onComplete(null);
                return;
            }
            f64Var = (f64) it.next();
        } while (!this.a.equals(f64Var.c));
        f64Var.l();
        fo1Var.onComplete(f64Var);
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(TLRPC.TL_error tL_error) {
        this.b.onComplete(null);
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(Throwable th) {
    }
}
