// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ko4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ po4 b;
    public final /* synthetic */ kp9 c;

    public /* synthetic */ ko4(po4 po4Var, kp9 kp9Var, byte b) {
        this.a = b;
        this.b = po4Var;
        this.c = kp9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kp9 kp9Var = this.c;
        po4 po4Var = this.b;
        po4Var.getClass();
        switch (b) {
            case 0:
                bm.g3(new ko4(po4Var, kp9Var, (byte) 1), 320L);
                break;
            default:
                kp9Var.a(new bi3(po4Var, (byte) 10));
                break;
        }
    }
}
