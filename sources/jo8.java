// default package

import android.view.KeyEvent;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jo8 implements f35, m8, bl {
    public final /* synthetic */ byte a;
    public final /* synthetic */ no8 b;

    public /* synthetic */ jo8(no8 no8Var, byte b) {
        this.a = b;
        this.b = no8Var;
    }

    @Override // bl
    public final void D(int i, int i2, boolean z) {
        byte b = this.a;
        no8 no8Var = this.b;
        switch (b) {
            case 3:
                no8Var.i0(no8Var.b, no8Var.c, z, i);
                no8Var.finishFragment();
                break;
            default:
                no8Var.i0(no8Var.b, no8Var.c, z, i);
                no8Var.finishFragment();
                break;
        }
    }

    @Override // f35
    public final boolean d(t17 t17Var) {
        byte b = this.a;
        no8 no8Var = this.b;
        switch (b) {
        }
        return no8Var.b.containsValue(t17Var);
    }

    @Override // m8
    public final void n(KeyEvent keyEvent) {
        no8 no8Var;
        o8 o8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = (no8Var = this.b).O) != null && o8Var.isShowing()) {
            no8Var.O.d(true);
        }
    }
}
