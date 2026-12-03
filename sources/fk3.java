// default package

import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fk3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gk3 b;
    public final /* synthetic */ View c;

    public /* synthetic */ fk3(gk3 gk3Var, View view, byte b) {
        this.a = b;
        this.b = gk3Var;
        this.c = view;
    }

    public final void a(boolean z) {
        byte b = this.a;
        View view = this.c;
        gk3 gk3Var = this.b;
        switch (b) {
            case 0:
                if (view instanceof mi3) {
                    gk3Var.P0.F0.i((mi3) view, false);
                    if (z) {
                        ol.e3(new rc((byte) 28), 500L);
                        break;
                    }
                }
                break;
            default:
                if (view instanceof mi3) {
                    gk3Var.P0.F0.i((mi3) view, false);
                    if (z) {
                        ol.e3(new rc((byte) 28), 500L);
                        break;
                    }
                }
                break;
        }
    }
}
