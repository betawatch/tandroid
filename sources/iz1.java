// default package

import android.view.KeyEvent;
import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iz1 implements View.OnKeyListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o15 b;

    public /* synthetic */ iz1(o15 o15Var, byte b) {
        this.a = b;
        this.b = o15Var;
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        byte b = this.a;
        o15 o15Var = this.b;
        switch (b) {
            case 0:
                if (i == 4) {
                    if (keyEvent.getAction() == 1 && !o15Var.d()) {
                        o15Var.c(null);
                    }
                    break;
                }
                break;
            case 1:
                if (i == 4) {
                    if (keyEvent.getAction() == 1 && !o15Var.d()) {
                        o15Var.c(null);
                    }
                    break;
                }
                break;
            case 2:
                if (i == 4) {
                    if (keyEvent.getAction() == 1 && !o15Var.d()) {
                        o15Var.c(null);
                    }
                    break;
                }
                break;
            case 3:
                if (i == 4) {
                    if (keyEvent.getAction() == 1) {
                        o15Var.c(null);
                    }
                    break;
                }
                break;
            default:
                if (i == 4) {
                    if (keyEvent.getAction() == 1) {
                        o15Var.c(null);
                    }
                    break;
                }
                break;
        }
        return true;
    }
}
