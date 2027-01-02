// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class rk0 implements Runnable {
    public final /* synthetic */ byte a;
    public final WeakReference b;

    public rk0(cl0 cl0Var, byte b) {
        this.a = b;
        switch (b) {
            case 2:
                this.b = new WeakReference(cl0Var);
                break;
            default:
                this.b = new WeakReference(cl0Var);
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
                    ((sk0) weakReference.get()).Y();
                    break;
                }
                break;
            case 1:
                if (weakReference.get() != null) {
                    ((cl0) weakReference.get()).n = false;
                    break;
                }
                break;
            default:
                if (weakReference.get() != null) {
                    ((cl0) weakReference.get()).o = false;
                    break;
                }
                break;
        }
    }

    public rk0(sk0 sk0Var) {
        this.a = (byte) 0;
        this.b = new WeakReference(sk0Var);
    }
}
