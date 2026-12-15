// default package

import java.util.Iterator;
import java.util.List;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class fh2 implements ResultCallback {
    public final /* synthetic */ jzb a;
    public final /* synthetic */ om1 b;

    public fh2(jzb jzbVar, om1 om1Var) {
        this.a = jzbVar;
        this.b = om1Var;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onComplete(Object obj) {
        om1 om1Var;
        e24 e24Var;
        Iterator it = ((List) obj).iterator();
        do {
            boolean hasNext = it.hasNext();
            om1Var = this.b;
            if (!hasNext) {
                om1Var.onComplete(null);
                return;
            }
            e24Var = (e24) it.next();
        } while (!this.a.equals(e24Var.c));
        e24Var.k();
        om1Var.onComplete(e24Var);
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(TLRPC.TL_error tL_error) {
        this.b.onComplete(null);
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(Throwable th) {
    }
}
