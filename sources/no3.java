// default package

import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class no3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oo3 b;
    public final /* synthetic */ View c;

    public /* synthetic */ no3(oo3 oo3Var, View view, byte b) {
        this.a = b;
        this.b = oo3Var;
        this.c = view;
    }

    public final void a(boolean z) {
        byte b = this.a;
        View view = this.c;
        oo3 oo3Var = this.b;
        switch (b) {
            case 0:
                if (view instanceof wm3) {
                    oo3Var.S0.I0.i((wm3) view, false);
                    if (z) {
                        an.i3(new wd((byte) 27), 500L);
                        break;
                    }
                }
                break;
            default:
                if (view instanceof wm3) {
                    oo3Var.S0.I0.i((wm3) view, false);
                    if (z) {
                        an.i3(new wd((byte) 27), 500L);
                        break;
                    }
                }
                break;
        }
    }
}
