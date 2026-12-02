// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final /* synthetic */ class o74 implements fb6, ru2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;

    public /* synthetic */ o74(float f, byte b) {
        this.a = b;
        this.b = f;
    }

    @Override // ru2
    public final void accept(Object obj) {
        byte b = this.a;
        float f = this.b;
        el8 el8Var = (el8) obj;
        switch (b) {
            case 1:
                el8Var.e(f);
                break;
            default:
                el8Var.R(f);
                break;
        }
    }

    @Override // fb6
    public final void invoke(Object obj) {
        ((rk8) obj).q(this.b);
    }
}
