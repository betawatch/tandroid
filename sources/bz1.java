// default package

import android.view.KeyEvent;
import android.view.View;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bz1 implements View.OnKeyListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y15 b;

    public /* synthetic */ bz1(y15 y15Var, byte b) {
        this.a = b;
        this.b = y15Var;
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        byte b = this.a;
        y15 y15Var = this.b;
        switch (b) {
            case 0:
                if (i == 4) {
                    if (keyEvent.getAction() == 1 && !y15Var.d()) {
                        y15Var.c(null);
                    }
                    break;
                }
                break;
            case 1:
                if (i == 4) {
                    if (keyEvent.getAction() == 1 && !y15Var.d()) {
                        y15Var.c(null);
                    }
                    break;
                }
                break;
            case 2:
                if (i == 4) {
                    if (keyEvent.getAction() == 1 && !y15Var.d()) {
                        y15Var.c(null);
                    }
                    break;
                }
                break;
            case 3:
                if (i == 4) {
                    if (keyEvent.getAction() == 1) {
                        y15Var.c(null);
                    }
                    break;
                }
                break;
            default:
                if (i == 4) {
                    if (keyEvent.getAction() == 1) {
                        y15Var.c(null);
                    }
                    break;
                }
                break;
        }
        return true;
    }
}
