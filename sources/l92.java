// default package

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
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
                gta gtaVar = (gta) atomicReference.get();
                if (gtaVar != null) {
                    t92Var.removeView(gtaVar);
                    atomicReference.set(null);
                    break;
                }
                break;
            case 1:
                AtomicReference atomicReference2 = t92Var.w;
                gta gtaVar2 = (gta) atomicReference2.get();
                if (gtaVar2 != null) {
                    t92Var.removeView(gtaVar2);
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
