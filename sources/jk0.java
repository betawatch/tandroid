// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class jk0 implements Runnable {
    public final /* synthetic */ byte a;
    public final WeakReference b;

    public jk0(vk0 vk0Var, byte b) {
        this.a = b;
        switch (b) {
            case 2:
                this.b = new WeakReference(vk0Var);
                break;
            default:
                this.b = new WeakReference(vk0Var);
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
                    ((kk0) weakReference.get()).Y();
                    break;
                }
                break;
            case 1:
                if (weakReference.get() != null) {
                    ((vk0) weakReference.get()).n = false;
                    break;
                }
                break;
            default:
                if (weakReference.get() != null) {
                    ((vk0) weakReference.get()).o = false;
                    break;
                }
                break;
        }
    }

    public jk0(kk0 kk0Var) {
        this.a = (byte) 0;
        this.b = new WeakReference(kk0Var);
    }
}
