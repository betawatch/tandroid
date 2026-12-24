// default package

import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uo3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vo3 b;
    public final /* synthetic */ View c;

    public /* synthetic */ uo3(vo3 vo3Var, View view, byte b) {
        this.a = b;
        this.b = vo3Var;
        this.c = view;
    }

    public final void a(boolean z) {
        byte b = this.a;
        View view = this.c;
        vo3 vo3Var = this.b;
        switch (b) {
            case 0:
                if (view instanceof dn3) {
                    vo3Var.S0.I0.i((dn3) view, false);
                    if (z) {
                        cn.h3(new wd((byte) 28), 500L);
                        break;
                    }
                }
                break;
            default:
                if (view instanceof dn3) {
                    vo3Var.S0.I0.i((dn3) view, false);
                    if (z) {
                        cn.h3(new wd((byte) 28), 500L);
                        break;
                    }
                }
                break;
        }
    }
}
