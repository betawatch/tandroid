// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
