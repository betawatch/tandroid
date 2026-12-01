// default package

import android.view.KeyEvent;
import android.view.View;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
