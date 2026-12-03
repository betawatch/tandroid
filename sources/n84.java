// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class n84 implements ac6, m37 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ n84(int i, il8 il8Var, il8 il8Var2) {
        this.a = i;
        this.b = il8Var;
        this.c = il8Var2;
    }

    @Override // m37
    public final void a(u07 u07Var, int i) {
        ((q37) this.b).S(u07Var, i, this.a, (n37) this.c);
    }

    @Override // ac6
    public final void invoke(Object obj) {
        il8 il8Var = (il8) this.b;
        il8 il8Var2 = (il8) this.c;
        hl8 hl8Var = (hl8) obj;
        byte b = this.a;
        hl8Var.e(b);
        hl8Var.A(b, il8Var, il8Var2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ n84(q37 q37Var, int i, n37 n37Var) {
        this.b = q37Var;
        this.a = i;
        this.c = n37Var;
    }
}
