// default package

import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class fp9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jq9 b;
    public final /* synthetic */ vl0 c;
    public final /* synthetic */ int d;

    public /* synthetic */ fp9(jq9 jq9Var, vl0 vl0Var, int i, byte b) {
        this.a = b;
        this.b = jq9Var;
        this.c = vl0Var;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View J1;
        byte b = this.a;
        int i = this.d;
        vl0 vl0Var = this.c;
        jq9 jq9Var = this.b;
        switch (b) {
            case 0:
                J1 = vl0Var != null ? jq9Var.J1(vl0Var) : null;
                if (J1 instanceof fu9) {
                    fu9 fu9Var = (fu9) J1;
                    fu9Var.A();
                    fu9Var.getEditText().setSelection(Math.min(i, fu9Var.getEditText().length()));
                    break;
                }
                break;
            case 1:
                J1 = vl0Var != null ? jq9Var.J1(vl0Var) : null;
                if (J1 instanceof fu9) {
                    fu9 fu9Var2 = (fu9) J1;
                    fu9Var2.A();
                    fu9Var2.getEditText().setSelection(Math.min(i, fu9Var2.getEditText().length()));
                    break;
                }
                break;
            case 2:
                View J12 = jq9Var.J1(vl0Var);
                if (J12 instanceof fu9) {
                    fu9 fu9Var3 = (fu9) J12;
                    fu9Var3.A();
                    fu9Var3.getEditText().setSelection(Math.max(0, Math.min(i, fu9Var3.getEditText().length())));
                    break;
                }
                break;
            case 3:
                View J13 = jq9Var.J1(vl0Var);
                if (J13 instanceof fu9) {
                    fu9 fu9Var4 = (fu9) J13;
                    fu9Var4.A();
                    fu9Var4.getEditText().setSelection(Math.max(0, Math.min(i, fu9Var4.getEditText().length())));
                    break;
                }
                break;
            case 4:
                View J14 = jq9Var.J1(vl0Var);
                if (J14 instanceof fu9) {
                    fu9 fu9Var5 = (fu9) J14;
                    fu9Var5.A();
                    fu9Var5.getEditText().setSelection(Math.max(0, Math.min(i, fu9Var5.getEditText().length())));
                    break;
                }
                break;
            default:
                View J15 = jq9Var.J1(vl0Var);
                if (J15 instanceof fu9) {
                    fu9 fu9Var6 = (fu9) J15;
                    fu9Var6.A();
                    fu9Var6.getEditText().setSelection(Math.max(0, Math.min(i, fu9Var6.getEditText().length())));
                    break;
                }
                break;
        }
    }
}
