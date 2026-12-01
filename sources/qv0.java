// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qv0 implements vhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fv3 b;

    public /* synthetic */ qv0(fv3 fv3Var, byte b) {
        this.a = b;
        this.b = fv3Var;
    }

    @Override // vhc
    public final void a(Object obj) {
        byte b = this.a;
        fv3 fv3Var = this.b;
        switch (b) {
            case 0:
                gl.u1(fv3Var);
                gl.e3((Runnable) obj, 80L);
                break;
            default:
                fv3Var.H(((Integer) obj).intValue());
                break;
        }
    }
}
