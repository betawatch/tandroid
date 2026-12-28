// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class db9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fq0 b;
    public final /* synthetic */ sa9 c;

    public /* synthetic */ db9(fq0 fq0Var, sa9 sa9Var, byte b) {
        this.a = b;
        this.b = fq0Var;
        this.c = sa9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sa9 sa9Var = this.c;
        fq0 fq0Var = this.b;
        switch (b) {
            case 0:
                nm.h3(new db9(fq0Var, sa9Var, (byte) 1));
                break;
            default:
                fq0Var.removeView(sa9Var);
                break;
        }
    }
}
