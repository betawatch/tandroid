// default package

import android.view.KeyEvent;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i76 implements fd, k8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p76 b;

    public /* synthetic */ i76(p76 p76Var, byte b) {
        this.a = b;
        this.b = p76Var;
    }

    @Override // k8
    public final void q(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0) {
            p76 p76Var = this.b;
            if (p76Var.s.isShowing()) {
                p76Var.s.d(true);
            }
        }
    }

    @Override // fd
    public final void u(id idVar, int i) {
        byte b = this.a;
        p76 p76Var = this.b;
        switch (b) {
            case 0:
                o76 o76Var = p76Var.r;
                if (o76Var != null) {
                    o76Var.i();
                    break;
                }
                break;
            default:
                o76 o76Var2 = p76Var.r;
                if (o76Var2 != null) {
                    o76Var2.e();
                    break;
                }
                break;
        }
    }
}
