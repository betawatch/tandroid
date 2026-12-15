// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lw5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nw5 b;
    public final /* synthetic */ ca8 c;

    public /* synthetic */ lw5(nw5 nw5Var, ca8 ca8Var, byte b) {
        this.a = b;
        this.b = nw5Var;
        this.c = ca8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ca8 ca8Var = this.c;
        nw5 nw5Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new lw5(nw5Var, ca8Var, (byte) 1));
                break;
            default:
                nw5Var.i = ca8Var.a;
                break;
        }
    }
}
