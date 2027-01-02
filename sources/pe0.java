// default package

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class pe0 extends zw5 {
    public static final /* synthetic */ long n = iy.a.objectFieldOffset(pe0.class.getDeclaredField("_disposer$volatile"));
    private volatile /* synthetic */ Object _disposer$volatile;
    public final rb1 e;
    public vp3 f;
    public final /* synthetic */ re0 h;

    public pe0(re0 re0Var, rb1 rb1Var) {
        this.h = re0Var;
        this.e = rb1Var;
    }

    @Override // zw5
    public final void l(Throwable th) {
        rb1 rb1Var = this.e;
        if (th != null) {
            za4 E = rb1Var.E(new jp2(th, false), null);
            if (E != null) {
                rb1Var.e(E);
                qe0 qe0Var = (qe0) iy.a.getObjectVolatile(this, n);
                if (qe0Var != null) {
                    qe0Var.b();
                    return;
                }
                return;
            }
            return;
        }
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = re0.b;
        re0 re0Var = this.h;
        if (atomicIntegerFieldUpdater.decrementAndGet(re0Var) == 0) {
            ie3[] ie3VarArr = re0Var.a;
            ArrayList arrayList = new ArrayList(ie3VarArr.length);
            for (ie3 ie3Var : ie3VarArr) {
                arrayList.add(ie3Var.getCompleted());
            }
            rb1Var.resumeWith(arrayList);
        }
    }
}
