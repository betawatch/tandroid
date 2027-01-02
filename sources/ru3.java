// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ru3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ su3 b;

    public /* synthetic */ ru3(su3 su3Var, byte b) {
        this.a = b;
        this.b = su3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        byte b2 = 1;
        su3 su3Var = this.b;
        switch (b) {
            case 0:
                su3Var.post(new ru3(su3Var, b2));
                break;
            case 1:
                su3Var.h();
                su3Var.d();
                break;
            case 2:
                su3Var.y = false;
                su3Var.d = false;
                su3Var.h();
                ArrayList arrayList = su3Var.a;
                if (!arrayList.isEmpty()) {
                    ((wna) arrayList.get(0)).q = new ru3(su3Var, (byte) 3);
                    float sqrt = (float) Math.sqrt(Math.pow(su3Var.getHeight(), 2.0d) + Math.pow(su3Var.getWidth(), 2.0d));
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((wna) obj).j(su3Var.w, su3Var.x, sqrt, true);
                    }
                    break;
                }
                break;
            case 3:
                su3Var.post(new ru3(su3Var, (byte) 4));
                break;
            default:
                su3Var.j(false, true);
                break;
        }
    }
}
