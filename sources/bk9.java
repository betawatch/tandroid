// default package

import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class bk9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xk9 b;
    public final /* synthetic */ mk0 c;

    public /* synthetic */ bk9(xk9 xk9Var, mk0 mk0Var, byte b) {
        this.a = b;
        this.b = xk9Var;
        this.c = mk0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mk0 mk0Var = this.c;
        xk9 xk9Var = this.b;
        switch (b) {
            case 0:
                View F1 = xk9Var.F1(mk0Var);
                if (F1 instanceof so9) {
                    so9 so9Var = (so9) F1;
                    so9Var.A();
                    so9Var.getEditText().setSelection(0);
                    break;
                }
                break;
            case 1:
                xk9Var.c3(mk0Var);
                break;
            case 2:
                xk9Var.c3(mk0Var);
                break;
            case 3:
                xk9Var.d3(mk0Var);
                break;
            case 4:
                xk9Var.c3(mk0Var);
                break;
            default:
                xk9Var.c3(mk0Var);
                break;
        }
    }
}
