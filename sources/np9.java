// default package

import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class np9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jq9 b;
    public final /* synthetic */ vl0 c;

    public /* synthetic */ np9(jq9 jq9Var, vl0 vl0Var, byte b) {
        this.a = b;
        this.b = jq9Var;
        this.c = vl0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vl0 vl0Var = this.c;
        jq9 jq9Var = this.b;
        switch (b) {
            case 0:
                View J1 = jq9Var.J1(vl0Var);
                if (J1 instanceof fu9) {
                    fu9 fu9Var = (fu9) J1;
                    fu9Var.A();
                    fu9Var.getEditText().setSelection(0);
                    break;
                }
                break;
            case 1:
                jq9Var.g3(vl0Var);
                break;
            case 2:
                jq9Var.g3(vl0Var);
                break;
            case 3:
                jq9Var.h3(vl0Var);
                break;
            case 4:
                jq9Var.g3(vl0Var);
                break;
            default:
                jq9Var.g3(vl0Var);
                break;
        }
    }
}
