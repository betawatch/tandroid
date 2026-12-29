// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class rx3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sx3 b;

    public /* synthetic */ rx3(sx3 sx3Var, byte b) {
        this.a = b;
        this.b = sx3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        byte b2 = 1;
        sx3 sx3Var = this.b;
        switch (b) {
            case 0:
                sx3Var.post(new rx3(sx3Var, b2));
                break;
            case 1:
                sx3Var.h();
                sx3Var.d();
                break;
            case 2:
                sx3Var.y = false;
                sx3Var.d = false;
                sx3Var.h();
                ArrayList arrayList = sx3Var.a;
                if (!arrayList.isEmpty()) {
                    ((kza) arrayList.get(0)).q = new rx3(sx3Var, (byte) 3);
                    float sqrt = (float) Math.sqrt(Math.pow(sx3Var.getHeight(), 2.0d) + Math.pow(sx3Var.getWidth(), 2.0d));
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((kza) obj).j(sx3Var.w, sx3Var.x, sqrt, true);
                    }
                    break;
                }
                break;
            case 3:
                sx3Var.post(new rx3(sx3Var, (byte) 4));
                break;
            default:
                sx3Var.j(false, true);
                break;
        }
    }
}
