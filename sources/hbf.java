// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class hbf implements p06, o06 {
    public final /* synthetic */ fcf a;
    public final /* synthetic */ n57 b;
    public final /* synthetic */ y21 c;
    public final /* synthetic */ lo2 d;

    public /* synthetic */ hbf(fcf fcfVar, n57 n57Var, y21 y21Var, lo2 lo2Var) {
        this.a = fcfVar;
        this.b = n57Var;
        this.c = y21Var;
        this.d = lo2Var;
    }

    @Override // p06
    public final void a(String str) {
        pm.h3(new jua(this.a, this.b, str, this.c, this.d, (byte) 11));
    }

    @Override // o06
    public final void k(Exception exc) {
        pm.h3(new fqa((Object) this.a, (Object) this.b, (Object) this.c, (Object) this.d, (byte) 19));
    }
}
