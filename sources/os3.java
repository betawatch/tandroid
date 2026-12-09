// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class os3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ps3 b;

    public /* synthetic */ os3(ps3 ps3Var, byte b) {
        this.a = b;
        this.b = ps3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ps3 ps3Var = this.b;
        switch (b) {
            case 0:
                if (ps3Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) ps3Var.getParent()).removeView(ps3Var);
                    break;
                }
                break;
            default:
                ps3Var.a();
                break;
        }
    }
}
