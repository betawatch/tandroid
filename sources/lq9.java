// default package

import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class lq9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gr9 b;
    public final /* synthetic */ wl0 c;

    public /* synthetic */ lq9(gr9 gr9Var, wl0 wl0Var, byte b) {
        this.a = b;
        this.b = gr9Var;
        this.c = wl0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wl0 wl0Var = this.c;
        gr9 gr9Var = this.b;
        switch (b) {
            case 0:
                View J1 = gr9Var.J1(wl0Var);
                if (J1 instanceof cv9) {
                    cv9 cv9Var = (cv9) J1;
                    cv9Var.A();
                    cv9Var.getEditText().setSelection(0);
                    break;
                }
                break;
            case 1:
                gr9Var.g3(wl0Var);
                break;
            case 2:
                gr9Var.g3(wl0Var);
                break;
            case 3:
                gr9Var.h3(wl0Var);
                break;
            case 4:
                gr9Var.g3(wl0Var);
                break;
            default:
                gr9Var.g3(wl0Var);
                break;
        }
    }
}
