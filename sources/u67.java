// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class u67 implements c77 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c77 b;

    public /* synthetic */ u67(c77 c77Var, byte b) {
        this.a = b;
        this.b = c77Var;
    }

    @Override // c77
    public final Object o(l57 l57Var, j47 j47Var, int i) {
        byte b = this.a;
        c77 c77Var = this.b;
        switch (b) {
            case 0:
                if (l57Var != null) {
                    throw new ClassCastException();
                }
                f77.e(null, j47Var, i, c77Var, new oi((Object) j47Var, i, (byte) 14));
                throw null;
            default:
                return f77.e(l57Var, j47Var, i, c77Var, new tg(l57Var, j47Var, i, (byte) 9));
        }
    }
}
