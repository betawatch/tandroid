// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class aq7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rq7 b;
    public final /* synthetic */ sq7 c;

    public /* synthetic */ aq7(rq7 rq7Var, sq7 sq7Var, byte b) {
        this.a = b;
        this.b = rq7Var;
        this.c = sq7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sq7 sq7Var = this.c;
        rq7 rq7Var = this.b;
        switch (b) {
            case 0:
                rq7Var.E0(sq7Var.g);
                break;
            case 1:
                rq7Var.E0(sq7Var.h);
                break;
            case 2:
                rq7Var.E0(sq7Var.d);
                break;
            default:
                rq7Var.getClass();
                if (!sq7Var.j) {
                    sq7Var.j = true;
                    for (int i = 0; i < 2; i++) {
                        mq7 mq7Var = rq7Var.b[i].h;
                        if (mq7Var != null) {
                            mq7Var.j3.O(true);
                        }
                    }
                    break;
                }
                break;
        }
    }
}
