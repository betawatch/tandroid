// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class sd4 implements hl6, yc7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ sd4(int i, dx8 dx8Var, dx8 dx8Var2) {
        this.a = i;
        this.b = dx8Var;
        this.c = dx8Var2;
    }

    @Override // yc7
    public final void a(ha7 ha7Var, int i) {
        ((cd7) this.b).S(ha7Var, i, this.a, (zc7) this.c);
    }

    @Override // hl6
    public final void invoke(Object obj) {
        dx8 dx8Var = (dx8) this.b;
        dx8 dx8Var2 = (dx8) this.c;
        cx8 cx8Var = (cx8) obj;
        byte b = this.a;
        cx8Var.f(b);
        cx8Var.B(b, dx8Var, dx8Var2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ sd4(cd7 cd7Var, int i, zc7 zc7Var) {
        this.b = cd7Var;
        this.a = i;
        this.c = zc7Var;
    }
}
