// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class jb6 {
    public final gb6 a;
    public final qkc b = new qkc(0.0f);
    public final qkc c = new qkc(0.0f);
    public final qkc d = new qkc(0.0f);
    public final qkc e = new qkc(0.0f);
    public final qkc f = new qkc(0.0f);
    public final qkc g = new qkc(0.0f);

    public jb6(kb6 kb6Var, gb6 gb6Var) {
        this.a = gb6Var;
    }

    public final void a(int i, boolean z) {
        qkc qkcVar = this.c;
        qkc qkcVar2 = this.b;
        if (z) {
            qkcVar2.c = i;
            qkcVar.c = i > 0 ? 1.0f : 0.0f;
        } else {
            qkcVar2.d(i);
            qkcVar.d(i > 0 ? 1.0f : 0.0f);
        }
    }
}
