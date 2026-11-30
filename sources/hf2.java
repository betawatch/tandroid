// default package

import java.util.Iterator;
import java.util.List;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class hf2 implements ResultCallback {
    public final /* synthetic */ srb a;
    public final /* synthetic */ gl1 b;

    public hf2(srb srbVar, gl1 gl1Var) {
        this.a = srbVar;
        this.b = gl1Var;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onComplete(Object obj) {
        gl1 gl1Var;
        nz3 nz3Var;
        Iterator it = ((List) obj).iterator();
        do {
            boolean hasNext = it.hasNext();
            gl1Var = this.b;
            if (!hasNext) {
                gl1Var.onComplete(null);
                return;
            }
            nz3Var = (nz3) it.next();
        } while (!this.a.equals(nz3Var.c));
        nz3Var.k();
        gl1Var.onComplete(nz3Var);
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(TLRPC.TL_error tL_error) {
        this.b.onComplete(null);
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(Throwable th) {
    }
}
