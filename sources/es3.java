// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class es3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fs3 b;

    public /* synthetic */ es3(fs3 fs3Var, byte b) {
        this.a = b;
        this.b = fs3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fs3 fs3Var = this.b;
        switch (b) {
            case 0:
                if (fs3Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) fs3Var.getParent()).removeView(fs3Var);
                    break;
                }
                break;
            default:
                fs3Var.a();
                break;
        }
    }
}
