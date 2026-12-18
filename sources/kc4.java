// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class kc4 implements yj6, kx2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;

    public /* synthetic */ kc4(float f, byte b) {
        this.a = b;
        this.b = f;
    }

    @Override // kx2
    public final void accept(Object obj) {
        byte b = this.a;
        float f = this.b;
        cw8 cw8Var = (cw8) obj;
        switch (b) {
            case 1:
                cw8Var.e(f);
                break;
            default:
                cw8Var.R(f);
                break;
        }
    }

    @Override // yj6
    public final void invoke(Object obj) {
        ((pv8) obj).r(this.b);
    }
}
