// default package

import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class iq9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kr9 b;
    public final /* synthetic */ wl0 c;
    public final /* synthetic */ int d;

    public /* synthetic */ iq9(kr9 kr9Var, wl0 wl0Var, int i, byte b) {
        this.a = b;
        this.b = kr9Var;
        this.c = wl0Var;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View J1;
        byte b = this.a;
        int i = this.d;
        wl0 wl0Var = this.c;
        kr9 kr9Var = this.b;
        switch (b) {
            case 0:
                J1 = wl0Var != null ? kr9Var.J1(wl0Var) : null;
                if (J1 instanceof gv9) {
                    gv9 gv9Var = (gv9) J1;
                    gv9Var.A();
                    gv9Var.getEditText().setSelection(Math.min(i, gv9Var.getEditText().length()));
                    break;
                }
                break;
            case 1:
                J1 = wl0Var != null ? kr9Var.J1(wl0Var) : null;
                if (J1 instanceof gv9) {
                    gv9 gv9Var2 = (gv9) J1;
                    gv9Var2.A();
                    gv9Var2.getEditText().setSelection(Math.min(i, gv9Var2.getEditText().length()));
                    break;
                }
                break;
            case 2:
                View J12 = kr9Var.J1(wl0Var);
                if (J12 instanceof gv9) {
                    gv9 gv9Var3 = (gv9) J12;
                    gv9Var3.A();
                    gv9Var3.getEditText().setSelection(Math.max(0, Math.min(i, gv9Var3.getEditText().length())));
                    break;
                }
                break;
            case 3:
                View J13 = kr9Var.J1(wl0Var);
                if (J13 instanceof gv9) {
                    gv9 gv9Var4 = (gv9) J13;
                    gv9Var4.A();
                    gv9Var4.getEditText().setSelection(Math.max(0, Math.min(i, gv9Var4.getEditText().length())));
                    break;
                }
                break;
            case 4:
                View J14 = kr9Var.J1(wl0Var);
                if (J14 instanceof gv9) {
                    gv9 gv9Var5 = (gv9) J14;
                    gv9Var5.A();
                    gv9Var5.getEditText().setSelection(Math.max(0, Math.min(i, gv9Var5.getEditText().length())));
                    break;
                }
                break;
            default:
                View J15 = kr9Var.J1(wl0Var);
                if (J15 instanceof gv9) {
                    gv9 gv9Var6 = (gv9) J15;
                    gv9Var6.A();
                    gv9Var6.getEditText().setSelection(Math.max(0, Math.min(i, gv9Var6.getEditText().length())));
                    break;
                }
                break;
        }
    }
}
