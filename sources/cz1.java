// default package

import android.view.KeyEvent;
import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cz1 implements View.OnKeyListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rx4 b;

    public /* synthetic */ cz1(rx4 rx4Var, byte b) {
        this.a = b;
        this.b = rx4Var;
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        byte b = this.a;
        rx4 rx4Var = this.b;
        switch (b) {
            case 0:
                if (i == 4) {
                    if (keyEvent.getAction() == 1 && !rx4Var.d()) {
                        rx4Var.c(null);
                    }
                    break;
                }
                break;
            case 1:
                if (i == 4) {
                    if (keyEvent.getAction() == 1 && !rx4Var.d()) {
                        rx4Var.c(null);
                    }
                    break;
                }
                break;
            case 2:
                if (i == 4) {
                    if (keyEvent.getAction() == 1 && !rx4Var.d()) {
                        rx4Var.c(null);
                    }
                    break;
                }
                break;
            case 3:
                if (i == 4) {
                    if (keyEvent.getAction() == 1) {
                        rx4Var.c(null);
                    }
                    break;
                }
                break;
            default:
                if (i == 4) {
                    if (keyEvent.getAction() == 1) {
                        rx4Var.c(null);
                    }
                    break;
                }
                break;
        }
        return true;
    }
}
