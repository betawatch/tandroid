// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q04 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r04 b;

    public /* synthetic */ q04(r04 r04Var, byte b) {
        this.a = b;
        this.b = r04Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        byte b2 = 1;
        r04 r04Var = this.b;
        switch (b) {
            case 0:
                r04Var.post(new q04(r04Var, b2));
                break;
            case 1:
                r04Var.h();
                r04Var.d();
                break;
            case 2:
                r04Var.y = false;
                r04Var.d = false;
                r04Var.h();
                ArrayList arrayList = r04Var.a;
                if (!arrayList.isEmpty()) {
                    ((s7b) arrayList.get(0)).q = new q04(r04Var, (byte) 3);
                    float sqrt = (float) Math.sqrt(Math.pow(r04Var.getHeight(), 2.0d) + Math.pow(r04Var.getWidth(), 2.0d));
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((s7b) obj).j(r04Var.w, r04Var.x, sqrt, true);
                    }
                    break;
                }
                break;
            case 3:
                r04Var.post(new q04(r04Var, (byte) 4));
                break;
            default:
                r04Var.j(false, true);
                break;
        }
    }
}
