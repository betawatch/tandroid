// default package

import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pk3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qk3 b;
    public final /* synthetic */ View c;

    public /* synthetic */ pk3(qk3 qk3Var, View view, byte b) {
        this.a = b;
        this.b = qk3Var;
        this.c = view;
    }

    public final void a(boolean z) {
        byte b = this.a;
        View view = this.c;
        qk3 qk3Var = this.b;
        switch (b) {
            case 0:
                if (view instanceof yi3) {
                    qk3Var.P0.F0.i((yi3) view, false);
                    if (z) {
                        bm.g3(new vc((byte) 28), 500L);
                        break;
                    }
                }
                break;
            default:
                if (view instanceof yi3) {
                    qk3Var.P0.F0.i((yi3) view, false);
                    if (z) {
                        bm.g3(new vc((byte) 28), 500L);
                        break;
                    }
                }
                break;
        }
    }
}
