// default package

import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class lk9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hl9 b;
    public final /* synthetic */ ml0 c;

    public /* synthetic */ lk9(hl9 hl9Var, ml0 ml0Var, byte b) {
        this.a = b;
        this.b = hl9Var;
        this.c = ml0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ml0 ml0Var = this.c;
        hl9 hl9Var = this.b;
        switch (b) {
            case 0:
                View E1 = hl9Var.E1(ml0Var);
                if (E1 instanceof cp9) {
                    cp9 cp9Var = (cp9) E1;
                    cp9Var.A();
                    cp9Var.getEditText().setSelection(0);
                    break;
                }
                break;
            case 1:
                hl9Var.b3(ml0Var);
                break;
            case 2:
                hl9Var.b3(ml0Var);
                break;
            case 3:
                hl9Var.c3(ml0Var);
                break;
            case 4:
                hl9Var.b3(ml0Var);
                break;
            default:
                hl9Var.b3(ml0Var);
                break;
        }
    }
}
