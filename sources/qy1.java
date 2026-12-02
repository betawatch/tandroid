// default package

import android.view.KeyEvent;
import android.view.View;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qy1 implements View.OnKeyListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ny4 b;

    public /* synthetic */ qy1(ny4 ny4Var, byte b) {
        this.a = b;
        this.b = ny4Var;
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        byte b = this.a;
        ny4 ny4Var = this.b;
        switch (b) {
            case 0:
                if (i == 4) {
                    if (keyEvent.getAction() == 1 && !ny4Var.d()) {
                        ny4Var.c(null);
                    }
                    break;
                }
                break;
            case 1:
                if (i == 4) {
                    if (keyEvent.getAction() == 1 && !ny4Var.d()) {
                        ny4Var.c(null);
                    }
                    break;
                }
                break;
            case 2:
                if (i == 4) {
                    if (keyEvent.getAction() == 1 && !ny4Var.d()) {
                        ny4Var.c(null);
                    }
                    break;
                }
                break;
            case 3:
                if (i == 4) {
                    if (keyEvent.getAction() == 1) {
                        ny4Var.c(null);
                    }
                    break;
                }
                break;
            default:
                if (i == 4) {
                    if (keyEvent.getAction() == 1) {
                        ny4Var.c(null);
                    }
                    break;
                }
                break;
        }
        return true;
    }
}
