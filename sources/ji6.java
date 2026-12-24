// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class ji6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sz5 b;
    public final /* synthetic */ si6 c;

    public /* synthetic */ ji6(sz5 sz5Var, si6 si6Var, byte b) {
        this.a = b;
        this.b = sz5Var;
        this.c = si6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        si6 si6Var = this.c;
        sz5 sz5Var = this.b;
        switch (b) {
            case 0:
                sz5Var.run();
                si6Var.a();
                break;
            default:
                sz5Var.run();
                si6Var.a();
                break;
        }
    }
}
