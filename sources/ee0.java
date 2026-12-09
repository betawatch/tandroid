// default package

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ee0 extends z06 {
    public static final /* synthetic */ long n = cy.a.objectFieldOffset(ee0.class.getDeclaredField("_disposer$volatile"));
    private volatile /* synthetic */ Object _disposer$volatile;
    public final gc1 e;
    public or3 f;
    public final /* synthetic */ ge0 h;

    public ee0(ge0 ge0Var, gc1 gc1Var) {
        this.h = ge0Var;
        this.e = gc1Var;
    }

    @Override // z06
    public final void l(Throwable th) {
        gc1 gc1Var = this.e;
        if (th != null) {
            sv2 E = gc1Var.E(new yr2(th, false), null);
            if (E != null) {
                gc1Var.e(E);
                fe0 fe0Var = (fe0) cy.a.getObjectVolatile(this, n);
                if (fe0Var != null) {
                    fe0Var.b();
                    return;
                }
                return;
            }
            return;
        }
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = ge0.b;
        ge0 ge0Var = this.h;
        if (atomicIntegerFieldUpdater.decrementAndGet(ge0Var) == 0) {
            bg3[] bg3VarArr = ge0Var.a;
            ArrayList arrayList = new ArrayList(bg3VarArr.length);
            for (bg3 bg3Var : bg3VarArr) {
                arrayList.add(bg3Var.getCompleted());
            }
            gc1Var.resumeWith(arrayList);
        }
    }
}
