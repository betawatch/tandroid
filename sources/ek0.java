// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ek0 implements Runnable {
    public final /* synthetic */ byte a;
    public final WeakReference b;

    public ek0(qk0 qk0Var, byte b) {
        this.a = b;
        switch (b) {
            case 2:
                this.b = new WeakReference(qk0Var);
                break;
            default:
                this.b = new WeakReference(qk0Var);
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
                    ((fk0) weakReference.get()).Y();
                    break;
                }
                break;
            case 1:
                if (weakReference.get() != null) {
                    ((qk0) weakReference.get()).n = false;
                    break;
                }
                break;
            default:
                if (weakReference.get() != null) {
                    ((qk0) weakReference.get()).o = false;
                    break;
                }
                break;
        }
    }

    public ek0(fk0 fk0Var) {
        this.a = (byte) 0;
        this.b = new WeakReference(fk0Var);
    }
}
