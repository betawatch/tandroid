// default package

import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class hq9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jr9 b;
    public final /* synthetic */ wl0 c;
    public final /* synthetic */ int d;

    public /* synthetic */ hq9(jr9 jr9Var, wl0 wl0Var, int i, byte b) {
        this.a = b;
        this.b = jr9Var;
        this.c = wl0Var;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View J1;
        byte b = this.a;
        int i = this.d;
        wl0 wl0Var = this.c;
        jr9 jr9Var = this.b;
        switch (b) {
            case 0:
                J1 = wl0Var != null ? jr9Var.J1(wl0Var) : null;
                if (J1 instanceof fv9) {
                    fv9 fv9Var = (fv9) J1;
                    fv9Var.A();
                    fv9Var.getEditText().setSelection(Math.min(i, fv9Var.getEditText().length()));
                    break;
                }
                break;
            case 1:
                J1 = wl0Var != null ? jr9Var.J1(wl0Var) : null;
                if (J1 instanceof fv9) {
                    fv9 fv9Var2 = (fv9) J1;
                    fv9Var2.A();
                    fv9Var2.getEditText().setSelection(Math.min(i, fv9Var2.getEditText().length()));
                    break;
                }
                break;
            case 2:
                View J12 = jr9Var.J1(wl0Var);
                if (J12 instanceof fv9) {
                    fv9 fv9Var3 = (fv9) J12;
                    fv9Var3.A();
                    fv9Var3.getEditText().setSelection(Math.max(0, Math.min(i, fv9Var3.getEditText().length())));
                    break;
                }
                break;
            case 3:
                View J13 = jr9Var.J1(wl0Var);
                if (J13 instanceof fv9) {
                    fv9 fv9Var4 = (fv9) J13;
                    fv9Var4.A();
                    fv9Var4.getEditText().setSelection(Math.max(0, Math.min(i, fv9Var4.getEditText().length())));
                    break;
                }
                break;
            case 4:
                View J14 = jr9Var.J1(wl0Var);
                if (J14 instanceof fv9) {
                    fv9 fv9Var5 = (fv9) J14;
                    fv9Var5.A();
                    fv9Var5.getEditText().setSelection(Math.max(0, Math.min(i, fv9Var5.getEditText().length())));
                    break;
                }
                break;
            default:
                View J15 = jr9Var.J1(wl0Var);
                if (J15 instanceof fv9) {
                    fv9 fv9Var6 = (fv9) J15;
                    fv9Var6.A();
                    fv9Var6.getEditText().setSelection(Math.max(0, Math.min(i, fv9Var6.getEditText().length())));
                    break;
                }
                break;
        }
    }
}
