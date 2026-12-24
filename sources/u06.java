// default package

import android.view.KeyEvent;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u06 implements m8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g16 b;

    public /* synthetic */ u06(g16 g16Var, byte b) {
        this.a = b;
        this.b = g16Var;
    }

    @Override // m8
    public final void m(KeyEvent keyEvent) {
        z06 z06Var;
        z06 z06Var2;
        byte b = this.a;
        g16 g16Var = this.b;
        switch (b) {
            case 0:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (z06Var = g16Var.m) != null && z06Var.isShowing()) {
                    g16Var.v();
                    break;
                }
                break;
            default:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (z06Var2 = g16Var.m) != null && z06Var2.isShowing()) {
                    g16Var.v();
                    break;
                }
                break;
        }
    }
}
