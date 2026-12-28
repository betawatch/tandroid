// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qx3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rx3 b;

    public /* synthetic */ qx3(rx3 rx3Var, byte b) {
        this.a = b;
        this.b = rx3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        byte b2 = 1;
        rx3 rx3Var = this.b;
        switch (b) {
            case 0:
                rx3Var.post(new qx3(rx3Var, b2));
                break;
            case 1:
                rx3Var.h();
                rx3Var.d();
                break;
            case 2:
                rx3Var.y = false;
                rx3Var.d = false;
                rx3Var.h();
                ArrayList arrayList = rx3Var.a;
                if (!arrayList.isEmpty()) {
                    ((pxa) arrayList.get(0)).q = new qx3(rx3Var, (byte) 3);
                    float sqrt = (float) Math.sqrt(Math.pow(rx3Var.getHeight(), 2.0d) + Math.pow(rx3Var.getWidth(), 2.0d));
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((pxa) obj).j(rx3Var.w, rx3Var.x, sqrt, true);
                    }
                    break;
                }
                break;
            case 3:
                rx3Var.post(new qx3(rx3Var, (byte) 4));
                break;
            default:
                rx3Var.j(false, true);
                break;
        }
    }
}
