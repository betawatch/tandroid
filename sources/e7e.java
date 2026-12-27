// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class e7e implements xb6, wb6 {
    public final /* synthetic */ z7e a;
    public final /* synthetic */ hh7 b;
    public final /* synthetic */ p41 c;
    public final /* synthetic */ jt2 d;

    public /* synthetic */ e7e(z7e z7eVar, hh7 hh7Var, p41 p41Var, jt2 jt2Var) {
        this.a = z7eVar;
        this.b = hh7Var;
        this.c = p41Var;
        this.d = jt2Var;
    }

    @Override // xb6
    public final void a(String str) {
        an.h3(new qeb(this.a, this.b, str, this.c, this.d, (byte) 11));
    }

    @Override // wb6
    public final void n(Exception exc) {
        an.h3(new nab((Object) this.a, (Object) this.b, (Object) this.c, (Object) this.d, (byte) 18));
    }
}
