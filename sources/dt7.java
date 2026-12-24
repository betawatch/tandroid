// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dt7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jt7 b;

    public /* synthetic */ dt7(jt7 jt7Var, byte b) {
        this.a = b;
        this.b = jt7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jt7 jt7Var = this.b;
        switch (b) {
            case 0:
                bm.x1(jt7Var.h1);
                break;
            default:
                bm.I3(jt7Var.i1.getEditText());
                break;
        }
    }
}
