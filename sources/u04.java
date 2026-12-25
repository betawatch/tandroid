// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class u04 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v04 b;

    public /* synthetic */ u04(v04 v04Var, byte b) {
        this.a = b;
        this.b = v04Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        byte b2 = 1;
        v04 v04Var = this.b;
        switch (b) {
            case 0:
                v04Var.post(new u04(v04Var, b2));
                break;
            case 1:
                v04Var.h();
                v04Var.d();
                break;
            case 2:
                v04Var.y = false;
                v04Var.d = false;
                v04Var.h();
                ArrayList arrayList = v04Var.a;
                if (!arrayList.isEmpty()) {
                    ((z7b) arrayList.get(0)).q = new u04(v04Var, (byte) 3);
                    float sqrt = (float) Math.sqrt(Math.pow(v04Var.getHeight(), 2.0d) + Math.pow(v04Var.getWidth(), 2.0d));
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((z7b) obj).j(v04Var.w, v04Var.x, sqrt, true);
                    }
                    break;
                }
                break;
            case 3:
                v04Var.post(new u04(v04Var, (byte) 4));
                break;
            default:
                v04Var.j(false, true);
                break;
        }
    }
}
