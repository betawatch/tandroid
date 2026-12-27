// default package

import android.view.KeyEvent;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jn8 implements e35, m8, bl {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nn8 b;

    public /* synthetic */ jn8(nn8 nn8Var, byte b) {
        this.a = b;
        this.b = nn8Var;
    }

    @Override // bl
    public final void D(int i, int i2, boolean z) {
        byte b = this.a;
        nn8 nn8Var = this.b;
        switch (b) {
            case 3:
                nn8Var.i0(nn8Var.b, nn8Var.c, z, i);
                nn8Var.finishFragment();
                break;
            default:
                nn8Var.i0(nn8Var.b, nn8Var.c, z, i);
                nn8Var.finishFragment();
                break;
        }
    }

    @Override // e35
    public final boolean c(f17 f17Var) {
        byte b = this.a;
        nn8 nn8Var = this.b;
        switch (b) {
        }
        return nn8Var.b.containsValue(f17Var);
    }

    @Override // m8
    public final void n(KeyEvent keyEvent) {
        nn8 nn8Var;
        o8 o8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = (nn8Var = this.b).O) != null && o8Var.isShowing()) {
            nn8Var.O.d(true);
        }
    }
}
