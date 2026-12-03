// default package

import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class tm9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xn9 b;
    public final /* synthetic */ jl0 c;
    public final /* synthetic */ int d;

    public /* synthetic */ tm9(xn9 xn9Var, jl0 jl0Var, int i, byte b) {
        this.a = b;
        this.b = xn9Var;
        this.c = jl0Var;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View J1;
        byte b = this.a;
        int i = this.d;
        jl0 jl0Var = this.c;
        xn9 xn9Var = this.b;
        switch (b) {
            case 0:
                J1 = jl0Var != null ? xn9Var.J1(jl0Var) : null;
                if (J1 instanceof tr9) {
                    tr9 tr9Var = (tr9) J1;
                    tr9Var.A();
                    tr9Var.getEditText().setSelection(Math.min(i, tr9Var.getEditText().length()));
                    break;
                }
                break;
            case 1:
                J1 = jl0Var != null ? xn9Var.J1(jl0Var) : null;
                if (J1 instanceof tr9) {
                    tr9 tr9Var2 = (tr9) J1;
                    tr9Var2.A();
                    tr9Var2.getEditText().setSelection(Math.min(i, tr9Var2.getEditText().length()));
                    break;
                }
                break;
            case 2:
                View J12 = xn9Var.J1(jl0Var);
                if (J12 instanceof tr9) {
                    tr9 tr9Var3 = (tr9) J12;
                    tr9Var3.A();
                    tr9Var3.getEditText().setSelection(Math.max(0, Math.min(i, tr9Var3.getEditText().length())));
                    break;
                }
                break;
            case 3:
                View J13 = xn9Var.J1(jl0Var);
                if (J13 instanceof tr9) {
                    tr9 tr9Var4 = (tr9) J13;
                    tr9Var4.A();
                    tr9Var4.getEditText().setSelection(Math.max(0, Math.min(i, tr9Var4.getEditText().length())));
                    break;
                }
                break;
            case 4:
                View J14 = xn9Var.J1(jl0Var);
                if (J14 instanceof tr9) {
                    tr9 tr9Var5 = (tr9) J14;
                    tr9Var5.A();
                    tr9Var5.getEditText().setSelection(Math.max(0, Math.min(i, tr9Var5.getEditText().length())));
                    break;
                }
                break;
            default:
                View J15 = xn9Var.J1(jl0Var);
                if (J15 instanceof tr9) {
                    tr9 tr9Var6 = (tr9) J15;
                    tr9Var6.A();
                    tr9Var6.getEditText().setSelection(Math.max(0, Math.min(i, tr9Var6.getEditText().length())));
                    break;
                }
                break;
        }
    }
}
