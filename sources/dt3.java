// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class dt3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ et3 b;

    public /* synthetic */ dt3(et3 et3Var, byte b) {
        this.a = b;
        this.b = et3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        et3 et3Var = this.b;
        switch (b) {
            case 0:
                if (et3Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) et3Var.getParent()).removeView(et3Var);
                    break;
                }
                break;
            default:
                et3Var.a();
                break;
        }
    }
}
