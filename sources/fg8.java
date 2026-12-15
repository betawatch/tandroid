// default package

import android.view.KeyEvent;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fg8 implements by4, m8, bk {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jg8 b;

    public /* synthetic */ fg8(jg8 jg8Var, byte b) {
        this.a = b;
        this.b = jg8Var;
    }

    @Override // bk
    public final void H(int i, int i2, boolean z) {
        byte b = this.a;
        jg8 jg8Var = this.b;
        switch (b) {
            case 3:
                jg8Var.b0(jg8Var.b, jg8Var.c, z, i);
                jg8Var.finishFragment();
                break;
            default:
                jg8Var.b0(jg8Var.b, jg8Var.c, z, i);
                jg8Var.finishFragment();
                break;
        }
    }

    @Override // by4
    public final boolean d(qu6 qu6Var) {
        byte b = this.a;
        jg8 jg8Var = this.b;
        switch (b) {
        }
        return jg8Var.b.containsValue(qu6Var);
    }

    @Override // m8
    public final void n(KeyEvent keyEvent) {
        jg8 jg8Var;
        o8 o8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = (jg8Var = this.b).L) != null && o8Var.isShowing()) {
            jg8Var.L.d(true);
        }
    }
}
