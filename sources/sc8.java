// default package

import android.view.KeyEvent;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sc8 implements vw4, k8, oj {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wc8 b;

    public /* synthetic */ sc8(wc8 wc8Var, byte b) {
        this.a = b;
        this.b = wc8Var;
    }

    @Override // vw4
    public final boolean c(ls6 ls6Var) {
        byte b = this.a;
        wc8 wc8Var = this.b;
        switch (b) {
        }
        return wc8Var.b.containsValue(ls6Var);
    }

    @Override // k8
    public final void j(KeyEvent keyEvent) {
        wc8 wc8Var;
        m8 m8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m8Var = (wc8Var = this.b).L) != null && m8Var.isShowing()) {
            wc8Var.L.d(true);
        }
    }

    @Override // oj
    public final void y(int i, int i2, boolean z) {
        byte b = this.a;
        wc8 wc8Var = this.b;
        switch (b) {
            case 3:
                wc8Var.a0(wc8Var.b, wc8Var.c, z, i);
                wc8Var.finishFragment();
                break;
            default:
                wc8Var.a0(wc8Var.b, wc8Var.c, z, i);
                wc8Var.finishFragment();
                break;
        }
    }
}
