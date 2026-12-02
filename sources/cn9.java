// default package

import android.view.View;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class cn9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yn9 b;
    public final /* synthetic */ jl0 c;

    public /* synthetic */ cn9(yn9 yn9Var, jl0 jl0Var, byte b) {
        this.a = b;
        this.b = yn9Var;
        this.c = jl0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jl0 jl0Var = this.c;
        yn9 yn9Var = this.b;
        switch (b) {
            case 0:
                View J1 = yn9Var.J1(jl0Var);
                if (J1 instanceof ur9) {
                    ur9 ur9Var = (ur9) J1;
                    ur9Var.A();
                    ur9Var.getEditText().setSelection(0);
                    break;
                }
                break;
            case 1:
                yn9Var.g3(jl0Var);
                break;
            case 2:
                yn9Var.g3(jl0Var);
                break;
            case 3:
                yn9Var.h3(jl0Var);
                break;
            case 4:
                yn9Var.g3(jl0Var);
                break;
            default:
                yn9Var.g3(jl0Var);
                break;
        }
    }
}
