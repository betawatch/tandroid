// default package

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s92 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ aa2 b;

    public /* synthetic */ s92(aa2 aa2Var, byte b) {
        this.a = b;
        this.b = aa2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        aa2 aa2Var = this.b;
        switch (b) {
            case 0:
                AtomicReference atomicReference = aa2Var.n;
                vva vvaVar = (vva) atomicReference.get();
                if (vvaVar != null) {
                    aa2Var.removeView(vvaVar);
                    atomicReference.set(null);
                    break;
                }
                break;
            case 1:
                AtomicReference atomicReference2 = aa2Var.w;
                vva vvaVar2 = (vva) atomicReference2.get();
                if (vvaVar2 != null) {
                    aa2Var.removeView(vvaVar2);
                    atomicReference2.set(null);
                    if (!aa2Var.b) {
                        aa2Var.setClipChildren(true);
                        break;
                    }
                }
                break;
            default:
                aa2Var.k0 = false;
                aa2Var.i0.c(false);
                if (aa2Var.a()) {
                    aa2Var.f();
                    break;
                }
                break;
        }
    }
}
