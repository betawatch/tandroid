// default package

import android.view.View;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ms9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ht9 b;
    public final /* synthetic */ vl0 c;

    public /* synthetic */ ms9(ht9 ht9Var, vl0 vl0Var, byte b) {
        this.a = b;
        this.b = ht9Var;
        this.c = vl0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vl0 vl0Var = this.c;
        ht9 ht9Var = this.b;
        switch (b) {
            case 0:
                View K1 = ht9Var.K1(vl0Var);
                if (K1 instanceof dx9) {
                    dx9 dx9Var = (dx9) K1;
                    dx9Var.A();
                    dx9Var.getEditText().setSelection(0);
                    break;
                }
                break;
            case 1:
                ht9Var.h3(vl0Var);
                break;
            case 2:
                ht9Var.h3(vl0Var);
                break;
            case 3:
                ht9Var.i3(vl0Var);
                break;
            case 4:
                ht9Var.h3(vl0Var);
                break;
            default:
                ht9Var.h3(vl0Var);
                break;
        }
    }
}
