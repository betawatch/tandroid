// default package

import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class oq9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jr9 b;
    public final /* synthetic */ wl0 c;

    public /* synthetic */ oq9(jr9 jr9Var, wl0 wl0Var, byte b) {
        this.a = b;
        this.b = jr9Var;
        this.c = wl0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wl0 wl0Var = this.c;
        jr9 jr9Var = this.b;
        switch (b) {
            case 0:
                View J1 = jr9Var.J1(wl0Var);
                if (J1 instanceof fv9) {
                    fv9 fv9Var = (fv9) J1;
                    fv9Var.A();
                    fv9Var.getEditText().setSelection(0);
                    break;
                }
                break;
            case 1:
                jr9Var.g3(wl0Var);
                break;
            case 2:
                jr9Var.g3(wl0Var);
                break;
            case 3:
                jr9Var.h3(wl0Var);
                break;
            case 4:
                jr9Var.g3(wl0Var);
                break;
            default:
                jr9Var.g3(wl0Var);
                break;
        }
    }
}
