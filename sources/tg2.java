// default package

import java.util.Iterator;
import java.util.List;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class tg2 implements ResultCallback {
    public final /* synthetic */ vwb a;
    public final /* synthetic */ nm1 b;

    public tg2(vwb vwbVar, nm1 nm1Var) {
        this.a = vwbVar;
        this.b = nm1Var;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onComplete(Object obj) {
        nm1 nm1Var;
        m14 m14Var;
        Iterator it = ((List) obj).iterator();
        do {
            boolean hasNext = it.hasNext();
            nm1Var = this.b;
            if (!hasNext) {
                nm1Var.onComplete(null);
                return;
            }
            m14Var = (m14) it.next();
        } while (!this.a.equals(m14Var.c));
        m14Var.k();
        nm1Var.onComplete(m14Var);
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(TLRPC.TL_error tL_error) {
        this.b.onComplete(null);
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(Throwable th) {
    }
}
