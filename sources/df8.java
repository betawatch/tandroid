// default package

import android.view.KeyEvent;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class df8 implements nx4, m8, ak {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hf8 b;

    public /* synthetic */ df8(hf8 hf8Var, byte b) {
        this.a = b;
        this.b = hf8Var;
    }

    @Override // nx4
    public final boolean d(vt6 vt6Var) {
        byte b = this.a;
        hf8 hf8Var = this.b;
        switch (b) {
        }
        return hf8Var.b.containsValue(vt6Var);
    }

    @Override // m8
    public final void h(KeyEvent keyEvent) {
        hf8 hf8Var;
        o8 o8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = (hf8Var = this.b).L) != null && o8Var.isShowing()) {
            hf8Var.L.d(true);
        }
    }

    @Override // ak
    public final void s(int i, int i2, boolean z) {
        byte b = this.a;
        hf8 hf8Var = this.b;
        switch (b) {
            case 3:
                hf8Var.b0(hf8Var.b, hf8Var.c, z, i);
                hf8Var.finishFragment();
                break;
            default:
                hf8Var.b0(hf8Var.b, hf8Var.c, z, i);
                hf8Var.finishFragment();
                break;
        }
    }
}
