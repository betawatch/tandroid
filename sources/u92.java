// default package

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u92 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ca2 b;

    public /* synthetic */ u92(ca2 ca2Var, byte b) {
        this.a = b;
        this.b = ca2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ca2 ca2Var = this.b;
        switch (b) {
            case 0:
                AtomicReference atomicReference = ca2Var.n;
                qua quaVar = (qua) atomicReference.get();
                if (quaVar != null) {
                    ca2Var.removeView(quaVar);
                    atomicReference.set(null);
                    break;
                }
                break;
            case 1:
                AtomicReference atomicReference2 = ca2Var.w;
                qua quaVar2 = (qua) atomicReference2.get();
                if (quaVar2 != null) {
                    ca2Var.removeView(quaVar2);
                    atomicReference2.set(null);
                    if (!ca2Var.b) {
                        ca2Var.setClipChildren(true);
                        break;
                    }
                }
                break;
            default:
                ca2Var.k0 = false;
                ca2Var.i0.c(false);
                if (ca2Var.a()) {
                    ca2Var.f();
                    break;
                }
                break;
        }
    }
}
