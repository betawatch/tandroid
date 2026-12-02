// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iv3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jv3 b;

    public /* synthetic */ iv3(jv3 jv3Var, byte b) {
        this.a = b;
        this.b = jv3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        byte b2 = 1;
        jv3 jv3Var = this.b;
        switch (b) {
            case 0:
                jv3Var.post(new iv3(jv3Var, b2));
                break;
            case 1:
                jv3Var.h();
                jv3Var.d();
                break;
            case 2:
                jv3Var.y = false;
                jv3Var.d = false;
                jv3Var.h();
                ArrayList arrayList = jv3Var.a;
                if (!arrayList.isEmpty()) {
                    ((mua) arrayList.get(0)).q = new iv3(jv3Var, (byte) 3);
                    float sqrt = (float) Math.sqrt(Math.pow(jv3Var.getHeight(), 2.0d) + Math.pow(jv3Var.getWidth(), 2.0d));
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((mua) obj).k(jv3Var.w, jv3Var.x, sqrt, true);
                    }
                    break;
                }
                break;
            case 3:
                jv3Var.post(new iv3(jv3Var, (byte) 4));
                break;
            default:
                jv3Var.j(false, true);
                break;
        }
    }
}
