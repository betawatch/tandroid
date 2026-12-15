// default package

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class fe0 extends y16 {
    public static final /* synthetic */ long n = cy.a.objectFieldOffset(fe0.class.getDeclaredField("_disposer$volatile"));
    private volatile /* synthetic */ Object _disposer$volatile;
    public final jc1 e;
    public es3 f;
    public final /* synthetic */ he0 h;

    public fe0(he0 he0Var, jc1 jc1Var) {
        this.h = he0Var;
        this.e = jc1Var;
    }

    @Override // y16
    public final void l(Throwable th) {
        jc1 jc1Var = this.e;
        if (th != null) {
            bl9 E = jc1Var.E(new js2(th, false), null);
            if (E != null) {
                jc1Var.e(E);
                ge0 ge0Var = (ge0) cy.a.getObjectVolatile(this, n);
                if (ge0Var != null) {
                    ge0Var.b();
                    return;
                }
                return;
            }
            return;
        }
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = he0.b;
        he0 he0Var = this.h;
        if (atomicIntegerFieldUpdater.decrementAndGet(he0Var) == 0) {
            ng3[] ng3VarArr = he0Var.a;
            ArrayList arrayList = new ArrayList(ng3VarArr.length);
            for (ng3 ng3Var : ng3VarArr) {
                arrayList.add(ng3Var.getCompleted());
            }
            jc1Var.resumeWith(arrayList);
        }
    }
}
