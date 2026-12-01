// default package

import java.util.Iterator;
import java.util.List;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class bg2 implements ResultCallback {
    public final /* synthetic */ fub a;
    public final /* synthetic */ sl1 b;

    public bg2(fub fubVar, sl1 sl1Var) {
        this.a = fubVar;
        this.b = sl1Var;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onComplete(Object obj) {
        sl1 sl1Var;
        n04 n04Var;
        Iterator it = ((List) obj).iterator();
        do {
            boolean hasNext = it.hasNext();
            sl1Var = this.b;
            if (!hasNext) {
                sl1Var.onComplete(null);
                return;
            }
            n04Var = (n04) it.next();
        } while (!this.a.equals(n04Var.c));
        n04Var.k();
        sl1Var.onComplete(n04Var);
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(TLRPC.TL_error tL_error) {
        this.b.onComplete(null);
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(Throwable th) {
    }
}
