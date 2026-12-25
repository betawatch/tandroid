// default package

import android.view.KeyEvent;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class nn8 implements j35, m8, cl {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rn8 b;

    public /* synthetic */ nn8(rn8 rn8Var, byte b) {
        this.a = b;
        this.b = rn8Var;
    }

    @Override // cl
    public final void B(int i, int i2, boolean z) {
        byte b = this.a;
        rn8 rn8Var = this.b;
        switch (b) {
            case 3:
                rn8Var.h0(rn8Var.b, rn8Var.c, z, i);
                rn8Var.finishFragment();
                break;
            default:
                rn8Var.h0(rn8Var.b, rn8Var.c, z, i);
                rn8Var.finishFragment();
                break;
        }
    }

    @Override // j35
    public final boolean c(l17 l17Var) {
        byte b = this.a;
        rn8 rn8Var = this.b;
        switch (b) {
        }
        return rn8Var.b.containsValue(l17Var);
    }

    @Override // m8
    public final void n(KeyEvent keyEvent) {
        rn8 rn8Var;
        o8 o8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = (rn8Var = this.b).O) != null && o8Var.isShowing()) {
            rn8Var.O.d(true);
        }
    }
}
