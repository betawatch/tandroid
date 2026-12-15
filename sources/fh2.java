// default package

import java.util.Iterator;
import java.util.List;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class fh2 implements ResultCallback {
    public final /* synthetic */ czb a;
    public final /* synthetic */ om1 b;

    public fh2(czb czbVar, om1 om1Var) {
        this.a = czbVar;
        this.b = om1Var;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onComplete(Object obj) {
        om1 om1Var;
        c24 c24Var;
        Iterator it = ((List) obj).iterator();
        do {
            boolean hasNext = it.hasNext();
            om1Var = this.b;
            if (!hasNext) {
                om1Var.onComplete(null);
                return;
            }
            c24Var = (c24) it.next();
        } while (!this.a.equals(c24Var.c));
        c24Var.k();
        om1Var.onComplete(c24Var);
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(TLRPC.TL_error tL_error) {
        this.b.onComplete(null);
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(Throwable th) {
    }
}
