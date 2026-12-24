// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class lb7 implements zb7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ac7 b;
    public final /* synthetic */ long c;

    public /* synthetic */ lb7(ac7 ac7Var, long j, byte b) {
        this.a = b;
        this.b = ac7Var;
        this.c = j;
    }

    @Override // zb7
    public final void a(ha7 ha7Var) {
        byte b = this.a;
        long j = this.c;
        ac7 ac7Var = this.b;
        switch (b) {
            case 0:
                ib7 ib7Var = ac7Var.j;
                ib7Var.t();
                ib7Var.t.W((int) j);
                break;
            default:
                ib7 ib7Var2 = ac7Var.j;
                ib7Var2.t();
                ib7Var2.t.c(j);
                break;
        }
    }
}
