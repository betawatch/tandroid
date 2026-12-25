// default package

import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class ey9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ az9 b;
    public final /* synthetic */ mn0 c;

    public /* synthetic */ ey9(az9 az9Var, mn0 mn0Var, byte b) {
        this.a = b;
        this.b = az9Var;
        this.c = mn0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mn0 mn0Var = this.c;
        az9 az9Var = this.b;
        switch (b) {
            case 0:
                View L1 = az9Var.L1(mn0Var);
                if (L1 instanceof v2a) {
                    v2a v2aVar = (v2a) L1;
                    v2aVar.A();
                    v2aVar.getEditText().setSelection(0);
                    break;
                }
                break;
            case 1:
                az9Var.i3(mn0Var);
                break;
            case 2:
                az9Var.i3(mn0Var);
                break;
            case 3:
                az9Var.j3(mn0Var);
                break;
            case 4:
                az9Var.i3(mn0Var);
                break;
            default:
                az9Var.i3(mn0Var);
                break;
        }
    }
}
