// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qxe implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xa7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ String d;

    public /* synthetic */ qxe(xa7 xa7Var, long j, String str, byte b) {
        this.a = b;
        this.b = xa7Var;
        this.c = j;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.d;
        long j = this.c;
        xa7 xa7Var = this.b;
        switch (b) {
            case 0:
                yv7 f = yv7.f(xa7Var.K1);
                Long valueOf = Long.valueOf(j);
                Boolean bool = Boolean.TRUE;
                f.k(yv7.C1, xa7Var, valueOf, str, bool, bool);
                break;
            default:
                xxe.h(xa7Var, j, str);
                break;
        }
    }
}
