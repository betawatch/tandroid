// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class ea6 {
    public final ba6 a;
    public final dic b = new dic(0.0f);
    public final dic c = new dic(0.0f);
    public final dic d = new dic(0.0f);
    public final dic e = new dic(0.0f);
    public final dic f = new dic(0.0f);
    public final dic g = new dic(0.0f);

    public ea6(fa6 fa6Var, ba6 ba6Var) {
        this.a = ba6Var;
    }

    public final void a(int i, boolean z) {
        dic dicVar = this.c;
        dic dicVar2 = this.b;
        if (z) {
            dicVar2.c = i;
            dicVar.c = i > 0 ? 1.0f : 0.0f;
        } else {
            dicVar2.d(i);
            dicVar.d(i > 0 ? 1.0f : 0.0f);
        }
    }
}
