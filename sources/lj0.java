// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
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
