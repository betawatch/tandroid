// default package

import android.view.View;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final /* synthetic */ class um9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xn9 b;
    public final /* synthetic */ kl0 c;
    public final /* synthetic */ int d;

    public /* synthetic */ um9(xn9 xn9Var, kl0 kl0Var, int i, byte b) {
        this.a = b;
        this.b = xn9Var;
        this.c = kl0Var;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View J1;
        byte b = this.a;
        int i = this.d;
        kl0 kl0Var = this.c;
        xn9 xn9Var = this.b;
        switch (b) {
            case 0:
                J1 = kl0Var != null ? xn9Var.J1(kl0Var) : null;
                if (J1 instanceof ur9) {
                    ur9 ur9Var = (ur9) J1;
                    ur9Var.A();
                    ur9Var.getEditText().setSelection(Math.min(i, ur9Var.getEditText().length()));
                    break;
                }
                break;
            case 1:
                J1 = kl0Var != null ? xn9Var.J1(kl0Var) : null;
                if (J1 instanceof ur9) {
                    ur9 ur9Var2 = (ur9) J1;
                    ur9Var2.A();
                    ur9Var2.getEditText().setSelection(Math.min(i, ur9Var2.getEditText().length()));
                    break;
                }
                break;
            case 2:
                View J12 = xn9Var.J1(kl0Var);
                if (J12 instanceof ur9) {
                    ur9 ur9Var3 = (ur9) J12;
                    ur9Var3.A();
                    ur9Var3.getEditText().setSelection(Math.max(0, Math.min(i, ur9Var3.getEditText().length())));
                    break;
                }
                break;
            case 3:
                View J13 = xn9Var.J1(kl0Var);
                if (J13 instanceof ur9) {
                    ur9 ur9Var4 = (ur9) J13;
                    ur9Var4.A();
                    ur9Var4.getEditText().setSelection(Math.max(0, Math.min(i, ur9Var4.getEditText().length())));
                    break;
                }
                break;
            case 4:
                View J14 = xn9Var.J1(kl0Var);
                if (J14 instanceof ur9) {
                    ur9 ur9Var5 = (ur9) J14;
                    ur9Var5.A();
                    ur9Var5.getEditText().setSelection(Math.max(0, Math.min(i, ur9Var5.getEditText().length())));
                    break;
                }
                break;
            default:
                View J15 = xn9Var.J1(kl0Var);
                if (J15 instanceof ur9) {
                    ur9 ur9Var6 = (ur9) J15;
                    ur9Var6.A();
                    ur9Var6.getEditText().setSelection(Math.max(0, Math.min(i, ur9Var6.getEditText().length())));
                    break;
                }
                break;
        }
    }
}
