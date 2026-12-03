// default package

import java.util.Iterator;
import java.util.List;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class og2 implements ResultCallback {
    public final /* synthetic */ avb a;
    public final /* synthetic */ fm1 b;

    public og2(avb avbVar, fm1 fm1Var) {
        this.a = avbVar;
        this.b = fm1Var;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onComplete(Object obj) {
        fm1 fm1Var;
        h14 h14Var;
        Iterator it = ((List) obj).iterator();
        do {
            boolean hasNext = it.hasNext();
            fm1Var = this.b;
            if (!hasNext) {
                fm1Var.onComplete(null);
                return;
            }
            h14Var = (h14) it.next();
        } while (!this.a.equals(h14Var.c));
        h14Var.k();
        fm1Var.onComplete(h14Var);
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(TLRPC.TL_error tL_error) {
        this.b.onComplete(null);
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(Throwable th) {
    }
}
