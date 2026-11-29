// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class ak0 implements Runnable {
    public final /* synthetic */ byte a;
    public final WeakReference b;

    public ak0(mk0 mk0Var, byte b) {
        this.a = b;
        switch (b) {
            case 2:
                this.b = new WeakReference(mk0Var);
                break;
            default:
                this.b = new WeakReference(mk0Var);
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
                    ((bk0) weakReference.get()).Y();
                    break;
                }
                break;
            case 1:
                if (weakReference.get() != null) {
                    ((mk0) weakReference.get()).n = false;
                    break;
                }
                break;
            default:
                if (weakReference.get() != null) {
                    ((mk0) weakReference.get()).o = false;
                    break;
                }
                break;
        }
    }

    public ak0(bk0 bk0Var) {
        this.a = (byte) 0;
        this.b = new WeakReference(bk0Var);
    }
}
