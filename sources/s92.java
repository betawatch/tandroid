// default package

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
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
                kua kuaVar = (kua) atomicReference.get();
                if (kuaVar != null) {
                    aa2Var.removeView(kuaVar);
                    atomicReference.set(null);
                    break;
                }
                break;
            case 1:
                AtomicReference atomicReference2 = aa2Var.w;
                kua kuaVar2 = (kua) atomicReference2.get();
                if (kuaVar2 != null) {
                    aa2Var.removeView(kuaVar2);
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
