// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ou3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pu3 b;

    public /* synthetic */ ou3(pu3 pu3Var, byte b) {
        this.a = b;
        this.b = pu3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        byte b2 = 1;
        pu3 pu3Var = this.b;
        switch (b) {
            case 0:
                pu3Var.post(new ou3(pu3Var, b2));
                break;
            case 1:
                pu3Var.h();
                pu3Var.d();
                break;
            case 2:
                pu3Var.y = false;
                pu3Var.d = false;
                pu3Var.h();
                ArrayList arrayList = pu3Var.a;
                if (!arrayList.isEmpty()) {
                    ((hta) arrayList.get(0)).q = new ou3(pu3Var, (byte) 3);
                    float sqrt = (float) Math.sqrt(Math.pow(pu3Var.getHeight(), 2.0d) + Math.pow(pu3Var.getWidth(), 2.0d));
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((hta) obj).k(pu3Var.w, pu3Var.x, sqrt, true);
                    }
                    break;
                }
                break;
            case 3:
                pu3Var.post(new ou3(pu3Var, (byte) 4));
                break;
            default:
                pu3Var.j(false, true);
                break;
        }
    }
}
