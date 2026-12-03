// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class f37 implements n37 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n37 b;

    public /* synthetic */ f37(n37 n37Var, byte b) {
        this.a = b;
        this.b = n37Var;
    }

    @Override // n37
    public final Object l(w17 w17Var, u07 u07Var, int i) {
        byte b = this.a;
        n37 n37Var = this.b;
        switch (b) {
            case 0:
                if (w17Var != null) {
                    throw new ClassCastException();
                }
                q37.e(null, u07Var, i, n37Var, new eh((Object) u07Var, i, (byte) 14));
                throw null;
            default:
                return q37.e(w17Var, u07Var, i, n37Var, new kf(w17Var, u07Var, i, (byte) 9));
        }
    }
}
