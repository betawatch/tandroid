// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class r67 implements z67 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z67 b;

    public /* synthetic */ r67(z67 z67Var, byte b) {
        this.a = b;
        this.b = z67Var;
    }

    @Override // z67
    public final Object m(i57 i57Var, g47 g47Var, int i) {
        byte b = this.a;
        z67 z67Var = this.b;
        switch (b) {
            case 0:
                if (i57Var != null) {
                    throw new ClassCastException();
                }
                c77.e(null, g47Var, i, z67Var, new qh((Object) g47Var, i, (byte) 12));
                throw null;
            default:
                return c77.e(i57Var, g47Var, i, z67Var, new wf(i57Var, g47Var, i, (byte) 9));
        }
    }
}
