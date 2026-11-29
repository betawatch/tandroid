// default package

import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class dk9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hl9 b;
    public final /* synthetic */ ml0 c;
    public final /* synthetic */ int d;

    public /* synthetic */ dk9(hl9 hl9Var, ml0 ml0Var, int i, byte b) {
        this.a = b;
        this.b = hl9Var;
        this.c = ml0Var;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View E1;
        byte b = this.a;
        int i = this.d;
        ml0 ml0Var = this.c;
        hl9 hl9Var = this.b;
        switch (b) {
            case 0:
                E1 = ml0Var != null ? hl9Var.E1(ml0Var) : null;
                if (E1 instanceof cp9) {
                    cp9 cp9Var = (cp9) E1;
                    cp9Var.A();
                    cp9Var.getEditText().setSelection(Math.min(i, cp9Var.getEditText().length()));
                    break;
                }
                break;
            case 1:
                E1 = ml0Var != null ? hl9Var.E1(ml0Var) : null;
                if (E1 instanceof cp9) {
                    cp9 cp9Var2 = (cp9) E1;
                    cp9Var2.A();
                    cp9Var2.getEditText().setSelection(Math.min(i, cp9Var2.getEditText().length()));
                    break;
                }
                break;
            case 2:
                View E12 = hl9Var.E1(ml0Var);
                if (E12 instanceof cp9) {
                    cp9 cp9Var3 = (cp9) E12;
                    cp9Var3.A();
                    cp9Var3.getEditText().setSelection(Math.max(0, Math.min(i, cp9Var3.getEditText().length())));
                    break;
                }
                break;
            case 3:
                View E13 = hl9Var.E1(ml0Var);
                if (E13 instanceof cp9) {
                    cp9 cp9Var4 = (cp9) E13;
                    cp9Var4.A();
                    cp9Var4.getEditText().setSelection(Math.max(0, Math.min(i, cp9Var4.getEditText().length())));
                    break;
                }
                break;
            case 4:
                View E14 = hl9Var.E1(ml0Var);
                if (E14 instanceof cp9) {
                    cp9 cp9Var5 = (cp9) E14;
                    cp9Var5.A();
                    cp9Var5.getEditText().setSelection(Math.max(0, Math.min(i, cp9Var5.getEditText().length())));
                    break;
                }
                break;
            default:
                View E15 = hl9Var.E1(ml0Var);
                if (E15 instanceof cp9) {
                    cp9 cp9Var6 = (cp9) E15;
                    cp9Var6.A();
                    cp9Var6.getEditText().setSelection(Math.max(0, Math.min(i, cp9Var6.getEditText().length())));
                    break;
                }
                break;
        }
    }
}
