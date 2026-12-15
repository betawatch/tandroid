// default package

import java.util.Iterator;
import java.util.List;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class fh2 implements ResultCallback {
    public final /* synthetic */ nzb a;
    public final /* synthetic */ om1 b;

    public fh2(nzb nzbVar, om1 om1Var) {
        this.a = nzbVar;
        this.b = om1Var;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onComplete(Object obj) {
        om1 om1Var;
        f24 f24Var;
        Iterator it = ((List) obj).iterator();
        do {
            boolean hasNext = it.hasNext();
            om1Var = this.b;
            if (!hasNext) {
                om1Var.onComplete(null);
                return;
            }
            f24Var = (f24) it.next();
        } while (!this.a.equals(f24Var.c));
        f24Var.k();
        om1Var.onComplete(f24Var);
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(TLRPC.TL_error tL_error) {
        this.b.onComplete(null);
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(Throwable th) {
    }
}
