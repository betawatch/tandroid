// default package

import android.view.KeyEvent;
import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qy1 implements View.OnKeyListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oy4 b;

    public /* synthetic */ qy1(oy4 oy4Var, byte b) {
        this.a = b;
        this.b = oy4Var;
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        byte b = this.a;
        oy4 oy4Var = this.b;
        switch (b) {
            case 0:
                if (i == 4) {
                    if (keyEvent.getAction() == 1 && !oy4Var.d()) {
                        oy4Var.c(null);
                    }
                    break;
                }
                break;
            case 1:
                if (i == 4) {
                    if (keyEvent.getAction() == 1 && !oy4Var.d()) {
                        oy4Var.c(null);
                    }
                    break;
                }
                break;
            case 2:
                if (i == 4) {
                    if (keyEvent.getAction() == 1 && !oy4Var.d()) {
                        oy4Var.c(null);
                    }
                    break;
                }
                break;
            case 3:
                if (i == 4) {
                    if (keyEvent.getAction() == 1) {
                        oy4Var.c(null);
                    }
                    break;
                }
                break;
            default:
                if (i == 4) {
                    if (keyEvent.getAction() == 1) {
                        oy4Var.c(null);
                    }
                    break;
                }
                break;
        }
        return true;
    }
}
