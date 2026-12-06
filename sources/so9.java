// default package

import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class so9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ op9 b;
    public final /* synthetic */ ql0 c;

    public /* synthetic */ so9(op9 op9Var, ql0 ql0Var, byte b) {
        this.a = b;
        this.b = op9Var;
        this.c = ql0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ql0 ql0Var = this.c;
        op9 op9Var = this.b;
        switch (b) {
            case 0:
                View J1 = op9Var.J1(ql0Var);
                if (J1 instanceof kt9) {
                    kt9 kt9Var = (kt9) J1;
                    kt9Var.A();
                    kt9Var.getEditText().setSelection(0);
                    break;
                }
                break;
            case 1:
                op9Var.g3(ql0Var);
                break;
            case 2:
                op9Var.g3(ql0Var);
                break;
            case 3:
                op9Var.h3(ql0Var);
                break;
            case 4:
                op9Var.g3(ql0Var);
                break;
            default:
                op9Var.g3(ql0Var);
                break;
        }
    }
}
