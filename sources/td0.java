// default package

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class td0 extends ez5 {
    public static final /* synthetic */ long n = qx.a.objectFieldOffset(td0.class.getDeclaredField("_disposer$volatile"));
    private volatile /* synthetic */ Object _disposer$volatile;
    public final vb1 e;
    public fr3 f;
    public final /* synthetic */ vd0 h;

    public td0(vd0 vd0Var, vb1 vb1Var) {
        this.h = vd0Var;
        this.e = vb1Var;
    }

    @Override // ez5
    public final void l(Throwable th) {
        vb1 vb1Var = this.e;
        if (th != null) {
            hu5 E = vb1Var.E(new or2(th, false), null);
            if (E != null) {
                vb1Var.e(E);
                ud0 ud0Var = (ud0) qx.a.getObjectVolatile(this, n);
                if (ud0Var != null) {
                    ud0Var.b();
                    return;
                }
                return;
            }
            return;
        }
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = vd0.b;
        vd0 vd0Var = this.h;
        if (atomicIntegerFieldUpdater.decrementAndGet(vd0Var) == 0) {
            rf3[] rf3VarArr = vd0Var.a;
            ArrayList arrayList = new ArrayList(rf3VarArr.length);
            for (rf3 rf3Var : rf3VarArr) {
                arrayList.add(rf3Var.getCompleted());
            }
            vb1Var.resumeWith(arrayList);
        }
    }
}
