// default package

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class of0 extends b86 {
    public static final /* synthetic */ long n = cz.a.objectFieldOffset(of0.class.getDeclaredField("_disposer$volatile"));
    private volatile /* synthetic */ Object _disposer$volatile;
    public final sd1 e;
    public tv3 f;
    public final /* synthetic */ qf0 h;

    public of0(qf0 qf0Var, sd1 sd1Var) {
        this.h = qf0Var;
        this.e = sd1Var;
    }

    @Override // b86
    public final void l(Throwable th) {
        sd1 sd1Var = this.e;
        if (th != null) {
            cy2 E = sd1Var.E(new iu2(th, false), null);
            if (E != null) {
                sd1Var.e(E);
                pf0 pf0Var = (pf0) cz.a.getObjectVolatile(this, n);
                if (pf0Var != null) {
                    pf0Var.b();
                    return;
                }
                return;
            }
            return;
        }
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = qf0.b;
        qf0 qf0Var = this.h;
        if (atomicIntegerFieldUpdater.decrementAndGet(qf0Var) == 0) {
            wj3[] wj3VarArr = qf0Var.a;
            ArrayList arrayList = new ArrayList(wj3VarArr.length);
            for (wj3 wj3Var : wj3VarArr) {
                arrayList.add(wj3Var.getCompleted());
            }
            sd1Var.resumeWith(arrayList);
        }
    }
}
