// default package

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class qe0 extends bz5 {
    public static final /* synthetic */ long n = jy.a.objectFieldOffset(qe0.class.getDeclaredField("_disposer$volatile"));
    private volatile /* synthetic */ Object _disposer$volatile;
    public final xb1 e;
    public er3 f;
    public final /* synthetic */ se0 h;

    public qe0(se0 se0Var, xb1 xb1Var) {
        this.h = se0Var;
        this.e = xb1Var;
    }

    @Override // bz5
    public final void l(Throwable th) {
        xb1 xb1Var = this.e;
        if (th != null) {
            xt2 E = xb1Var.E(new fq2(th, false), null);
            if (E != null) {
                xb1Var.e(E);
                re0 re0Var = (re0) jy.a.getObjectVolatile(this, n);
                if (re0Var != null) {
                    re0Var.b();
                    return;
                }
                return;
            }
            return;
        }
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = se0.b;
        se0 se0Var = this.h;
        if (atomicIntegerFieldUpdater.decrementAndGet(se0Var) == 0) {
            mf3[] mf3VarArr = se0Var.a;
            ArrayList arrayList = new ArrayList(mf3VarArr.length);
            for (mf3 mf3Var : mf3VarArr) {
                arrayList.add(mf3Var.getCompleted());
            }
            xb1Var.resumeWith(arrayList);
        }
    }
}
