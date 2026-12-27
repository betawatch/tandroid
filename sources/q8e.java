// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class q8e implements zb6, yb6 {
    public final /* synthetic */ l9e a;
    public final /* synthetic */ vh7 b;
    public final /* synthetic */ q41 c;
    public final /* synthetic */ kt2 d;

    public /* synthetic */ q8e(l9e l9eVar, vh7 vh7Var, q41 q41Var, kt2 kt2Var) {
        this.a = l9eVar;
        this.b = vh7Var;
        this.c = q41Var;
        this.d = kt2Var;
    }

    @Override // zb6
    public final void a(String str) {
        an.h3(new pfb(this.a, this.b, str, this.c, this.d, (byte) 11));
    }

    @Override // yb6
    public final void n(Exception exc) {
        an.h3(new nbb((Object) this.a, (Object) this.b, (Object) this.c, (Object) this.d, (byte) 18));
    }
}
