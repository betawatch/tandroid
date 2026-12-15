// default package

import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class kq9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mr9 b;
    public final /* synthetic */ wl0 c;
    public final /* synthetic */ int d;

    public /* synthetic */ kq9(mr9 mr9Var, wl0 wl0Var, int i, byte b) {
        this.a = b;
        this.b = mr9Var;
        this.c = wl0Var;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View J1;
        byte b = this.a;
        int i = this.d;
        wl0 wl0Var = this.c;
        mr9 mr9Var = this.b;
        switch (b) {
            case 0:
                J1 = wl0Var != null ? mr9Var.J1(wl0Var) : null;
                if (J1 instanceof jv9) {
                    jv9 jv9Var = (jv9) J1;
                    jv9Var.A();
                    jv9Var.getEditText().setSelection(Math.min(i, jv9Var.getEditText().length()));
                    break;
                }
                break;
            case 1:
                J1 = wl0Var != null ? mr9Var.J1(wl0Var) : null;
                if (J1 instanceof jv9) {
                    jv9 jv9Var2 = (jv9) J1;
                    jv9Var2.A();
                    jv9Var2.getEditText().setSelection(Math.min(i, jv9Var2.getEditText().length()));
                    break;
                }
                break;
            case 2:
                View J12 = mr9Var.J1(wl0Var);
                if (J12 instanceof jv9) {
                    jv9 jv9Var3 = (jv9) J12;
                    jv9Var3.A();
                    jv9Var3.getEditText().setSelection(Math.max(0, Math.min(i, jv9Var3.getEditText().length())));
                    break;
                }
                break;
            case 3:
                View J13 = mr9Var.J1(wl0Var);
                if (J13 instanceof jv9) {
                    jv9 jv9Var4 = (jv9) J13;
                    jv9Var4.A();
                    jv9Var4.getEditText().setSelection(Math.max(0, Math.min(i, jv9Var4.getEditText().length())));
                    break;
                }
                break;
            case 4:
                View J14 = mr9Var.J1(wl0Var);
                if (J14 instanceof jv9) {
                    jv9 jv9Var5 = (jv9) J14;
                    jv9Var5.A();
                    jv9Var5.getEditText().setSelection(Math.max(0, Math.min(i, jv9Var5.getEditText().length())));
                    break;
                }
                break;
            default:
                View J15 = mr9Var.J1(wl0Var);
                if (J15 instanceof jv9) {
                    jv9 jv9Var6 = (jv9) J15;
                    jv9Var6.A();
                    jv9Var6.getEditText().setSelection(Math.max(0, Math.min(i, jv9Var6.getEditText().length())));
                    break;
                }
                break;
        }
    }
}
