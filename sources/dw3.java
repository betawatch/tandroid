// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dw3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ew3 b;

    public /* synthetic */ dw3(ew3 ew3Var, byte b) {
        this.a = b;
        this.b = ew3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        byte b2 = 1;
        ew3 ew3Var = this.b;
        switch (b) {
            case 0:
                ew3Var.post(new dw3(ew3Var, b2));
                break;
            case 1:
                ew3Var.h();
                ew3Var.d();
                break;
            case 2:
                ew3Var.y = false;
                ew3Var.d = false;
                ew3Var.h();
                ArrayList arrayList = ew3Var.a;
                if (!arrayList.isEmpty()) {
                    ((fva) arrayList.get(0)).q = new dw3(ew3Var, (byte) 3);
                    float sqrt = (float) Math.sqrt(Math.pow(ew3Var.getHeight(), 2.0d) + Math.pow(ew3Var.getWidth(), 2.0d));
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((fva) obj).k(ew3Var.w, ew3Var.x, sqrt, true);
                    }
                    break;
                }
                break;
            case 3:
                ew3Var.post(new dw3(ew3Var, (byte) 4));
                break;
            default:
                ew3Var.j(false, true);
                break;
        }
    }
}
