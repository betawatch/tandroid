// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ak3 implements ql7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zm3 b;

    public /* synthetic */ ak3(zm3 zm3Var, byte b) {
        this.a = b;
        this.b = zm3Var;
    }

    @Override // ql7
    public final void a(int i) {
        byte b = this.a;
        zm3 zm3Var = this.b;
        switch (b) {
            case 0:
                zm3Var.Z1 = i != 0;
                gj7.h1().edit().putBoolean("askAboutContacts", zm3Var.Z1).apply();
                zm3Var.J2(false);
                break;
            default:
                zm3Var.Z1 = i != 0;
                gj7.h1().edit().putBoolean("askAboutContacts", zm3Var.Z1).commit();
                zm3Var.J2(false);
                break;
        }
    }
}
