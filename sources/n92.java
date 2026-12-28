// default package

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n92 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u92 b;

    public /* synthetic */ n92(u92 u92Var, byte b) {
        this.a = b;
        this.b = u92Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        u92 u92Var = this.b;
        switch (b) {
            case 0:
                AtomicReference atomicReference = u92Var.n;
                hua huaVar = (hua) atomicReference.get();
                if (huaVar != null) {
                    u92Var.removeView(huaVar);
                    atomicReference.set(null);
                    break;
                }
                break;
            case 1:
                AtomicReference atomicReference2 = u92Var.w;
                hua huaVar2 = (hua) atomicReference2.get();
                if (huaVar2 != null) {
                    u92Var.removeView(huaVar2);
                    atomicReference2.set(null);
                    if (!u92Var.b) {
                        u92Var.setClipChildren(true);
                        break;
                    }
                }
                break;
            default:
                u92Var.n0 = false;
                u92Var.l0.c(false);
                if (u92Var.a()) {
                    u92Var.f();
                    break;
                }
                break;
        }
    }
}
