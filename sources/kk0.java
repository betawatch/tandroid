// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
