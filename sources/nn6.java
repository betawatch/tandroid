// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nn6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ un6 b;
    public final /* synthetic */ int c;

    public /* synthetic */ nn6(un6 un6Var, int i, byte b) {
        this.a = b;
        this.b = un6Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        un6 un6Var = this.b;
        switch (b) {
            case 0:
                nm.h3(new nn6(un6Var, i, (byte) 1));
                break;
            case 1:
                un6Var.A(i);
                break;
            default:
                un6Var.f.f[i].E(1.0f);
                break;
        }
    }
}
