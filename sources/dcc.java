// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class dcc implements q36, p36 {
    public final /* synthetic */ tcc a;
    public final /* synthetic */ k97 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;

    public /* synthetic */ dcc(tcc tccVar, k97 k97Var, long j, int i) {
        this.a = tccVar;
        this.b = k97Var;
        this.c = j;
        this.d = i;
    }

    @Override // q36
    public final void a(String str) {
        ul.e3(new zbc(this.a, str, this.b, this.c, this.d, (byte) 1));
    }

    @Override // p36
    public final void n(Exception exc) {
        ul.e3(new nc7((Object) this.a, (Object) this.b, this.c, this.d, (byte) 20));
    }
}
