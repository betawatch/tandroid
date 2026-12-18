// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oz3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pz3 b;

    public /* synthetic */ oz3(pz3 pz3Var, byte b) {
        this.a = b;
        this.b = pz3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        byte b2 = 1;
        pz3 pz3Var = this.b;
        switch (b) {
            case 0:
                pz3Var.post(new oz3(pz3Var, b2));
                break;
            case 1:
                pz3Var.h();
                pz3Var.d();
                break;
            case 2:
                pz3Var.y = false;
                pz3Var.d = false;
                pz3Var.h();
                ArrayList arrayList = pz3Var.a;
                if (!arrayList.isEmpty()) {
                    ((b7b) arrayList.get(0)).q = new oz3(pz3Var, (byte) 3);
                    float sqrt = (float) Math.sqrt(Math.pow(pz3Var.getHeight(), 2.0d) + Math.pow(pz3Var.getWidth(), 2.0d));
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((b7b) obj).j(pz3Var.w, pz3Var.x, sqrt, true);
                    }
                    break;
                }
                break;
            case 3:
                pz3Var.post(new oz3(pz3Var, (byte) 4));
                break;
            default:
                pz3Var.j(false, true);
                break;
        }
    }
}
