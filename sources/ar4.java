// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class ar4 implements lq4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ph9 b;

    public /* synthetic */ ar4(ph9 ph9Var, byte b) {
        this.a = b;
        this.b = ph9Var;
    }

    @Override // lq4
    public final Object c(Object obj, qz2 qz2Var) {
        byte b = this.a;
        ph9 ph9Var = this.b;
        switch (b) {
            case 0:
                ph9Var.a = obj;
                throw new j1(this);
            default:
                ph9Var.a = obj;
                throw new j1(this);
        }
    }
}
