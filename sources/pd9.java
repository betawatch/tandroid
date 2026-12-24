// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pd9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qp0 b;
    public final /* synthetic */ fd9 c;

    public /* synthetic */ pd9(qp0 qp0Var, fd9 fd9Var, byte b) {
        this.a = b;
        this.b = qp0Var;
        this.c = fd9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fd9 fd9Var = this.c;
        qp0 qp0Var = this.b;
        switch (b) {
            case 0:
                bm.g3(new pd9(qp0Var, fd9Var, (byte) 1));
                break;
            default:
                qp0Var.removeView(fd9Var);
                break;
        }
    }
}
