// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class aw3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bw3 b;

    public /* synthetic */ aw3(bw3 bw3Var, byte b) {
        this.a = b;
        this.b = bw3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        byte b2 = 1;
        bw3 bw3Var = this.b;
        switch (b) {
            case 0:
                bw3Var.post(new aw3(bw3Var, b2));
                break;
            case 1:
                bw3Var.h();
                bw3Var.d();
                break;
            case 2:
                bw3Var.y = false;
                bw3Var.d = false;
                bw3Var.h();
                ArrayList arrayList = bw3Var.a;
                if (!arrayList.isEmpty()) {
                    ((ssa) arrayList.get(0)).q = new aw3(bw3Var, (byte) 3);
                    float sqrt = (float) Math.sqrt(Math.pow(bw3Var.getHeight(), 2.0d) + Math.pow(bw3Var.getWidth(), 2.0d));
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((ssa) obj).j(bw3Var.w, bw3Var.x, sqrt, true);
                    }
                    break;
                }
                break;
            case 3:
                bw3Var.post(new aw3(bw3Var, (byte) 4));
                break;
            default:
                bw3Var.j(false, true);
                break;
        }
    }
}
