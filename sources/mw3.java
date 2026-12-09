// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mw3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ow3 b;

    public /* synthetic */ mw3(ow3 ow3Var, byte b) {
        this.a = b;
        this.b = ow3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        byte b2 = 1;
        ow3 ow3Var = this.b;
        switch (b) {
            case 0:
                ow3Var.post(new mw3(ow3Var, b2));
                break;
            case 1:
                ow3Var.h();
                ow3Var.d();
                break;
            case 2:
                ow3Var.y = false;
                ow3Var.d = false;
                ow3Var.h();
                ArrayList arrayList = ow3Var.a;
                if (!arrayList.isEmpty()) {
                    ((wxa) arrayList.get(0)).q = new mw3(ow3Var, (byte) 3);
                    float sqrt = (float) Math.sqrt(Math.pow(ow3Var.getHeight(), 2.0d) + Math.pow(ow3Var.getWidth(), 2.0d));
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((wxa) obj).j(ow3Var.w, ow3Var.x, sqrt, true);
                    }
                    break;
                }
                break;
            case 3:
                ow3Var.post(new mw3(ow3Var, (byte) 4));
                break;
            default:
                ow3Var.j(false, true);
                break;
        }
    }
}
