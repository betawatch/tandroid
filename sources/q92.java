// default package

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class q92 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y92 b;

    public /* synthetic */ q92(y92 y92Var, byte b) {
        this.a = b;
        this.b = y92Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        y92 y92Var = this.b;
        switch (b) {
            case 0:
                AtomicReference atomicReference = y92Var.n;
                tta ttaVar = (tta) atomicReference.get();
                if (ttaVar != null) {
                    y92Var.removeView(ttaVar);
                    atomicReference.set(null);
                    break;
                }
                break;
            case 1:
                AtomicReference atomicReference2 = y92Var.w;
                tta ttaVar2 = (tta) atomicReference2.get();
                if (ttaVar2 != null) {
                    y92Var.removeView(ttaVar2);
                    atomicReference2.set(null);
                    if (!y92Var.b) {
                        y92Var.setClipChildren(true);
                        break;
                    }
                }
                break;
            default:
                y92Var.k0 = false;
                y92Var.i0.c(false);
                if (y92Var.a()) {
                    y92Var.f();
                    break;
                }
                break;
        }
    }
}
