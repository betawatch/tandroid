// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cx3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ex3 b;

    public /* synthetic */ cx3(ex3 ex3Var, byte b) {
        this.a = b;
        this.b = ex3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        byte b2 = 1;
        ex3 ex3Var = this.b;
        switch (b) {
            case 0:
                ex3Var.post(new cx3(ex3Var, b2));
                break;
            case 1:
                ex3Var.h();
                ex3Var.d();
                break;
            case 2:
                ex3Var.y = false;
                ex3Var.d = false;
                ex3Var.h();
                ArrayList arrayList = ex3Var.a;
                if (!arrayList.isEmpty()) {
                    ((d1b) arrayList.get(0)).q = new cx3(ex3Var, (byte) 3);
                    float sqrt = (float) Math.sqrt(Math.pow(ex3Var.getHeight(), 2.0d) + Math.pow(ex3Var.getWidth(), 2.0d));
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((d1b) obj).j(ex3Var.w, ex3Var.x, sqrt, true);
                    }
                    break;
                }
                break;
            case 3:
                ex3Var.post(new cx3(ex3Var, (byte) 4));
                break;
            default:
                ex3Var.j(false, true);
                break;
        }
    }
}
