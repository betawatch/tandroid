// default package

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e82 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m82 b;

    public /* synthetic */ e82(m82 m82Var, byte b) {
        this.a = b;
        this.b = m82Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        m82 m82Var = this.b;
        switch (b) {
            case 0:
                AtomicReference atomicReference = m82Var.n;
                xpa xpaVar = (xpa) atomicReference.get();
                if (xpaVar != null) {
                    m82Var.removeView(xpaVar);
                    atomicReference.set(null);
                    break;
                }
                break;
            case 1:
                AtomicReference atomicReference2 = m82Var.w;
                xpa xpaVar2 = (xpa) atomicReference2.get();
                if (xpaVar2 != null) {
                    m82Var.removeView(xpaVar2);
                    atomicReference2.set(null);
                    if (!m82Var.b) {
                        m82Var.setClipChildren(true);
                        break;
                    }
                }
                break;
            default:
                m82Var.k0 = false;
                m82Var.i0.c(false);
                if (m82Var.a()) {
                    m82Var.f();
                    break;
                }
                break;
        }
    }
}
