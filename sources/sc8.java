// default package

import android.view.KeyEvent;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sc8 implements ww4, k8, pj {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wc8 b;

    public /* synthetic */ sc8(wc8 wc8Var, byte b) {
        this.a = b;
        this.b = wc8Var;
    }

    @Override // ww4
    public final boolean c(ms6 ms6Var) {
        byte b = this.a;
        wc8 wc8Var = this.b;
        switch (b) {
        }
        return wc8Var.b.containsValue(ms6Var);
    }

    @Override // k8
    public final void j(KeyEvent keyEvent) {
        wc8 wc8Var;
        m8 m8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m8Var = (wc8Var = this.b).L) != null && m8Var.isShowing()) {
            wc8Var.L.d(true);
        }
    }

    @Override // pj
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
