// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class iw3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jw3 b;

    public /* synthetic */ iw3(jw3 jw3Var, byte b) {
        this.a = b;
        this.b = jw3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        byte b2 = 1;
        jw3 jw3Var = this.b;
        switch (b) {
            case 0:
                jw3Var.post(new iw3(jw3Var, b2));
                break;
            case 1:
                jw3Var.h();
                jw3Var.d();
                break;
            case 2:
                jw3Var.y = false;
                jw3Var.d = false;
                jw3Var.h();
                ArrayList arrayList = jw3Var.a;
                if (!arrayList.isEmpty()) {
                    ((axa) arrayList.get(0)).q = new iw3(jw3Var, (byte) 3);
                    float sqrt = (float) Math.sqrt(Math.pow(jw3Var.getHeight(), 2.0d) + Math.pow(jw3Var.getWidth(), 2.0d));
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((axa) obj).j(jw3Var.w, jw3Var.x, sqrt, true);
                    }
                    break;
                }
                break;
            case 3:
                jw3Var.post(new iw3(jw3Var, (byte) 4));
                break;
            default:
                jw3Var.j(false, true);
                break;
        }
    }
}
