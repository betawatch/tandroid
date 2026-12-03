// default package

import android.view.View;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gk3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hk3 b;
    public final /* synthetic */ View c;

    public /* synthetic */ gk3(hk3 hk3Var, View view, byte b) {
        this.a = b;
        this.b = hk3Var;
        this.c = view;
    }

    public final void a(boolean z) {
        byte b = this.a;
        View view = this.c;
        hk3 hk3Var = this.b;
        switch (b) {
            case 0:
                if (view instanceof ni3) {
                    hk3Var.P0.F0.i((ni3) view, false);
                    if (z) {
                        pl.f3(new sc((byte) 28), 500L);
                        break;
                    }
                }
                break;
            default:
                if (view instanceof ni3) {
                    hk3Var.P0.F0.i((ni3) view, false);
                    if (z) {
                        pl.f3(new sc((byte) 28), 500L);
                        break;
                    }
                }
                break;
        }
    }
}
