// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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
