// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class pbf implements p06, o06 {
    public final /* synthetic */ fcf a;
    public final /* synthetic */ n57 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;

    public /* synthetic */ pbf(fcf fcfVar, n57 n57Var, long j, int i) {
        this.a = fcfVar;
        this.b = n57Var;
        this.c = j;
        this.d = i;
    }

    @Override // p06
    public final void a(String str) {
        pm.h3(new jbf(this.a, str, this.b, this.c, this.d, (byte) 1));
    }

    @Override // o06
    public final void k(Exception exc) {
        pm.h3(new o87(this.a, this.b, this.c, this.d, (byte) 20));
    }
}
