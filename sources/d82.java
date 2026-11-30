// default package

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d82 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l82 b;

    public /* synthetic */ d82(l82 l82Var, byte b) {
        this.a = b;
        this.b = l82Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        l82 l82Var = this.b;
        switch (b) {
            case 0:
                AtomicReference atomicReference = l82Var.n;
                qoa qoaVar = (qoa) atomicReference.get();
                if (qoaVar != null) {
                    l82Var.removeView(qoaVar);
                    atomicReference.set(null);
                    break;
                }
                break;
            case 1:
                AtomicReference atomicReference2 = l82Var.w;
                qoa qoaVar2 = (qoa) atomicReference2.get();
                if (qoaVar2 != null) {
                    l82Var.removeView(qoaVar2);
                    atomicReference2.set(null);
                    if (!l82Var.b) {
                        l82Var.setClipChildren(true);
                        break;
                    }
                }
                break;
            default:
                l82Var.k0 = false;
                l82Var.i0.c(false);
                if (l82Var.a()) {
                    l82Var.f();
                    break;
                }
                break;
        }
    }
}
