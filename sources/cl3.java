// default package

import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cl3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dl3 b;
    public final /* synthetic */ View c;

    public /* synthetic */ cl3(dl3 dl3Var, View view, byte b) {
        this.a = b;
        this.b = dl3Var;
        this.c = view;
    }

    public final void a(boolean z) {
        byte b = this.a;
        View view = this.c;
        dl3 dl3Var = this.b;
        switch (b) {
            case 0:
                if (view instanceof kj3) {
                    dl3Var.P0.F0.i((kj3) view, false);
                    if (z) {
                        bm.g3(new vc((byte) 28), 500L);
                        break;
                    }
                }
                break;
            default:
                if (view instanceof kj3) {
                    dl3Var.P0.F0.i((kj3) view, false);
                    if (z) {
                        bm.g3(new vc((byte) 28), 500L);
                        break;
                    }
                }
                break;
        }
    }
}
