// default package

import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class ql3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rl3 b;
    public final /* synthetic */ View c;

    public /* synthetic */ ql3(rl3 rl3Var, View view, byte b) {
        this.a = b;
        this.b = rl3Var;
        this.c = view;
    }

    public final void a(boolean z) {
        byte b = this.a;
        View view = this.c;
        rl3 rl3Var = this.b;
        switch (b) {
            case 0:
                if (view instanceof zj3) {
                    rl3Var.S0.I0.i((zj3) view, false);
                    if (z) {
                        nm.i3(new sd((byte) 27), 500L);
                        break;
                    }
                }
                break;
            default:
                if (view instanceof zj3) {
                    rl3Var.S0.I0.i((zj3) view, false);
                    if (z) {
                        nm.i3(new sd((byte) 27), 500L);
                        break;
                    }
                }
                break;
        }
    }
}
