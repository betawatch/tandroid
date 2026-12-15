// default package

import android.view.KeyEvent;
import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iz1 implements View.OnKeyListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m15 b;

    public /* synthetic */ iz1(m15 m15Var, byte b) {
        this.a = b;
        this.b = m15Var;
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        byte b = this.a;
        m15 m15Var = this.b;
        switch (b) {
            case 0:
                if (i == 4) {
                    if (keyEvent.getAction() == 1 && !m15Var.d()) {
                        m15Var.c(null);
                    }
                    break;
                }
                break;
            case 1:
                if (i == 4) {
                    if (keyEvent.getAction() == 1 && !m15Var.d()) {
                        m15Var.c(null);
                    }
                    break;
                }
                break;
            case 2:
                if (i == 4) {
                    if (keyEvent.getAction() == 1 && !m15Var.d()) {
                        m15Var.c(null);
                    }
                    break;
                }
                break;
            case 3:
                if (i == 4) {
                    if (keyEvent.getAction() == 1) {
                        m15Var.c(null);
                    }
                    break;
                }
                break;
            default:
                if (i == 4) {
                    if (keyEvent.getAction() == 1) {
                        m15Var.c(null);
                    }
                    break;
                }
                break;
        }
        return true;
    }
}
