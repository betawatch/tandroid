// default package

import android.view.KeyEvent;
import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ey1 implements View.OnKeyListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ww4 b;

    public /* synthetic */ ey1(ww4 ww4Var, byte b) {
        this.a = b;
        this.b = ww4Var;
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        byte b = this.a;
        ww4 ww4Var = this.b;
        switch (b) {
            case 0:
                if (i == 4) {
                    if (keyEvent.getAction() == 1 && !ww4Var.d()) {
                        ww4Var.c(null);
                    }
                    break;
                }
                break;
            case 1:
                if (i == 4) {
                    if (keyEvent.getAction() == 1 && !ww4Var.d()) {
                        ww4Var.c(null);
                    }
                    break;
                }
                break;
            case 2:
                if (i == 4) {
                    if (keyEvent.getAction() == 1 && !ww4Var.d()) {
                        ww4Var.c(null);
                    }
                    break;
                }
                break;
            case 3:
                if (i == 4) {
                    if (keyEvent.getAction() == 1) {
                        ww4Var.c(null);
                    }
                    break;
                }
                break;
            default:
                if (i == 4) {
                    if (keyEvent.getAction() == 1) {
                        ww4Var.c(null);
                    }
                    break;
                }
                break;
        }
        return true;
    }
}
