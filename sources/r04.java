// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r04 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s04 b;

    public /* synthetic */ r04(s04 s04Var, byte b) {
        this.a = b;
        this.b = s04Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        byte b2 = 1;
        s04 s04Var = this.b;
        switch (b) {
            case 0:
                s04Var.post(new r04(s04Var, b2));
                break;
            case 1:
                s04Var.h();
                s04Var.d();
                break;
            case 2:
                s04Var.y = false;
                s04Var.d = false;
                s04Var.h();
                ArrayList arrayList = s04Var.a;
                if (!arrayList.isEmpty()) {
                    ((r8b) arrayList.get(0)).q = new r04(s04Var, (byte) 3);
                    float sqrt = (float) Math.sqrt(Math.pow(s04Var.getHeight(), 2.0d) + Math.pow(s04Var.getWidth(), 2.0d));
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((r8b) obj).j(s04Var.w, s04Var.x, sqrt, true);
                    }
                    break;
                }
                break;
            case 3:
                s04Var.post(new r04(s04Var, (byte) 4));
                break;
            default:
                s04Var.j(false, true);
                break;
        }
    }
}
