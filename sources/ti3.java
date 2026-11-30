// default package

import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ti3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ui3 b;
    public final /* synthetic */ View c;

    public /* synthetic */ ti3(ui3 ui3Var, View view, byte b) {
        this.a = b;
        this.b = ui3Var;
        this.c = view;
    }

    public final void a(boolean z) {
        byte b = this.a;
        View view = this.c;
        ui3 ui3Var = this.b;
        switch (b) {
            case 0:
                if (view instanceof ah3) {
                    ui3Var.P0.F0.i((ah3) view, false);
                    if (z) {
                        hl.e3(new kc((byte) 28), 500L);
                        break;
                    }
                }
                break;
            default:
                if (view instanceof ah3) {
                    ui3Var.P0.F0.i((ah3) view, false);
                    if (z) {
                        hl.e3(new kc((byte) 28), 500L);
                        break;
                    }
                }
                break;
        }
    }
}
