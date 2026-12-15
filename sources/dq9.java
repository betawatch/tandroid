// default package

import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class dq9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gr9 b;
    public final /* synthetic */ wl0 c;
    public final /* synthetic */ int d;

    public /* synthetic */ dq9(gr9 gr9Var, wl0 wl0Var, int i, byte b) {
        this.a = b;
        this.b = gr9Var;
        this.c = wl0Var;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View J1;
        byte b = this.a;
        int i = this.d;
        wl0 wl0Var = this.c;
        gr9 gr9Var = this.b;
        switch (b) {
            case 0:
                J1 = wl0Var != null ? gr9Var.J1(wl0Var) : null;
                if (J1 instanceof cv9) {
                    cv9 cv9Var = (cv9) J1;
                    cv9Var.A();
                    cv9Var.getEditText().setSelection(Math.min(i, cv9Var.getEditText().length()));
                    break;
                }
                break;
            case 1:
                J1 = wl0Var != null ? gr9Var.J1(wl0Var) : null;
                if (J1 instanceof cv9) {
                    cv9 cv9Var2 = (cv9) J1;
                    cv9Var2.A();
                    cv9Var2.getEditText().setSelection(Math.min(i, cv9Var2.getEditText().length()));
                    break;
                }
                break;
            case 2:
                View J12 = gr9Var.J1(wl0Var);
                if (J12 instanceof cv9) {
                    cv9 cv9Var3 = (cv9) J12;
                    cv9Var3.A();
                    cv9Var3.getEditText().setSelection(Math.max(0, Math.min(i, cv9Var3.getEditText().length())));
                    break;
                }
                break;
            case 3:
                View J13 = gr9Var.J1(wl0Var);
                if (J13 instanceof cv9) {
                    cv9 cv9Var4 = (cv9) J13;
                    cv9Var4.A();
                    cv9Var4.getEditText().setSelection(Math.max(0, Math.min(i, cv9Var4.getEditText().length())));
                    break;
                }
                break;
            case 4:
                View J14 = gr9Var.J1(wl0Var);
                if (J14 instanceof cv9) {
                    cv9 cv9Var5 = (cv9) J14;
                    cv9Var5.A();
                    cv9Var5.getEditText().setSelection(Math.max(0, Math.min(i, cv9Var5.getEditText().length())));
                    break;
                }
                break;
            default:
                View J15 = gr9Var.J1(wl0Var);
                if (J15 instanceof cv9) {
                    cv9 cv9Var6 = (cv9) J15;
                    cv9Var6.A();
                    cv9Var6.getEditText().setSelection(Math.max(0, Math.min(i, cv9Var6.getEditText().length())));
                    break;
                }
                break;
        }
    }
}
