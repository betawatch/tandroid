// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ax3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bx3 b;

    public /* synthetic */ ax3(bx3 bx3Var, byte b) {
        this.a = b;
        this.b = bx3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        byte b2 = 1;
        bx3 bx3Var = this.b;
        switch (b) {
            case 0:
                bx3Var.post(new ax3(bx3Var, b2));
                break;
            case 1:
                bx3Var.h();
                bx3Var.d();
                break;
            case 2:
                bx3Var.y = false;
                bx3Var.d = false;
                bx3Var.h();
                ArrayList arrayList = bx3Var.a;
                if (!arrayList.isEmpty()) {
                    ((cza) arrayList.get(0)).q = new ax3(bx3Var, (byte) 3);
                    float sqrt = (float) Math.sqrt(Math.pow(bx3Var.getHeight(), 2.0d) + Math.pow(bx3Var.getWidth(), 2.0d));
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((cza) obj).j(bx3Var.w, bx3Var.x, sqrt, true);
                    }
                    break;
                }
                break;
            case 3:
                bx3Var.post(new ax3(bx3Var, (byte) 4));
                break;
            default:
                bx3Var.j(false, true);
                break;
        }
    }
}
