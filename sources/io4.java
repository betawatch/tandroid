// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class io4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ no4 b;
    public final /* synthetic */ gr9 c;

    public /* synthetic */ io4(no4 no4Var, gr9 gr9Var, byte b) {
        this.a = b;
        this.b = no4Var;
        this.c = gr9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gr9 gr9Var = this.c;
        no4 no4Var = this.b;
        no4Var.getClass();
        switch (b) {
            case 0:
                bm.h3(new io4(no4Var, gr9Var, (byte) 1), 320L);
                break;
            default:
                gr9Var.a(new zh3(no4Var, (byte) 10));
                break;
        }
    }
}
