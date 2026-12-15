// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class im8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mm8 b;

    public /* synthetic */ im8(mm8 mm8Var, byte b) {
        this.a = b;
        this.b = mm8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mm8 mm8Var = this.b;
        switch (b) {
            case 0:
                mm8Var.d();
                break;
            default:
                mm8Var.f();
                break;
        }
    }
}
