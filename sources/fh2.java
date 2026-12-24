// default package

import java.util.Iterator;
import java.util.List;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class fh2 implements ResultCallback {
    public final /* synthetic */ w1c a;
    public final /* synthetic */ km1 b;

    public fh2(w1c w1cVar, km1 km1Var) {
        this.a = w1cVar;
        this.b = km1Var;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onComplete(Object obj) {
        km1 km1Var;
        e24 e24Var;
        Iterator it = ((List) obj).iterator();
        do {
            boolean hasNext = it.hasNext();
            km1Var = this.b;
            if (!hasNext) {
                km1Var.onComplete(null);
                return;
            }
            e24Var = (e24) it.next();
        } while (!this.a.equals(e24Var.c));
        e24Var.k();
        km1Var.onComplete(e24Var);
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(TLRPC.TL_error tL_error) {
        this.b.onComplete(null);
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(Throwable th) {
    }
}
