// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class f65 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o14 b;
    public final /* synthetic */ int c;

    public /* synthetic */ f65(o14 o14Var, int i, byte b) {
        this.a = b;
        this.b = o14Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        o14 o14Var = this.b;
        switch (b) {
            case 0:
                s37 s37Var = ((h65) ((ue3) o14Var.f).d).d;
                if (s37Var != null) {
                    s37Var.j(i);
                    break;
                }
                break;
            default:
                s37 s37Var2 = ((h65) ((ue3) o14Var.f).d).d;
                if (s37Var2 != null) {
                    s37Var2.k(i);
                    break;
                }
                break;
        }
    }
}
