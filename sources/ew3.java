// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ew3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fw3 b;

    public /* synthetic */ ew3(fw3 fw3Var, byte b) {
        this.a = b;
        this.b = fw3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        byte b2 = 1;
        fw3 fw3Var = this.b;
        switch (b) {
            case 0:
                fw3Var.post(new ew3(fw3Var, b2));
                break;
            case 1:
                fw3Var.h();
                fw3Var.d();
                break;
            case 2:
                fw3Var.y = false;
                fw3Var.d = false;
                fw3Var.h();
                ArrayList arrayList = fw3Var.a;
                if (!arrayList.isEmpty()) {
                    ((swa) arrayList.get(0)).q = new ew3(fw3Var, (byte) 3);
                    float sqrt = (float) Math.sqrt(Math.pow(fw3Var.getHeight(), 2.0d) + Math.pow(fw3Var.getWidth(), 2.0d));
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((swa) obj).k(fw3Var.w, fw3Var.x, sqrt, true);
                    }
                    break;
                }
                break;
            case 3:
                fw3Var.post(new ew3(fw3Var, (byte) 4));
                break;
            default:
                fw3Var.j(false, true);
                break;
        }
    }
}
