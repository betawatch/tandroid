// default package

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l92 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t92 b;

    public /* synthetic */ l92(t92 t92Var, byte b) {
        this.a = b;
        this.b = t92Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        t92 t92Var = this.b;
        switch (b) {
            case 0:
                AtomicReference atomicReference = t92Var.n;
                tra traVar = (tra) atomicReference.get();
                if (traVar != null) {
                    t92Var.removeView(traVar);
                    atomicReference.set(null);
                    break;
                }
                break;
            case 1:
                AtomicReference atomicReference2 = t92Var.w;
                tra traVar2 = (tra) atomicReference2.get();
                if (traVar2 != null) {
                    t92Var.removeView(traVar2);
                    atomicReference2.set(null);
                    if (!t92Var.b) {
                        t92Var.setClipChildren(true);
                        break;
                    }
                }
                break;
            default:
                t92Var.k0 = false;
                t92Var.i0.c(false);
                if (t92Var.a()) {
                    t92Var.f();
                    break;
                }
                break;
        }
    }
}
