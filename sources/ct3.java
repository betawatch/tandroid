// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ct3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dt3 b;

    public /* synthetic */ ct3(dt3 dt3Var, byte b) {
        this.a = b;
        this.b = dt3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dt3 dt3Var = this.b;
        switch (b) {
            case 0:
                if (dt3Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) dt3Var.getParent()).removeView(dt3Var);
                    break;
                }
                break;
            default:
                dt3Var.a();
                break;
        }
    }
}
