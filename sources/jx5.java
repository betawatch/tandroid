// default package

import android.view.KeyEvent;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class jx5 implements m8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wx5 b;

    public /* synthetic */ jx5(wx5 wx5Var, byte b) {
        this.a = b;
        this.b = wx5Var;
    }

    @Override // m8
    public final void n(KeyEvent keyEvent) {
        px5 px5Var;
        px5 px5Var2;
        byte b = this.a;
        wx5 wx5Var = this.b;
        switch (b) {
            case 0:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (px5Var = wx5Var.m) != null && px5Var.isShowing()) {
                    wx5Var.v();
                    break;
                }
                break;
            default:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (px5Var2 = wx5Var.m) != null && px5Var2.isShowing()) {
                    wx5Var.v();
                    break;
                }
                break;
        }
    }
}
