// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ar4 implements lq4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rh9 b;

    public /* synthetic */ ar4(rh9 rh9Var, byte b) {
        this.a = b;
        this.b = rh9Var;
    }

    @Override // lq4
    public final Object c(Object obj, qz2 qz2Var) {
        byte b = this.a;
        rh9 rh9Var = this.b;
        switch (b) {
            case 0:
                rh9Var.a = obj;
                throw new j1(this);
            default:
                rh9Var.a = obj;
                throw new j1(this);
        }
    }
}
