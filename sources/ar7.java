// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class ar7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rr7 b;
    public final /* synthetic */ sr7 c;

    public /* synthetic */ ar7(rr7 rr7Var, sr7 sr7Var, byte b) {
        this.a = b;
        this.b = rr7Var;
        this.c = sr7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sr7 sr7Var = this.c;
        rr7 rr7Var = this.b;
        switch (b) {
            case 0:
                rr7Var.w0(sr7Var.g);
                break;
            case 1:
                rr7Var.w0(sr7Var.h);
                break;
            case 2:
                rr7Var.w0(sr7Var.d);
                break;
            default:
                rr7Var.getClass();
                if (!sr7Var.j) {
                    sr7Var.j = true;
                    for (int i = 0; i < 2; i++) {
                        mr7 mr7Var = rr7Var.b[i].g;
                        if (mr7Var != null) {
                            mr7Var.h3.O(true);
                        }
                    }
                    break;
                }
                break;
        }
    }
}
