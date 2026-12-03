// default package

import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class bn9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xn9 b;
    public final /* synthetic */ jl0 c;

    public /* synthetic */ bn9(xn9 xn9Var, jl0 jl0Var, byte b) {
        this.a = b;
        this.b = xn9Var;
        this.c = jl0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jl0 jl0Var = this.c;
        xn9 xn9Var = this.b;
        switch (b) {
            case 0:
                View J1 = xn9Var.J1(jl0Var);
                if (J1 instanceof tr9) {
                    tr9 tr9Var = (tr9) J1;
                    tr9Var.A();
                    tr9Var.getEditText().setSelection(0);
                    break;
                }
                break;
            case 1:
                xn9Var.g3(jl0Var);
                break;
            case 2:
                xn9Var.g3(jl0Var);
                break;
            case 3:
                xn9Var.h3(jl0Var);
                break;
            case 4:
                xn9Var.g3(jl0Var);
                break;
            default:
                xn9Var.g3(jl0Var);
                break;
        }
    }
}
