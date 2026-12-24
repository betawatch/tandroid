// default package

import android.view.KeyEvent;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u66 implements m8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g76 b;

    public /* synthetic */ u66(g76 g76Var, byte b) {
        this.a = b;
        this.b = g76Var;
    }

    @Override // m8
    public final void n(KeyEvent keyEvent) {
        z66 z66Var;
        z66 z66Var2;
        byte b = this.a;
        g76 g76Var = this.b;
        switch (b) {
            case 0:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (z66Var = g76Var.m) != null && z66Var.isShowing()) {
                    g76Var.v();
                    break;
                }
                break;
            default:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (z66Var2 = g76Var.m) != null && z66Var2.isShowing()) {
                    g76Var.v();
                    break;
                }
                break;
        }
    }
}
