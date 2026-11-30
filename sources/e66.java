// default package

import android.view.KeyEvent;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e66 implements ed, k8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l66 b;

    public /* synthetic */ e66(l66 l66Var, byte b) {
        this.a = b;
        this.b = l66Var;
    }

    @Override // k8
    public final void o(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0) {
            l66 l66Var = this.b;
            if (l66Var.s.isShowing()) {
                l66Var.s.d(true);
            }
        }
    }

    @Override // ed
    public final void w(hd hdVar, int i) {
        byte b = this.a;
        l66 l66Var = this.b;
        switch (b) {
            case 0:
                k66 k66Var = l66Var.r;
                if (k66Var != null) {
                    k66Var.g();
                    break;
                }
                break;
            default:
                k66 k66Var2 = l66Var.r;
                if (k66Var2 != null) {
                    k66Var2.d();
                    break;
                }
                break;
        }
    }
}
