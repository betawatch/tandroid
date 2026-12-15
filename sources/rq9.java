// default package

import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class rq9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mr9 b;
    public final /* synthetic */ wl0 c;

    public /* synthetic */ rq9(mr9 mr9Var, wl0 wl0Var, byte b) {
        this.a = b;
        this.b = mr9Var;
        this.c = wl0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wl0 wl0Var = this.c;
        mr9 mr9Var = this.b;
        switch (b) {
            case 0:
                View J1 = mr9Var.J1(wl0Var);
                if (J1 instanceof jv9) {
                    jv9 jv9Var = (jv9) J1;
                    jv9Var.A();
                    jv9Var.getEditText().setSelection(0);
                    break;
                }
                break;
            case 1:
                mr9Var.g3(wl0Var);
                break;
            case 2:
                mr9Var.g3(wl0Var);
                break;
            case 3:
                mr9Var.h3(wl0Var);
                break;
            case 4:
                mr9Var.g3(wl0Var);
                break;
            default:
                mr9Var.g3(wl0Var);
                break;
        }
    }
}
