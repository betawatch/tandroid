// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class g3f implements d66, c66 {
    public final /* synthetic */ x3f a;
    public final /* synthetic */ dc7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;

    public /* synthetic */ g3f(x3f x3fVar, dc7 dc7Var, long j, int i) {
        this.a = x3fVar;
        this.b = dc7Var;
        this.c = j;
        this.d = i;
    }

    @Override // d66
    public final void a(String str) {
        nm.h3(new a3f(this.a, str, this.b, this.c, this.d, (byte) 1));
    }

    @Override // c66
    public final void l(Exception exc) {
        nm.h3(new ef7(this.a, this.b, this.c, this.d, (byte) 20));
    }
}
