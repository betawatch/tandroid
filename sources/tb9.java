// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tb9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sp0 b;
    public final /* synthetic */ jb9 c;

    public /* synthetic */ tb9(sp0 sp0Var, jb9 jb9Var, byte b) {
        this.a = b;
        this.b = sp0Var;
        this.c = jb9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jb9 jb9Var = this.c;
        sp0 sp0Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new tb9(sp0Var, jb9Var, (byte) 1));
                break;
            default:
                sp0Var.removeView(jb9Var);
                break;
        }
    }
}
