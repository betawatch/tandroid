// default package

import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class gx9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ky9 b;
    public final /* synthetic */ mm0 c;
    public final /* synthetic */ int d;

    public /* synthetic */ gx9(ky9 ky9Var, mm0 mm0Var, int i, byte b) {
        this.a = b;
        this.b = ky9Var;
        this.c = mm0Var;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View J1;
        byte b = this.a;
        int i = this.d;
        mm0 mm0Var = this.c;
        ky9 ky9Var = this.b;
        switch (b) {
            case 0:
                J1 = mm0Var != null ? ky9Var.J1(mm0Var) : null;
                if (J1 instanceof g2a) {
                    g2a g2aVar = (g2a) J1;
                    g2aVar.A();
                    g2aVar.getEditText().setSelection(Math.min(i, g2aVar.getEditText().length()));
                    break;
                }
                break;
            case 1:
                J1 = mm0Var != null ? ky9Var.J1(mm0Var) : null;
                if (J1 instanceof g2a) {
                    g2a g2aVar2 = (g2a) J1;
                    g2aVar2.A();
                    g2aVar2.getEditText().setSelection(Math.min(i, g2aVar2.getEditText().length()));
                    break;
                }
                break;
            case 2:
                View J12 = ky9Var.J1(mm0Var);
                if (J12 instanceof g2a) {
                    g2a g2aVar3 = (g2a) J12;
                    g2aVar3.A();
                    g2aVar3.getEditText().setSelection(Math.max(0, Math.min(i, g2aVar3.getEditText().length())));
                    break;
                }
                break;
            case 3:
                View J13 = ky9Var.J1(mm0Var);
                if (J13 instanceof g2a) {
                    g2a g2aVar4 = (g2a) J13;
                    g2aVar4.A();
                    g2aVar4.getEditText().setSelection(Math.max(0, Math.min(i, g2aVar4.getEditText().length())));
                    break;
                }
                break;
            case 4:
                View J14 = ky9Var.J1(mm0Var);
                if (J14 instanceof g2a) {
                    g2a g2aVar5 = (g2a) J14;
                    g2aVar5.A();
                    g2aVar5.getEditText().setSelection(Math.max(0, Math.min(i, g2aVar5.getEditText().length())));
                    break;
                }
                break;
            default:
                View J15 = ky9Var.J1(mm0Var);
                if (J15 instanceof g2a) {
                    g2a g2aVar6 = (g2a) J15;
                    g2aVar6.A();
                    g2aVar6.getEditText().setSelection(Math.max(0, Math.min(i, g2aVar6.getEditText().length())));
                    break;
                }
                break;
        }
    }
}
