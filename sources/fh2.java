// default package

import java.util.Iterator;
import java.util.List;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class fh2 implements ResultCallback {
    public final /* synthetic */ lzb a;
    public final /* synthetic */ om1 b;

    public fh2(lzb lzbVar, om1 om1Var) {
        this.a = lzbVar;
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
