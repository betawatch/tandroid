// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l49 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o49 b;
    public final /* synthetic */ int c;

    public /* synthetic */ l49(o49 o49Var, int i, byte b) {
        this.a = b;
        this.b = o49Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        o49 o49Var = this.b;
        switch (b) {
            case 0:
                o49Var.b.f(i, o49Var.d.i(i));
                break;
            default:
                o49Var.b.f(i, o49Var.d.i(i));
                break;
        }
    }
}
