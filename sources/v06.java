// default package

import android.view.KeyEvent;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class v06 implements k8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h16 b;

    public /* synthetic */ v06(h16 h16Var, byte b) {
        this.a = b;
        this.b = h16Var;
    }

    @Override // k8
    public final void n(KeyEvent keyEvent) {
        a16 a16Var;
        a16 a16Var2;
        byte b = this.a;
        h16 h16Var = this.b;
        switch (b) {
            case 0:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (a16Var = h16Var.m) != null && a16Var.isShowing()) {
                    h16Var.v();
                    break;
                }
                break;
            default:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (a16Var2 = h16Var.m) != null && a16Var2.isShowing()) {
                    h16Var.v();
                    break;
                }
                break;
        }
    }
}
