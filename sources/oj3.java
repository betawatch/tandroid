// default package

import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oj3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pj3 b;
    public final /* synthetic */ View c;

    public /* synthetic */ oj3(pj3 pj3Var, View view, byte b) {
        this.a = b;
        this.b = pj3Var;
        this.c = view;
    }

    public final void a(boolean z) {
        byte b = this.a;
        View view = this.c;
        pj3 pj3Var = this.b;
        switch (b) {
            case 0:
                if (view instanceof xh3) {
                    pj3Var.P0.F0.i((xh3) view, false);
                    if (z) {
                        hm.d3(new kd((byte) 28), 500L);
                        break;
                    }
                }
                break;
            default:
                if (view instanceof xh3) {
                    pj3Var.P0.F0.i((xh3) view, false);
                    if (z) {
                        hm.d3(new kd((byte) 28), 500L);
                        break;
                    }
                }
                break;
        }
    }
}
