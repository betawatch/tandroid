// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iw0 implements cqc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zw3 b;

    public /* synthetic */ iw0(zw3 zw3Var, byte b) {
        this.a = b;
        this.b = zw3Var;
    }

    @Override // cqc
    public final void a(Object obj) {
        byte b = this.a;
        zw3 zw3Var = this.b;
        switch (b) {
            case 0:
                bm.x1(zw3Var);
                bm.h3((Runnable) obj, 80L);
                break;
            default:
                zw3Var.I(((Integer) obj).intValue());
                break;
        }
    }
}
