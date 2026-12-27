// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class mw8 extends ox4 {
    public final mud f;

    public mw8(nud nudVar) {
        super(nudVar);
        this.f = new mud();
    }

    @Override // ox4, nud
    public final kud f(int i, kud kudVar, boolean z) {
        nud nudVar = this.e;
        kud f = nudVar.f(i, kudVar, z);
        if (!nudVar.m(f.c, this.f, 0L).a()) {
            f.f = true;
            return f;
        }
        Object obj = kudVar.a;
        Object obj2 = kudVar.b;
        int i2 = kudVar.c;
        long j = kudVar.d;
        long j2 = kudVar.e;
        ha haVar = ha.c;
        f.h(obj, obj2, i2, j, j2, true);
        return f;
    }
}
