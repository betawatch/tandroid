// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class v37 implements d47 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d47 b;

    public /* synthetic */ v37(d47 d47Var, byte b) {
        this.a = b;
        this.b = d47Var;
    }

    @Override // d47
    public final Object m(m27 m27Var, l17 l17Var, int i) {
        byte b = this.a;
        d47 d47Var = this.b;
        switch (b) {
            case 0:
                if (m27Var != null) {
                    throw new ClassCastException();
                }
                g47.e(null, l17Var, i, d47Var, new kh((Object) l17Var, i, (byte) 14));
                throw null;
            default:
                return g47.e(m27Var, l17Var, i, d47Var, new qf(m27Var, l17Var, i, (byte) 9));
        }
    }
}
