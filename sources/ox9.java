// default package

import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ox9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ky9 b;
    public final /* synthetic */ mm0 c;

    public /* synthetic */ ox9(ky9 ky9Var, mm0 mm0Var, byte b) {
        this.a = b;
        this.b = ky9Var;
        this.c = mm0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mm0 mm0Var = this.c;
        ky9 ky9Var = this.b;
        switch (b) {
            case 0:
                View J1 = ky9Var.J1(mm0Var);
                if (J1 instanceof g2a) {
                    g2a g2aVar = (g2a) J1;
                    g2aVar.A();
                    g2aVar.getEditText().setSelection(0);
                    break;
                }
                break;
            case 1:
                ky9Var.g3(mm0Var);
                break;
            case 2:
                ky9Var.g3(mm0Var);
                break;
            case 3:
                ky9Var.h3(mm0Var);
                break;
            case 4:
                ky9Var.g3(mm0Var);
                break;
            default:
                ky9Var.g3(mm0Var);
                break;
        }
    }
}
