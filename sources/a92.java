// default package

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a92 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i92 b;

    public /* synthetic */ a92(i92 i92Var, byte b) {
        this.a = b;
        this.b = i92Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        i92 i92Var = this.b;
        switch (b) {
            case 0:
                AtomicReference atomicReference = i92Var.n;
                yoa yoaVar = (yoa) atomicReference.get();
                if (yoaVar != null) {
                    i92Var.removeView(yoaVar);
                    atomicReference.set(null);
                    break;
                }
                break;
            case 1:
                AtomicReference atomicReference2 = i92Var.w;
                yoa yoaVar2 = (yoa) atomicReference2.get();
                if (yoaVar2 != null) {
                    i92Var.removeView(yoaVar2);
                    atomicReference2.set(null);
                    if (!i92Var.b) {
                        i92Var.setClipChildren(true);
                        break;
                    }
                }
                break;
            default:
                i92Var.k0 = false;
                i92Var.i0.c(false);
                if (i92Var.a()) {
                    i92Var.f();
                    break;
                }
                break;
        }
    }
}
