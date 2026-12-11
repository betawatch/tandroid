// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class n47 implements v47 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v47 b;

    public /* synthetic */ n47(v47 v47Var, byte b) {
        this.a = b;
        this.b = v47Var;
    }

    @Override // v47
    public final Object n(e37 e37Var, d27 d27Var, int i) {
        byte b = this.a;
        v47 v47Var = this.b;
        switch (b) {
            case 0:
                if (e37Var != null) {
                    throw new ClassCastException();
                }
                y47.e(null, d27Var, i, v47Var, new ph((Object) d27Var, i, (byte) 14));
                throw null;
            default:
                return y47.e(e37Var, d27Var, i, v47Var, new vf(e37Var, d27Var, i, (byte) 9));
        }
    }
}
