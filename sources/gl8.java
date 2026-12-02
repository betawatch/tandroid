// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class gl8 extends wq4 {
    public final dxb f;

    public gl8(exb exbVar) {
        super(exbVar);
        this.f = new dxb();
    }

    @Override // wq4, exb
    public final bxb f(int i, bxb bxbVar, boolean z) {
        exb exbVar = this.e;
        bxb f = exbVar.f(i, bxbVar, z);
        if (!exbVar.m(f.c, this.f, 0L).a()) {
            f.f = true;
            return f;
        }
        Object obj = bxbVar.a;
        Object obj2 = bxbVar.b;
        int i2 = bxbVar.c;
        long j = bxbVar.d;
        long j2 = bxbVar.e;
        da daVar = da.c;
        f.h(obj, obj2, i2, j, j2, true);
        return f;
    }
}
