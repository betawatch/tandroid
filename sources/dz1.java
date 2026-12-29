// default package

import android.view.KeyEvent;
import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class dz1 implements View.OnKeyListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t25 b;

    public /* synthetic */ dz1(t25 t25Var, byte b) {
        this.a = b;
        this.b = t25Var;
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        byte b = this.a;
        t25 t25Var = this.b;
        switch (b) {
            case 0:
                if (i == 4) {
                    if (keyEvent.getAction() == 1 && !t25Var.d()) {
                        t25Var.c(null);
                    }
                    break;
                }
                break;
            case 1:
                if (i == 4) {
                    if (keyEvent.getAction() == 1 && !t25Var.d()) {
                        t25Var.c(null);
                    }
                    break;
                }
                break;
            case 2:
                if (i == 4) {
                    if (keyEvent.getAction() == 1 && !t25Var.d()) {
                        t25Var.c(null);
                    }
                    break;
                }
                break;
            case 3:
                if (i == 4) {
                    if (keyEvent.getAction() == 1) {
                        t25Var.c(null);
                    }
                    break;
                }
                break;
            case 4:
                if (i == 4) {
                    if (keyEvent.getAction() == 1) {
                        t25Var.c(null);
                    }
                    break;
                }
                break;
            default:
                if (i == 4) {
                    if (keyEvent.getAction() == 1) {
                        t25Var.c(null);
                    }
                    break;
                }
                break;
        }
        return true;
    }
}
