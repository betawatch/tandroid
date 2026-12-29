// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class tt3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ut3 b;

    public /* synthetic */ tt3(ut3 ut3Var, byte b) {
        this.a = b;
        this.b = ut3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ut3 ut3Var = this.b;
        switch (b) {
            case 0:
                if (ut3Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) ut3Var.getParent()).removeView(ut3Var);
                    break;
                }
                break;
            default:
                ut3Var.a();
                break;
        }
    }
}
