// default package

import android.view.KeyEvent;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class cy1 implements View.OnKeyListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d05 b;

    public /* synthetic */ cy1(d05 d05Var, byte b) {
        this.a = b;
        this.b = d05Var;
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        byte b = this.a;
        d05 d05Var = this.b;
        switch (b) {
            case 0:
                if (i == 4) {
                    if (keyEvent.getAction() == 1 && !d05Var.d()) {
                        d05Var.c(null);
                    }
                    break;
                }
                break;
            case 1:
                if (i == 4) {
                    if (keyEvent.getAction() == 1 && !d05Var.d()) {
                        d05Var.c(null);
                    }
                    break;
                }
                break;
            case 2:
                if (i == 4) {
                    if (keyEvent.getAction() == 1 && !d05Var.d()) {
                        d05Var.c(null);
                    }
                    break;
                }
                break;
            case 3:
                if (i == 4) {
                    if (keyEvent.getAction() == 1) {
                        d05Var.c(null);
                    }
                    break;
                }
                break;
            case 4:
                if (i == 4) {
                    if (keyEvent.getAction() == 1) {
                        d05Var.c(null);
                    }
                    break;
                }
                break;
            default:
                if (i == 4) {
                    if (keyEvent.getAction() == 1) {
                        d05Var.c(null);
                    }
                    break;
                }
                break;
        }
        return true;
    }
}
