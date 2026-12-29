// default package

import android.view.KeyEvent;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class sh8 implements gz4, k8, ok {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wh8 b;

    public /* synthetic */ sh8(wh8 wh8Var, byte b) {
        this.a = b;
        this.b = wh8Var;
    }

    @Override // ok
    public final void C(int i, int i2, boolean z) {
        byte b = this.a;
        wh8 wh8Var = this.b;
        switch (b) {
            case 3:
                wh8Var.i0(wh8Var.b, wh8Var.c, z, i);
                wh8Var.finishFragment();
                break;
            default:
                wh8Var.i0(wh8Var.b, wh8Var.c, z, i);
                wh8Var.finishFragment();
                break;
        }
    }

    @Override // gz4
    public final boolean d(bw6 bw6Var) {
        byte b = this.a;
        wh8 wh8Var = this.b;
        switch (b) {
        }
        return wh8Var.b.containsValue(bw6Var);
    }

    @Override // k8
    public final void n(KeyEvent keyEvent) {
        wh8 wh8Var;
        m8 m8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m8Var = (wh8Var = this.b).O) != null && m8Var.isShowing()) {
            wh8Var.O.d(true);
        }
    }
}
