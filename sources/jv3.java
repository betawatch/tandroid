// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jv3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kv3 b;

    public /* synthetic */ jv3(kv3 kv3Var, byte b) {
        this.a = b;
        this.b = kv3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        byte b2 = 1;
        kv3 kv3Var = this.b;
        switch (b) {
            case 0:
                kv3Var.post(new jv3(kv3Var, b2));
                break;
            case 1:
                kv3Var.h();
                kv3Var.d();
                break;
            case 2:
                kv3Var.y = false;
                kv3Var.d = false;
                kv3Var.h();
                ArrayList arrayList = kv3Var.a;
                if (!arrayList.isEmpty()) {
                    ((isa) arrayList.get(0)).q = new jv3(kv3Var, (byte) 3);
                    float sqrt = (float) Math.sqrt(Math.pow(kv3Var.getHeight(), 2.0d) + Math.pow(kv3Var.getWidth(), 2.0d));
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((isa) obj).j(kv3Var.w, kv3Var.x, sqrt, true);
                    }
                    break;
                }
                break;
            case 3:
                kv3Var.post(new jv3(kv3Var, (byte) 4));
                break;
            default:
                kv3Var.j(false, true);
                break;
        }
    }
}
