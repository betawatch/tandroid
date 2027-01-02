// default package

import android.view.KeyEvent;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class px1 implements View.OnKeyListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iy4 b;

    public /* synthetic */ px1(iy4 iy4Var, byte b) {
        this.a = b;
        this.b = iy4Var;
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        byte b = this.a;
        iy4 iy4Var = this.b;
        switch (b) {
            case 0:
                if (i == 4) {
                    if (keyEvent.getAction() == 1 && !iy4Var.d()) {
                        iy4Var.c(null);
                    }
                    break;
                }
                break;
            case 1:
                if (i == 4) {
                    if (keyEvent.getAction() == 1 && !iy4Var.d()) {
                        iy4Var.c(null);
                    }
                    break;
                }
                break;
            case 2:
                if (i == 4) {
                    if (keyEvent.getAction() == 1 && !iy4Var.d()) {
                        iy4Var.c(null);
                    }
                    break;
                }
                break;
            case 3:
                if (i == 4) {
                    if (keyEvent.getAction() == 1) {
                        iy4Var.c(null);
                    }
                    break;
                }
                break;
            case 4:
                if (i == 4) {
                    if (keyEvent.getAction() == 1) {
                        iy4Var.c(null);
                    }
                    break;
                }
                break;
            default:
                if (i == 4) {
                    if (keyEvent.getAction() == 1) {
                        iy4Var.c(null);
                    }
                    break;
                }
                break;
        }
        return true;
    }
}
