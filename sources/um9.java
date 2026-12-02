// default package

import android.view.View;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class um9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yn9 b;
    public final /* synthetic */ jl0 c;
    public final /* synthetic */ int d;

    public /* synthetic */ um9(yn9 yn9Var, jl0 jl0Var, int i, byte b) {
        this.a = b;
        this.b = yn9Var;
        this.c = jl0Var;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View J1;
        byte b = this.a;
        int i = this.d;
        jl0 jl0Var = this.c;
        yn9 yn9Var = this.b;
        switch (b) {
            case 0:
                J1 = jl0Var != null ? yn9Var.J1(jl0Var) : null;
                if (J1 instanceof ur9) {
                    ur9 ur9Var = (ur9) J1;
                    ur9Var.A();
                    ur9Var.getEditText().setSelection(Math.min(i, ur9Var.getEditText().length()));
                    break;
                }
                break;
            case 1:
                J1 = jl0Var != null ? yn9Var.J1(jl0Var) : null;
                if (J1 instanceof ur9) {
                    ur9 ur9Var2 = (ur9) J1;
                    ur9Var2.A();
                    ur9Var2.getEditText().setSelection(Math.min(i, ur9Var2.getEditText().length()));
                    break;
                }
                break;
            case 2:
                View J12 = yn9Var.J1(jl0Var);
                if (J12 instanceof ur9) {
                    ur9 ur9Var3 = (ur9) J12;
                    ur9Var3.A();
                    ur9Var3.getEditText().setSelection(Math.max(0, Math.min(i, ur9Var3.getEditText().length())));
                    break;
                }
                break;
            case 3:
                View J13 = yn9Var.J1(jl0Var);
                if (J13 instanceof ur9) {
                    ur9 ur9Var4 = (ur9) J13;
                    ur9Var4.A();
                    ur9Var4.getEditText().setSelection(Math.max(0, Math.min(i, ur9Var4.getEditText().length())));
                    break;
                }
                break;
            case 4:
                View J14 = yn9Var.J1(jl0Var);
                if (J14 instanceof ur9) {
                    ur9 ur9Var5 = (ur9) J14;
                    ur9Var5.A();
                    ur9Var5.getEditText().setSelection(Math.max(0, Math.min(i, ur9Var5.getEditText().length())));
                    break;
                }
                break;
            default:
                View J15 = yn9Var.J1(jl0Var);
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
