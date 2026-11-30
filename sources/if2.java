// default package

import java.util.Iterator;
import java.util.List;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class if2 implements ResultCallback {
    public final /* synthetic */ atb a;
    public final /* synthetic */ gl1 b;

    public if2(atb atbVar, gl1 gl1Var) {
        this.a = atbVar;
        this.b = gl1Var;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onComplete(Object obj) {
        gl1 gl1Var;
        qz3 qz3Var;
        Iterator it = ((List) obj).iterator();
        do {
            boolean hasNext = it.hasNext();
            gl1Var = this.b;
            if (!hasNext) {
                gl1Var.onComplete(null);
                return;
            }
            qz3Var = (qz3) it.next();
        } while (!this.a.equals(qz3Var.c));
        qz3Var.k();
        gl1Var.onComplete(qz3Var);
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(TLRPC.TL_error tL_error) {
        this.b.onComplete(null);
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(Throwable th) {
    }
}
