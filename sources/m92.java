// default package

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m92 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u92 b;

    public /* synthetic */ m92(u92 u92Var, byte b) {
        this.a = b;
        this.b = u92Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        u92 u92Var = this.b;
        switch (b) {
            case 0:
                AtomicReference atomicReference = u92Var.n;
                ura uraVar = (ura) atomicReference.get();
                if (uraVar != null) {
                    u92Var.removeView(uraVar);
                    atomicReference.set(null);
                    break;
                }
                break;
            case 1:
                AtomicReference atomicReference2 = u92Var.w;
                ura uraVar2 = (ura) atomicReference2.get();
                if (uraVar2 != null) {
                    u92Var.removeView(uraVar2);
                    atomicReference2.set(null);
                    if (!u92Var.b) {
                        u92Var.setClipChildren(true);
                        break;
                    }
                }
                break;
            default:
                u92Var.k0 = false;
                u92Var.i0.c(false);
                if (u92Var.a()) {
                    u92Var.f();
                    break;
                }
                break;
        }
    }
}
