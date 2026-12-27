// default package

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nb2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vb2 b;

    public /* synthetic */ nb2(vb2 vb2Var, byte b) {
        this.a = b;
        this.b = vb2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vb2 vb2Var = this.b;
        switch (b) {
            case 0:
                AtomicReference atomicReference = vb2Var.n;
                j4b j4bVar = (j4b) atomicReference.get();
                if (j4bVar != null) {
                    vb2Var.removeView(j4bVar);
                    atomicReference.set(null);
                    break;
                }
                break;
            case 1:
                AtomicReference atomicReference2 = vb2Var.w;
                j4b j4bVar2 = (j4b) atomicReference2.get();
                if (j4bVar2 != null) {
                    vb2Var.removeView(j4bVar2);
                    atomicReference2.set(null);
                    if (!vb2Var.b) {
                        vb2Var.setClipChildren(true);
                        break;
                    }
                }
                break;
            default:
                vb2Var.n0 = false;
                vb2Var.l0.c(false);
                if (vb2Var.a()) {
                    vb2Var.f();
                    break;
                }
                break;
        }
    }
}
