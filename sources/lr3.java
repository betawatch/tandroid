// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class lr3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mr3 b;

    public /* synthetic */ lr3(mr3 mr3Var, byte b) {
        this.a = b;
        this.b = mr3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mr3 mr3Var = this.b;
        switch (b) {
            case 0:
                if (mr3Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) mr3Var.getParent()).removeView(mr3Var);
                    break;
                }
                break;
            default:
                mr3Var.a();
                break;
        }
    }
}
