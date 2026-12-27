// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class tw3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uw3 b;

    public /* synthetic */ tw3(uw3 uw3Var, byte b) {
        this.a = b;
        this.b = uw3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        uw3 uw3Var = this.b;
        switch (b) {
            case 0:
                if (uw3Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) uw3Var.getParent()).removeView(uw3Var);
                    break;
                }
                break;
            default:
                uw3Var.a();
                break;
        }
    }
}
