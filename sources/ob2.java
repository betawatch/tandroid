// default package

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ob2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wb2 b;

    public /* synthetic */ ob2(wb2 wb2Var, byte b) {
        this.a = b;
        this.b = wb2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wb2 wb2Var = this.b;
        switch (b) {
            case 0:
                AtomicReference atomicReference = wb2Var.n;
                i5b i5bVar = (i5b) atomicReference.get();
                if (i5bVar != null) {
                    wb2Var.removeView(i5bVar);
                    atomicReference.set(null);
                    break;
                }
                break;
            case 1:
                AtomicReference atomicReference2 = wb2Var.w;
                i5b i5bVar2 = (i5b) atomicReference2.get();
                if (i5bVar2 != null) {
                    wb2Var.removeView(i5bVar2);
                    atomicReference2.set(null);
                    if (!wb2Var.b) {
                        wb2Var.setClipChildren(true);
                        break;
                    }
                }
                break;
            default:
                wb2Var.n0 = false;
                wb2Var.l0.c(false);
                if (wb2Var.a()) {
                    wb2Var.f();
                    break;
                }
                break;
        }
    }
}
