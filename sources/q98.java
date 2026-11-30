// default package

import android.view.KeyEvent;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q98 implements gj, k8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u98 b;

    public /* synthetic */ q98(u98 u98Var, byte b) {
        this.a = b;
        this.b = u98Var;
    }

    @Override // k8
    public final void o(KeyEvent keyEvent) {
        u98 u98Var;
        m8 m8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m8Var = (u98Var = this.b).J) != null && m8Var.isShowing()) {
            u98Var.J.d(true);
        }
    }

    @Override // gj
    public final void y(int i, int i2, boolean z) {
        byte b = this.a;
        u98 u98Var = this.b;
        switch (b) {
            case 0:
                u98Var.Y(u98Var.b, u98Var.c, z, i);
                u98Var.finishFragment();
                break;
            default:
                u98Var.Y(u98Var.b, u98Var.c, z, i);
                u98Var.finishFragment();
                break;
        }
    }
}
