// default package

import android.view.View;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bl3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cl3 b;
    public final /* synthetic */ View c;

    public /* synthetic */ bl3(cl3 cl3Var, View view, byte b) {
        this.a = b;
        this.b = cl3Var;
        this.c = view;
    }

    public final void a(boolean z) {
        byte b = this.a;
        View view = this.c;
        cl3 cl3Var = this.b;
        switch (b) {
            case 0:
                if (view instanceof jj3) {
                    cl3Var.P0.F0.i((jj3) view, false);
                    if (z) {
                        bm.h3(new vc((byte) 28), 500L);
                        break;
                    }
                }
                break;
            default:
                if (view instanceof jj3) {
                    cl3Var.P0.F0.i((jj3) view, false);
                    if (z) {
                        bm.h3(new vc((byte) 28), 500L);
                        break;
                    }
                }
                break;
        }
    }
}
