// default package

import android.view.KeyEvent;
import android.view.View;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ez1 implements View.OnKeyListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jz4 b;

    public /* synthetic */ ez1(jz4 jz4Var, byte b) {
        this.a = b;
        this.b = jz4Var;
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        byte b = this.a;
        jz4 jz4Var = this.b;
        switch (b) {
            case 0:
                if (i == 4) {
                    if (keyEvent.getAction() == 1 && !jz4Var.d()) {
                        jz4Var.c(null);
                    }
                    break;
                }
                break;
            case 1:
                if (i == 4) {
                    if (keyEvent.getAction() == 1 && !jz4Var.d()) {
                        jz4Var.c(null);
                    }
                    break;
                }
                break;
            case 2:
                if (i == 4) {
                    if (keyEvent.getAction() == 1 && !jz4Var.d()) {
                        jz4Var.c(null);
                    }
                    break;
                }
                break;
            case 3:
                if (i == 4) {
                    if (keyEvent.getAction() == 1) {
                        jz4Var.c(null);
                    }
                    break;
                }
                break;
            default:
                if (i == 4) {
                    if (keyEvent.getAction() == 1) {
                        jz4Var.c(null);
                    }
                    break;
                }
                break;
        }
        return true;
    }
}
