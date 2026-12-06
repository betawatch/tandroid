// default package

import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class lk3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mk3 b;
    public final /* synthetic */ View c;

    public /* synthetic */ lk3(mk3 mk3Var, View view, byte b) {
        this.a = b;
        this.b = mk3Var;
        this.c = view;
    }

    public final void a(boolean z) {
        byte b = this.a;
        View view = this.c;
        mk3 mk3Var = this.b;
        switch (b) {
            case 0:
                if (view instanceof si3) {
                    mk3Var.P0.F0.i((si3) view, false);
                    if (z) {
                        ul.f3(new uc((byte) 28), 500L);
                        break;
                    }
                }
                break;
            default:
                if (view instanceof si3) {
                    mk3Var.P0.F0.i((si3) view, false);
                    if (z) {
                        ul.f3(new uc((byte) 28), 500L);
                        break;
                    }
                }
                break;
        }
    }
}
