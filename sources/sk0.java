// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class sk0 implements Runnable {
    public final /* synthetic */ byte a;
    public final WeakReference b;

    public sk0(el0 el0Var, byte b) {
        this.a = b;
        switch (b) {
            case 2:
                this.b = new WeakReference(el0Var);
                break;
            default:
                this.b = new WeakReference(el0Var);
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
                    ((tk0) weakReference.get()).Y();
                    break;
                }
                break;
            case 1:
                if (weakReference.get() != null) {
                    ((el0) weakReference.get()).n = false;
                    break;
                }
                break;
            default:
                if (weakReference.get() != null) {
                    ((el0) weakReference.get()).o = false;
                    break;
                }
                break;
        }
    }

    public sk0(tk0 tk0Var) {
        this.a = (byte) 0;
        this.b = new WeakReference(tk0Var);
    }
}
