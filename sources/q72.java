// default package

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class q72 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x72 b;

    public /* synthetic */ q72(x72 x72Var, byte b) {
        this.a = b;
        this.b = x72Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        x72 x72Var = this.b;
        switch (b) {
            case 0:
                AtomicReference atomicReference = x72Var.n;
                nka nkaVar = (nka) atomicReference.get();
                if (nkaVar != null) {
                    x72Var.removeView(nkaVar);
                    atomicReference.set(null);
                    break;
                }
                break;
            case 1:
                AtomicReference atomicReference2 = x72Var.w;
                nka nkaVar2 = (nka) atomicReference2.get();
                if (nkaVar2 != null) {
                    x72Var.removeView(nkaVar2);
                    atomicReference2.set(null);
                    if (!x72Var.b) {
                        x72Var.setClipChildren(true);
                        break;
                    }
                }
                break;
            default:
                x72Var.n0 = false;
                x72Var.l0.c(false);
                if (x72Var.a()) {
                    x72Var.f();
                    break;
                }
                break;
        }
    }
}
