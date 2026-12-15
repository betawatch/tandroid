// default package

import android.view.KeyEvent;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h06 implements m8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t06 b;

    public /* synthetic */ h06(t06 t06Var, byte b) {
        this.a = b;
        this.b = t06Var;
    }

    @Override // m8
    public final void n(KeyEvent keyEvent) {
        m06 m06Var;
        m06 m06Var2;
        byte b = this.a;
        t06 t06Var = this.b;
        switch (b) {
            case 0:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m06Var = t06Var.m) != null && m06Var.isShowing()) {
                    t06Var.v();
                    break;
                }
                break;
            default:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m06Var2 = t06Var.m) != null && m06Var2.isShowing()) {
                    t06Var.v();
                    break;
                }
                break;
        }
    }
}
