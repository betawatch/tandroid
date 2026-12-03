// default package

import java.util.Iterator;
import java.util.List;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class pg2 implements ResultCallback {
    public final /* synthetic */ zub a;
    public final /* synthetic */ gm1 b;

    public pg2(zub zubVar, gm1 gm1Var) {
        this.a = zubVar;
        this.b = gm1Var;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onComplete(Object obj) {
        gm1 gm1Var;
        i14 i14Var;
        Iterator it = ((List) obj).iterator();
        do {
            boolean hasNext = it.hasNext();
            gm1Var = this.b;
            if (!hasNext) {
                gm1Var.onComplete(null);
                return;
            }
            i14Var = (i14) it.next();
        } while (!this.a.equals(i14Var.c));
        i14Var.k();
        gm1Var.onComplete(i14Var);
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(TLRPC.TL_error tL_error) {
        this.b.onComplete(null);
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(Throwable th) {
    }
}
