// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class h94 implements gf6, y67 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ h94(int i, pq8 pq8Var, pq8 pq8Var2) {
        this.a = i;
        this.b = pq8Var;
        this.c = pq8Var2;
    }

    @Override // y67
    public final void a(g47 g47Var, int i) {
        ((c77) this.b).S(g47Var, i, this.a, (z67) this.c);
    }

    @Override // gf6
    public final void invoke(Object obj) {
        pq8 pq8Var = (pq8) this.b;
        pq8 pq8Var2 = (pq8) this.c;
        oq8 oq8Var = (oq8) obj;
        byte b = this.a;
        oq8Var.i(b);
        oq8Var.A(b, pq8Var, pq8Var2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ h94(c77 c77Var, int i, z67 z67Var) {
        this.b = c77Var;
        this.a = i;
        this.c = z67Var;
    }
}
