// default package

import android.view.KeyEvent;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ig8 implements dy4, m8, bk {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mg8 b;

    public /* synthetic */ ig8(mg8 mg8Var, byte b) {
        this.a = b;
        this.b = mg8Var;
    }

    @Override // bk
    public final void H(int i, int i2, boolean z) {
        byte b = this.a;
        mg8 mg8Var = this.b;
        switch (b) {
            case 3:
                mg8Var.b0(mg8Var.b, mg8Var.c, z, i);
                mg8Var.finishFragment();
                break;
            default:
                mg8Var.b0(mg8Var.b, mg8Var.c, z, i);
                mg8Var.finishFragment();
                break;
        }
    }

    @Override // dy4
    public final boolean d(tu6 tu6Var) {
        byte b = this.a;
        mg8 mg8Var = this.b;
        switch (b) {
        }
        return mg8Var.b.containsValue(tu6Var);
    }

    @Override // m8
    public final void n(KeyEvent keyEvent) {
        mg8 mg8Var;
        o8 o8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = (mg8Var = this.b).L) != null && o8Var.isShowing()) {
            mg8Var.L.d(true);
        }
    }
}
