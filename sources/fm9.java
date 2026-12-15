// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fm9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jm9 b;

    public /* synthetic */ fm9(jm9 jm9Var, byte b) {
        this.a = b;
        this.b = jm9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jm9 jm9Var = this.b;
        switch (b) {
            case 0:
                jm9Var.T0();
                break;
            default:
                jm9Var.d2.O(true);
                bm.g3(new fm9(jm9Var, (byte) 0), 150L);
                break;
        }
    }
}
