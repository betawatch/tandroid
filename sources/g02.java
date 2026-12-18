// default package

import android.view.KeyEvent;
import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g02 implements View.OnKeyListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s55 b;

    public /* synthetic */ g02(s55 s55Var, byte b) {
        this.a = b;
        this.b = s55Var;
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        byte b = this.a;
        s55 s55Var = this.b;
        switch (b) {
            case 0:
                if (i == 4) {
                    if (keyEvent.getAction() == 1 && !s55Var.d()) {
                        s55Var.c(null);
                    }
                    break;
                }
                break;
            case 1:
                if (i == 4) {
                    if (keyEvent.getAction() == 1 && !s55Var.d()) {
                        s55Var.c(null);
                    }
                    break;
                }
                break;
            case 2:
                if (i == 4) {
                    if (keyEvent.getAction() == 1 && !s55Var.d()) {
                        s55Var.c(null);
                    }
                    break;
                }
                break;
            case 3:
                if (i == 4) {
                    if (keyEvent.getAction() == 1) {
                        s55Var.c(null);
                    }
                    break;
                }
                break;
            default:
                if (i == 4) {
                    if (keyEvent.getAction() == 1) {
                        s55Var.c(null);
                    }
                    break;
                }
                break;
        }
        return true;
    }
}
