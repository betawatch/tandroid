// default package

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class of0 extends d86 {
    public static final /* synthetic */ long n = cz.a.objectFieldOffset(of0.class.getDeclaredField("_disposer$volatile"));
    private volatile /* synthetic */ Object _disposer$volatile;
    public final td1 e;
    public uv3 f;
    public final /* synthetic */ qf0 h;

    public of0(qf0 qf0Var, td1 td1Var) {
        this.h = qf0Var;
        this.e = td1Var;
    }

    @Override // d86
    public final void l(Throwable th) {
        td1 td1Var = this.e;
        if (th != null) {
            dy2 E = td1Var.E(new ju2(th, false), null);
            if (E != null) {
                td1Var.e(E);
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
            xj3[] xj3VarArr = qf0Var.a;
            ArrayList arrayList = new ArrayList(xj3VarArr.length);
            for (xj3 xj3Var : xj3VarArr) {
                arrayList.add(xj3Var.getCompleted());
            }
            td1Var.resumeWith(arrayList);
        }
    }
}
