// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class nq3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oq3 b;

    public /* synthetic */ nq3(oq3 oq3Var, byte b) {
        this.a = b;
        this.b = oq3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        oq3 oq3Var = this.b;
        switch (b) {
            case 0:
                if (oq3Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) oq3Var.getParent()).removeView(oq3Var);
                    break;
                }
                break;
            default:
                oq3Var.a();
                break;
        }
    }
}
