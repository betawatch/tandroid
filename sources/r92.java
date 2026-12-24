// default package

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r92 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z92 b;

    public /* synthetic */ r92(z92 z92Var, byte b) {
        this.a = b;
        this.b = z92Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        z92 z92Var = this.b;
        switch (b) {
            case 0:
                AtomicReference atomicReference = z92Var.n;
                xxa xxaVar = (xxa) atomicReference.get();
                if (xxaVar != null) {
                    z92Var.removeView(xxaVar);
                    atomicReference.set(null);
                    break;
                }
                break;
            case 1:
                AtomicReference atomicReference2 = z92Var.w;
                xxa xxaVar2 = (xxa) atomicReference2.get();
                if (xxaVar2 != null) {
                    z92Var.removeView(xxaVar2);
                    atomicReference2.set(null);
                    if (!z92Var.b) {
                        z92Var.setClipChildren(true);
                        break;
                    }
                }
                break;
            default:
                z92Var.k0 = false;
                z92Var.i0.c(false);
                if (z92Var.a()) {
                    z92Var.f();
                    break;
                }
                break;
        }
    }
}
