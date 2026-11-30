// default package

import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class tj9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xk9 b;
    public final /* synthetic */ mk0 c;
    public final /* synthetic */ int d;

    public /* synthetic */ tj9(xk9 xk9Var, mk0 mk0Var, int i, byte b) {
        this.a = b;
        this.b = xk9Var;
        this.c = mk0Var;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View F1;
        byte b = this.a;
        int i = this.d;
        mk0 mk0Var = this.c;
        xk9 xk9Var = this.b;
        switch (b) {
            case 0:
                F1 = mk0Var != null ? xk9Var.F1(mk0Var) : null;
                if (F1 instanceof so9) {
                    so9 so9Var = (so9) F1;
                    so9Var.A();
                    so9Var.getEditText().setSelection(Math.min(i, so9Var.getEditText().length()));
                    break;
                }
                break;
            case 1:
                F1 = mk0Var != null ? xk9Var.F1(mk0Var) : null;
                if (F1 instanceof so9) {
                    so9 so9Var2 = (so9) F1;
                    so9Var2.A();
                    so9Var2.getEditText().setSelection(Math.min(i, so9Var2.getEditText().length()));
                    break;
                }
                break;
            case 2:
                View F12 = xk9Var.F1(mk0Var);
                if (F12 instanceof so9) {
                    so9 so9Var3 = (so9) F12;
                    so9Var3.A();
                    so9Var3.getEditText().setSelection(Math.max(0, Math.min(i, so9Var3.getEditText().length())));
                    break;
                }
                break;
            case 3:
                View F13 = xk9Var.F1(mk0Var);
                if (F13 instanceof so9) {
                    so9 so9Var4 = (so9) F13;
                    so9Var4.A();
                    so9Var4.getEditText().setSelection(Math.max(0, Math.min(i, so9Var4.getEditText().length())));
                    break;
                }
                break;
            case 4:
                View F14 = xk9Var.F1(mk0Var);
                if (F14 instanceof so9) {
                    so9 so9Var5 = (so9) F14;
                    so9Var5.A();
                    so9Var5.getEditText().setSelection(Math.max(0, Math.min(i, so9Var5.getEditText().length())));
                    break;
                }
                break;
            default:
                View F15 = xk9Var.F1(mk0Var);
                if (F15 instanceof so9) {
                    so9 so9Var6 = (so9) F15;
                    so9Var6.A();
                    so9Var6.getEditText().setSelection(Math.max(0, Math.min(i, so9Var6.getEditText().length())));
                    break;
                }
                break;
        }
    }
}
