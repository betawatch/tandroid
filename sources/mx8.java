// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class mx8 extends px4 {
    public final zvd f;

    public mx8(awd awdVar) {
        super(awdVar);
        this.f = new zvd();
    }

    @Override // px4, awd
    public final xvd f(int i, xvd xvdVar, boolean z) {
        awd awdVar = this.e;
        xvd f = awdVar.f(i, xvdVar, z);
        if (!awdVar.m(f.c, this.f, 0L).a()) {
            f.f = true;
            return f;
        }
        Object obj = xvdVar.a;
        Object obj2 = xvdVar.b;
        int i2 = xvdVar.c;
        long j = xvdVar.d;
        long j2 = xvdVar.e;
        ha haVar = ha.c;
        f.h(obj, obj2, i2, j, j2, true);
        return f;
    }
}
