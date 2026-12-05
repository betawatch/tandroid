// default package

import android.view.KeyEvent;
import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dz1 implements View.OnKeyListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rz4 b;

    public /* synthetic */ dz1(rz4 rz4Var, byte b) {
        this.a = b;
        this.b = rz4Var;
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        byte b = this.a;
        rz4 rz4Var = this.b;
        switch (b) {
            case 0:
                if (i == 4) {
                    if (keyEvent.getAction() == 1 && !rz4Var.d()) {
                        rz4Var.c(null);
                    }
                    break;
                }
                break;
            case 1:
                if (i == 4) {
                    if (keyEvent.getAction() == 1 && !rz4Var.d()) {
                        rz4Var.c(null);
                    }
                    break;
                }
                break;
            case 2:
                if (i == 4) {
                    if (keyEvent.getAction() == 1 && !rz4Var.d()) {
                        rz4Var.c(null);
                    }
                    break;
                }
                break;
            case 3:
                if (i == 4) {
                    if (keyEvent.getAction() == 1) {
                        rz4Var.c(null);
                    }
                    break;
                }
                break;
            default:
                if (i == 4) {
                    if (keyEvent.getAction() == 1) {
                        rz4Var.c(null);
                    }
                    break;
                }
                break;
        }
        return true;
    }
}
