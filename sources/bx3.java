// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bx3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cx3 b;

    public /* synthetic */ bx3(cx3 cx3Var, byte b) {
        this.a = b;
        this.b = cx3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        byte b2 = 1;
        cx3 cx3Var = this.b;
        switch (b) {
            case 0:
                cx3Var.post(new bx3(cx3Var, b2));
                break;
            case 1:
                cx3Var.h();
                cx3Var.d();
                break;
            case 2:
                cx3Var.y = false;
                cx3Var.d = false;
                cx3Var.h();
                ArrayList arrayList = cx3Var.a;
                if (!arrayList.isEmpty()) {
                    ((dza) arrayList.get(0)).q = new bx3(cx3Var, (byte) 3);
                    float sqrt = (float) Math.sqrt(Math.pow(cx3Var.getHeight(), 2.0d) + Math.pow(cx3Var.getWidth(), 2.0d));
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((dza) obj).j(cx3Var.w, cx3Var.x, sqrt, true);
                    }
                    break;
                }
                break;
            case 3:
                cx3Var.post(new bx3(cx3Var, (byte) 4));
                break;
            default:
                cx3Var.j(false, true);
                break;
        }
    }
}
