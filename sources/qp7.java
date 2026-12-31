// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class qp7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rq7 b;
    public final /* synthetic */ int c;

    public /* synthetic */ qp7(rq7 rq7Var, int i, byte b) {
        this.a = b;
        this.b = rq7Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        mq7 mq7Var;
        byte b = this.a;
        int i = this.c;
        rq7 rq7Var = this.b;
        switch (b) {
            case 0:
                rq7Var.e2(i);
                break;
            case 1:
                if (!rq7Var.h && (mq7Var = rq7Var.b[i].h) != null) {
                    mq7Var.post(new qp7(rq7Var, i, (byte) 2));
                    break;
                }
                break;
            case 2:
                rq7Var.H1(i);
                break;
            case 3:
                rq7Var.J1(i);
                rq7Var.H1(i);
                rq7Var.e2(i);
                break;
            default:
                rq7Var.J1(i);
                rq7Var.H1(i);
                rq7Var.m2();
                rq7Var.j2(i, false);
                break;
        }
    }
}
