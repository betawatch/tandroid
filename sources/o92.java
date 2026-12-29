// default package

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class o92 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v92 b;

    public /* synthetic */ o92(v92 v92Var, byte b) {
        this.a = b;
        this.b = v92Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        v92 v92Var = this.b;
        switch (b) {
            case 0:
                AtomicReference atomicReference = v92Var.n;
                bwa bwaVar = (bwa) atomicReference.get();
                if (bwaVar != null) {
                    v92Var.removeView(bwaVar);
                    atomicReference.set(null);
                    break;
                }
                break;
            case 1:
                AtomicReference atomicReference2 = v92Var.w;
                bwa bwaVar2 = (bwa) atomicReference2.get();
                if (bwaVar2 != null) {
                    v92Var.removeView(bwaVar2);
                    atomicReference2.set(null);
                    if (!v92Var.b) {
                        v92Var.setClipChildren(true);
                        break;
                    }
                }
                break;
            default:
                v92Var.n0 = false;
                v92Var.l0.c(false);
                if (v92Var.a()) {
                    v92Var.f();
                    break;
                }
                break;
        }
    }
}
