// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class qq7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rr7 b;
    public final /* synthetic */ int c;

    public /* synthetic */ qq7(rr7 rr7Var, int i, byte b) {
        this.a = b;
        this.b = rr7Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        mr7 mr7Var;
        byte b = this.a;
        int i = this.c;
        rr7 rr7Var = this.b;
        switch (b) {
            case 0:
                rr7Var.T1(i);
                break;
            case 1:
                if (!rr7Var.h && (mr7Var = rr7Var.b[i].g) != null) {
                    mr7Var.post(new qq7(rr7Var, i, (byte) 2));
                    break;
                }
                break;
            case 2:
                rr7Var.y1(i);
                break;
            case 3:
                rr7Var.A1(i);
                rr7Var.y1(i);
                rr7Var.T1(i);
                break;
            default:
                rr7Var.A1(i);
                rr7Var.y1(i);
                rr7Var.b2();
                rr7Var.Y1(i, false);
                break;
        }
    }
}
