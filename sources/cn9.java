// default package

import android.view.View;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final /* synthetic */ class cn9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xn9 b;
    public final /* synthetic */ kl0 c;

    public /* synthetic */ cn9(xn9 xn9Var, kl0 kl0Var, byte b) {
        this.a = b;
        this.b = xn9Var;
        this.c = kl0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kl0 kl0Var = this.c;
        xn9 xn9Var = this.b;
        switch (b) {
            case 0:
                View J1 = xn9Var.J1(kl0Var);
                if (J1 instanceof ur9) {
                    ur9 ur9Var = (ur9) J1;
                    ur9Var.A();
                    ur9Var.getEditText().setSelection(0);
                    break;
                }
                break;
            case 1:
                xn9Var.g3(kl0Var);
                break;
            case 2:
                xn9Var.g3(kl0Var);
                break;
            case 3:
                xn9Var.h3(kl0Var);
                break;
            case 4:
                xn9Var.g3(kl0Var);
                break;
            default:
                xn9Var.g3(kl0Var);
                break;
        }
    }
}
