// default package

import android.view.KeyEvent;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ag8 implements fz4, k8, ok {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eg8 b;

    public /* synthetic */ ag8(eg8 eg8Var, byte b) {
        this.a = b;
        this.b = eg8Var;
    }

    @Override // ok
    public final void C(int i, int i2, boolean z) {
        byte b = this.a;
        eg8 eg8Var = this.b;
        switch (b) {
            case 3:
                eg8Var.i0(eg8Var.b, eg8Var.c, z, i);
                eg8Var.finishFragment();
                break;
            default:
                eg8Var.i0(eg8Var.b, eg8Var.c, z, i);
                eg8Var.finishFragment();
                break;
        }
    }

    @Override // fz4
    public final boolean b(uu6 uu6Var) {
        byte b = this.a;
        eg8 eg8Var = this.b;
        switch (b) {
        }
        return eg8Var.b.containsValue(uu6Var);
    }

    @Override // k8
    public final void n(KeyEvent keyEvent) {
        eg8 eg8Var;
        m8 m8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m8Var = (eg8Var = this.b).O) != null && m8Var.isShowing()) {
            eg8Var.O.d(true);
        }
    }
}
