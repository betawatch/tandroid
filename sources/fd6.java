// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fd6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jd6 b;

    public /* synthetic */ fd6(jd6 jd6Var, byte b) {
        this.a = b;
        this.b = jd6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jd6 jd6Var = this.b;
        switch (b) {
            case 0:
                jd6Var.b();
                break;
            case 1:
                jd6Var.v(new s4d(), false);
                break;
            default:
                jd6Var.c();
                break;
        }
    }
}
