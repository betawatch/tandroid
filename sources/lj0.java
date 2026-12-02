// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class lj0 implements Runnable {
    public final /* synthetic */ byte a;
    public final WeakReference b;

    public lj0(xj0 xj0Var, byte b) {
        this.a = b;
        switch (b) {
            case 2:
                this.b = new WeakReference(xj0Var);
                break;
            default:
                this.b = new WeakReference(xj0Var);
                break;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        WeakReference weakReference = this.b;
        switch (b) {
            case 0:
                if (weakReference.get() != null) {
                    ((mj0) weakReference.get()).Y();
                    break;
                }
                break;
            case 1:
                if (weakReference.get() != null) {
                    ((xj0) weakReference.get()).n = false;
                    break;
                }
                break;
            default:
                if (weakReference.get() != null) {
                    ((xj0) weakReference.get()).o = false;
                    break;
                }
                break;
        }
    }

    public lj0(mj0 mj0Var) {
        this.a = (byte) 0;
        this.b = new WeakReference(mj0Var);
    }
}
