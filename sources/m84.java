// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final /* synthetic */ class m84 implements zb6, l37 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ m84(int i, il8 il8Var, il8 il8Var2) {
        this.a = i;
        this.b = il8Var;
        this.c = il8Var2;
    }

    @Override // l37
    public final void a(u07 u07Var, int i) {
        ((p37) this.b).S(u07Var, i, this.a, (m37) this.c);
    }

    @Override // zb6
    public final void invoke(Object obj) {
        il8 il8Var = (il8) this.b;
        il8 il8Var2 = (il8) this.c;
        hl8 hl8Var = (hl8) obj;
        byte b = this.a;
        hl8Var.e(b);
        hl8Var.A(b, il8Var, il8Var2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ m84(p37 p37Var, int i, m37 m37Var) {
        this.b = p37Var;
        this.a = i;
        this.c = m37Var;
    }
}
