// default package

import android.view.KeyEvent;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class no8 implements l35, m8, cl {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ro8 b;

    public /* synthetic */ no8(ro8 ro8Var, byte b) {
        this.a = b;
        this.b = ro8Var;
    }

    @Override // cl
    public final void B(int i, int i2, boolean z) {
        byte b = this.a;
        ro8 ro8Var = this.b;
        switch (b) {
            case 3:
                ro8Var.h0(ro8Var.b, ro8Var.c, z, i);
                ro8Var.finishFragment();
                break;
            default:
                ro8Var.h0(ro8Var.b, ro8Var.c, z, i);
                ro8Var.finishFragment();
                break;
        }
    }

    @Override // l35
    public final boolean d(a27 a27Var) {
        byte b = this.a;
        ro8 ro8Var = this.b;
        switch (b) {
        }
        return ro8Var.b.containsValue(a27Var);
    }

    @Override // m8
    public final void n(KeyEvent keyEvent) {
        ro8 ro8Var;
        o8 o8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = (ro8Var = this.b).O) != null && o8Var.isShowing()) {
            ro8Var.O.d(true);
        }
    }
}
