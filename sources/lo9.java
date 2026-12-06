// default package

import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class lo9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ op9 b;
    public final /* synthetic */ ql0 c;
    public final /* synthetic */ int d;

    public /* synthetic */ lo9(op9 op9Var, ql0 ql0Var, int i, byte b) {
        this.a = b;
        this.b = op9Var;
        this.c = ql0Var;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View J1;
        byte b = this.a;
        int i = this.d;
        ql0 ql0Var = this.c;
        op9 op9Var = this.b;
        switch (b) {
            case 0:
                J1 = ql0Var != null ? op9Var.J1(ql0Var) : null;
                if (J1 instanceof kt9) {
                    kt9 kt9Var = (kt9) J1;
                    kt9Var.A();
                    kt9Var.getEditText().setSelection(Math.min(i, kt9Var.getEditText().length()));
                    break;
                }
                break;
            case 1:
                J1 = ql0Var != null ? op9Var.J1(ql0Var) : null;
                if (J1 instanceof kt9) {
                    kt9 kt9Var2 = (kt9) J1;
                    kt9Var2.A();
                    kt9Var2.getEditText().setSelection(Math.min(i, kt9Var2.getEditText().length()));
                    break;
                }
                break;
            case 2:
                View J12 = op9Var.J1(ql0Var);
                if (J12 instanceof kt9) {
                    kt9 kt9Var3 = (kt9) J12;
                    kt9Var3.A();
                    kt9Var3.getEditText().setSelection(Math.max(0, Math.min(i, kt9Var3.getEditText().length())));
                    break;
                }
                break;
            case 3:
                View J13 = op9Var.J1(ql0Var);
                if (J13 instanceof kt9) {
                    kt9 kt9Var4 = (kt9) J13;
                    kt9Var4.A();
                    kt9Var4.getEditText().setSelection(Math.max(0, Math.min(i, kt9Var4.getEditText().length())));
                    break;
                }
                break;
            case 4:
                View J14 = op9Var.J1(ql0Var);
                if (J14 instanceof kt9) {
                    kt9 kt9Var5 = (kt9) J14;
                    kt9Var5.A();
                    kt9Var5.getEditText().setSelection(Math.max(0, Math.min(i, kt9Var5.getEditText().length())));
                    break;
                }
                break;
            default:
                View J15 = op9Var.J1(ql0Var);
                if (J15 instanceof kt9) {
                    kt9 kt9Var6 = (kt9) J15;
                    kt9Var6.A();
                    kt9Var6.getEditText().setSelection(Math.max(0, Math.min(i, kt9Var6.getEditText().length())));
                    break;
                }
                break;
        }
    }
}
