// default package

import android.view.KeyEvent;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ae8 implements fx4, l8, pj {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ee8 b;

    public /* synthetic */ ae8(ee8 ee8Var, byte b) {
        this.a = b;
        this.b = ee8Var;
    }

    @Override // fx4
    public final boolean c(ws6 ws6Var) {
        byte b = this.a;
        ee8 ee8Var = this.b;
        switch (b) {
        }
        return ee8Var.b.containsValue(ws6Var);
    }

    @Override // l8
    public final void m(KeyEvent keyEvent) {
        ee8 ee8Var;
        n8 n8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (n8Var = (ee8Var = this.b).L) != null && n8Var.isShowing()) {
            ee8Var.L.d(true);
        }
    }

    @Override // pj
    public final void y(int i, int i2, boolean z) {
        byte b = this.a;
        ee8 ee8Var = this.b;
        switch (b) {
            case 3:
                ee8Var.a0(ee8Var.b, ee8Var.c, z, i);
                ee8Var.finishFragment();
                break;
            default:
                ee8Var.a0(ee8Var.b, ee8Var.c, z, i);
                ee8Var.finishFragment();
                break;
        }
    }
}
