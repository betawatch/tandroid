// default package

import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ak3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bk3 b;
    public final /* synthetic */ View c;

    public /* synthetic */ ak3(bk3 bk3Var, View view, byte b) {
        this.a = b;
        this.b = bk3Var;
        this.c = view;
    }

    public final void a(boolean z) {
        byte b = this.a;
        View view = this.c;
        bk3 bk3Var = this.b;
        switch (b) {
            case 0:
                if (view instanceof ii3) {
                    bk3Var.S0.I0.i((ii3) view, false);
                    if (z) {
                        pm.i3(new ud((byte) 27), 500L);
                        break;
                    }
                }
                break;
            default:
                if (view instanceof ii3) {
                    bk3Var.S0.I0.i((ii3) view, false);
                    if (z) {
                        pm.i3(new ud((byte) 27), 500L);
                        break;
                    }
                }
                break;
        }
    }
}
