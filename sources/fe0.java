// default package

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class fe0 extends j26 {
    public static final /* synthetic */ long n = cy.a.objectFieldOffset(fe0.class.getDeclaredField("_disposer$volatile"));
    private volatile /* synthetic */ Object _disposer$volatile;
    public final gc1 e;
    public hs3 f;
    public final /* synthetic */ he0 h;

    public fe0(he0 he0Var, gc1 gc1Var) {
        this.h = he0Var;
        this.e = gc1Var;
    }

    @Override // j26
    public final void l(Throwable th) {
        gc1 gc1Var = this.e;
        if (th != null) {
            kf3 E = gc1Var.E(new hs2(th, false), null);
            if (E != null) {
                gc1Var.e(E);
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
            kg3[] kg3VarArr = he0Var.a;
            ArrayList arrayList = new ArrayList(kg3VarArr.length);
            for (kg3 kg3Var : kg3VarArr) {
                arrayList.add(kg3Var.getCompleted());
            }
            gc1Var.resumeWith(arrayList);
        }
    }
}
