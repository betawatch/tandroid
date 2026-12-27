// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class sl0 implements Runnable {
    public final /* synthetic */ byte a;
    public final WeakReference b;

    public sl0(em0 em0Var, byte b) {
        this.a = b;
        switch (b) {
            case 2:
                this.b = new WeakReference(em0Var);
                break;
            default:
                this.b = new WeakReference(em0Var);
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
                    ((tl0) weakReference.get()).Y();
                    break;
                }
                break;
            case 1:
                if (weakReference.get() != null) {
                    ((em0) weakReference.get()).n = false;
                    break;
                }
                break;
            default:
                if (weakReference.get() != null) {
                    ((em0) weakReference.get()).o = false;
                    break;
                }
                break;
        }
    }

    public sl0(tl0 tl0Var) {
        this.a = (byte) 0;
        this.b = new WeakReference(tl0Var);
    }
}
