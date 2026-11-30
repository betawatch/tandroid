// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ku3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lu3 b;

    public /* synthetic */ ku3(lu3 lu3Var, byte b) {
        this.a = b;
        this.b = lu3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        byte b2 = 1;
        lu3 lu3Var = this.b;
        switch (b) {
            case 0:
                lu3Var.post(new ku3(lu3Var, b2));
                break;
            case 1:
                lu3Var.h();
                lu3Var.d();
                break;
            case 2:
                lu3Var.y = false;
                lu3Var.d = false;
                lu3Var.h();
                ArrayList arrayList = lu3Var.a;
                if (!arrayList.isEmpty()) {
                    ((zra) arrayList.get(0)).q = new ku3(lu3Var, (byte) 3);
                    float sqrt = (float) Math.sqrt(Math.pow(lu3Var.getHeight(), 2.0d) + Math.pow(lu3Var.getWidth(), 2.0d));
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((zra) obj).k(lu3Var.w, lu3Var.x, sqrt, true);
                    }
                    break;
                }
                break;
            case 3:
                lu3Var.post(new ku3(lu3Var, (byte) 4));
                break;
            default:
                lu3Var.j(false, true);
                break;
        }
    }
}
