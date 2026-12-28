// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class cp8 extends qt4 {
    public final bne f;

    public cp8(cne cneVar) {
        super(cneVar);
        this.f = new bne();
    }

    @Override // qt4, cne
    public final zme f(int i, zme zmeVar, boolean z) {
        cne cneVar = this.e;
        zme f = cneVar.f(i, zmeVar, z);
        if (!cneVar.m(f.c, this.f, 0L).a()) {
            f.f = true;
            return f;
        }
        Object obj = zmeVar.a;
        Object obj2 = zmeVar.b;
        int i2 = zmeVar.c;
        long j = zmeVar.d;
        long j2 = zmeVar.e;
        fa faVar = fa.c;
        f.h(obj, obj2, i2, j, j2, true);
        return f;
    }
}
