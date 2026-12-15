// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class kk0 implements Runnable {
    public final /* synthetic */ byte a;
    public final WeakReference b;

    public kk0(wk0 wk0Var, byte b) {
        this.a = b;
        switch (b) {
            case 2:
                this.b = new WeakReference(wk0Var);
                break;
            default:
                this.b = new WeakReference(wk0Var);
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
                    ((lk0) weakReference.get()).Y();
                    break;
                }
                break;
            case 1:
                if (weakReference.get() != null) {
                    ((wk0) weakReference.get()).n = false;
                    break;
                }
                break;
            default:
                if (weakReference.get() != null) {
                    ((wk0) weakReference.get()).o = false;
                    break;
                }
                break;
        }
    }

    public kk0(lk0 lk0Var) {
        this.a = (byte) 0;
        this.b = new WeakReference(lk0Var);
    }
}
