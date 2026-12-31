// default package

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class h82 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o82 b;

    public /* synthetic */ h82(o82 o82Var, byte b) {
        this.a = b;
        this.b = o82Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        o82 o82Var = this.b;
        switch (b) {
            case 0:
                AtomicReference atomicReference = o82Var.n;
                kpa kpaVar = (kpa) atomicReference.get();
                if (kpaVar != null) {
                    o82Var.removeView(kpaVar);
                    atomicReference.set(null);
                    break;
                }
                break;
            case 1:
                AtomicReference atomicReference2 = o82Var.w;
                kpa kpaVar2 = (kpa) atomicReference2.get();
                if (kpaVar2 != null) {
                    o82Var.removeView(kpaVar2);
                    atomicReference2.set(null);
                    if (!o82Var.b) {
                        o82Var.setClipChildren(true);
                        break;
                    }
                }
                break;
            default:
                o82Var.n0 = false;
                o82Var.l0.c(false);
                if (o82Var.a()) {
                    o82Var.f();
                    break;
                }
                break;
        }
    }
}
