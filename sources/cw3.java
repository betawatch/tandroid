// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cw3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dw3 b;

    public /* synthetic */ cw3(dw3 dw3Var, byte b) {
        this.a = b;
        this.b = dw3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        byte b2 = 1;
        dw3 dw3Var = this.b;
        switch (b) {
            case 0:
                dw3Var.post(new cw3(dw3Var, b2));
                break;
            case 1:
                dw3Var.h();
                dw3Var.d();
                break;
            case 2:
                dw3Var.y = false;
                dw3Var.d = false;
                dw3Var.h();
                ArrayList arrayList = dw3Var.a;
                if (!arrayList.isEmpty()) {
                    ((eva) arrayList.get(0)).q = new cw3(dw3Var, (byte) 3);
                    float sqrt = (float) Math.sqrt(Math.pow(dw3Var.getHeight(), 2.0d) + Math.pow(dw3Var.getWidth(), 2.0d));
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((eva) obj).k(dw3Var.w, dw3Var.x, sqrt, true);
                    }
                    break;
                }
                break;
            case 3:
                dw3Var.post(new cw3(dw3Var, (byte) 4));
                break;
            default:
                dw3Var.j(false, true);
                break;
        }
    }
}
