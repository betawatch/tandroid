// default package

import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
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
                        pl.f3(new sc((byte) 28), 500L);
                        break;
                    }
                }
                break;
            default:
                if (view instanceof mi3) {
                    gk3Var.P0.F0.i((mi3) view, false);
                    if (z) {
                        pl.f3(new sc((byte) 28), 500L);
                        break;
                    }
                }
                break;
        }
    }
}
