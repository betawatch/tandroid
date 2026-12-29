// default package

import java.util.Iterator;
import java.util.List;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class rg2 implements ResultCallback {
    public final /* synthetic */ fne a;
    public final /* synthetic */ rm1 b;

    public rg2(fne fneVar, rm1 rm1Var) {
        this.a = fneVar;
        this.b = rm1Var;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onComplete(Object obj) {
        rm1 rm1Var;
        y24 y24Var;
        Iterator it = ((List) obj).iterator();
        do {
            boolean hasNext = it.hasNext();
            rm1Var = this.b;
            if (!hasNext) {
                rm1Var.onComplete(null);
                return;
            }
            y24Var = (y24) it.next();
        } while (!this.a.equals(y24Var.c));
        y24Var.l();
        rm1Var.onComplete(y24Var);
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(TLRPC.TL_error tL_error) {
        this.b.onComplete(null);
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(Throwable th) {
    }
}
