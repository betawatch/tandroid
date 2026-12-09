// default package

import android.view.KeyEvent;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mf8 implements px4, m8, bk {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qf8 b;

    public /* synthetic */ mf8(qf8 qf8Var, byte b) {
        this.a = b;
        this.b = qf8Var;
    }

    @Override // bk
    public final void A(int i, int i2, boolean z) {
        byte b = this.a;
        qf8 qf8Var = this.b;
        switch (b) {
            case 3:
                qf8Var.a0(qf8Var.b, qf8Var.c, z, i);
                qf8Var.finishFragment();
                break;
            default:
                qf8Var.a0(qf8Var.b, qf8Var.c, z, i);
                qf8Var.finishFragment();
                break;
        }
    }

    @Override // px4
    public final boolean d(hu6 hu6Var) {
        byte b = this.a;
        qf8 qf8Var = this.b;
        switch (b) {
        }
        return qf8Var.b.containsValue(hu6Var);
    }

    @Override // m8
    public final void h(KeyEvent keyEvent) {
        qf8 qf8Var;
        o8 o8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = (qf8Var = this.b).L) != null && o8Var.isShowing()) {
            qf8Var.L.d(true);
        }
    }
}
