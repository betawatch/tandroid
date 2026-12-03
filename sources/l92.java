// default package

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class l92 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t92 b;

    public /* synthetic */ l92(t92 t92Var, byte b) {
        this.a = b;
        this.b = t92Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        t92 t92Var = this.b;
        switch (b) {
            case 0:
                AtomicReference atomicReference = t92Var.n;
                ura uraVar = (ura) atomicReference.get();
                if (uraVar != null) {
                    t92Var.removeView(uraVar);
                    atomicReference.set(null);
                    break;
                }
                break;
            case 1:
                AtomicReference atomicReference2 = t92Var.w;
                ura uraVar2 = (ura) atomicReference2.get();
                if (uraVar2 != null) {
                    t92Var.removeView(uraVar2);
                    atomicReference2.set(null);
                    if (!t92Var.b) {
                        t92Var.setClipChildren(true);
                        break;
                    }
                }
                break;
            default:
                t92Var.k0 = false;
                t92Var.i0.c(false);
                if (t92Var.a()) {
                    t92Var.f();
                    break;
                }
                break;
        }
    }
}
