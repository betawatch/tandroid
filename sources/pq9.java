// default package

import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class pq9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kr9 b;
    public final /* synthetic */ wl0 c;

    public /* synthetic */ pq9(kr9 kr9Var, wl0 wl0Var, byte b) {
        this.a = b;
        this.b = kr9Var;
        this.c = wl0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wl0 wl0Var = this.c;
        kr9 kr9Var = this.b;
        switch (b) {
            case 0:
                View J1 = kr9Var.J1(wl0Var);
                if (J1 instanceof gv9) {
                    gv9 gv9Var = (gv9) J1;
                    gv9Var.A();
                    gv9Var.getEditText().setSelection(0);
                    break;
                }
                break;
            case 1:
                kr9Var.g3(wl0Var);
                break;
            case 2:
                kr9Var.g3(wl0Var);
                break;
            case 3:
                kr9Var.h3(wl0Var);
                break;
            case 4:
                kr9Var.g3(wl0Var);
                break;
            default:
                kr9Var.g3(wl0Var);
                break;
        }
    }
}
