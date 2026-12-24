// default package

import android.view.View;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class fs9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ht9 b;
    public final /* synthetic */ vl0 c;
    public final /* synthetic */ int d;

    public /* synthetic */ fs9(ht9 ht9Var, vl0 vl0Var, int i, byte b) {
        this.a = b;
        this.b = ht9Var;
        this.c = vl0Var;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View K1;
        byte b = this.a;
        int i = this.d;
        vl0 vl0Var = this.c;
        ht9 ht9Var = this.b;
        switch (b) {
            case 0:
                K1 = vl0Var != null ? ht9Var.K1(vl0Var) : null;
                if (K1 instanceof dx9) {
                    dx9 dx9Var = (dx9) K1;
                    dx9Var.A();
                    dx9Var.getEditText().setSelection(Math.min(i, dx9Var.getEditText().length()));
                    break;
                }
                break;
            case 1:
                K1 = vl0Var != null ? ht9Var.K1(vl0Var) : null;
                if (K1 instanceof dx9) {
                    dx9 dx9Var2 = (dx9) K1;
                    dx9Var2.A();
                    dx9Var2.getEditText().setSelection(Math.min(i, dx9Var2.getEditText().length()));
                    break;
                }
                break;
            case 2:
                View K12 = ht9Var.K1(vl0Var);
                if (K12 instanceof dx9) {
                    dx9 dx9Var3 = (dx9) K12;
                    dx9Var3.A();
                    dx9Var3.getEditText().setSelection(Math.max(0, Math.min(i, dx9Var3.getEditText().length())));
                    break;
                }
                break;
            case 3:
                View K13 = ht9Var.K1(vl0Var);
                if (K13 instanceof dx9) {
                    dx9 dx9Var4 = (dx9) K13;
                    dx9Var4.A();
                    dx9Var4.getEditText().setSelection(Math.max(0, Math.min(i, dx9Var4.getEditText().length())));
                    break;
                }
                break;
            case 4:
                View K14 = ht9Var.K1(vl0Var);
                if (K14 instanceof dx9) {
                    dx9 dx9Var5 = (dx9) K14;
                    dx9Var5.A();
                    dx9Var5.getEditText().setSelection(Math.max(0, Math.min(i, dx9Var5.getEditText().length())));
                    break;
                }
                break;
            default:
                View K15 = ht9Var.K1(vl0Var);
                if (K15 instanceof dx9) {
                    dx9 dx9Var6 = (dx9) K15;
                    dx9Var6.A();
                    dx9Var6.getEditText().setSelection(Math.max(0, Math.min(i, dx9Var6.getEditText().length())));
                    break;
                }
                break;
        }
    }
}
