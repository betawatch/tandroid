// default package

import android.view.KeyEvent;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ci6 implements m8, ve {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ji6 b;

    public /* synthetic */ ci6(ji6 ji6Var, byte b) {
        this.a = b;
        this.b = ji6Var;
    }

    @Override // m8
    public final void n(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0) {
            ji6 ji6Var = this.b;
            if (ji6Var.s.isShowing()) {
                ji6Var.s.d(true);
            }
        }
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        byte b = this.a;
        ji6 ji6Var = this.b;
        switch (b) {
            case 1:
                ii6 ii6Var = ji6Var.r;
                if (ii6Var != null) {
                    ii6Var.d();
                    break;
                }
                break;
            default:
                ii6 ii6Var2 = ji6Var.r;
                if (ii6Var2 != null) {
                    ii6Var2.f();
                    break;
                }
                break;
        }
    }
}
